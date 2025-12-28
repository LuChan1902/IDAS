# 实验元数据采集完成后更新离线数据流 database_datastream_offline
import logging
import os

import pymysql

from kafka import KafkaConsumer

# 2.更新update_by_year
from pymongo import MongoClient

import updateconfig
project_dir = os.path.dirname(os.path.abspath(__file__))
# 获取上一级目录的路径
parent_dir = os.path.dirname(project_dir)
# 创建日志文件夹路径
log_folder = os.path.join(parent_dir, 'logs')
os.makedirs(log_folder, exist_ok=True)
# 设置日志文件路径
log_file = os.path.join(log_folder, 'updateMdsstream.log')
# 创建日志记录器
logger = logging.getLogger('updateMdsstream')
logger.setLevel(logging.INFO)
# 创建文件处理器
fh = logging.FileHandler(log_file)
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
mysqlpath = updateconfig.read_filesize_config()

def getStreamMaxShot():
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """SELECT MAX(shot_num) FROM database_datastream_offline"""
    cursor = db.cursor()
    cursor.execute(sql)
    meta = cursor.fetchone()[0]
    cursor.close()
    db.close()
    return meta
def getDaqtime(shot):
    mongoConfig = updateconfig.read_mongo_config()
    # 1.获取数据采集区间,[Mongo resource表中的最大值,接收到消息的value值]
    client = MongoClient(mongoConfig["url"])
    # 选择数据库和集合
    db = client.meta_database
    meta_collection = db.meta_collection
    # 查询所有符合条件的记录中的 daqtime 字段
    query = [
        {
            "$match": {
                "idx_shot": shot,
                "signal_metadata": {
                    "$elemMatch": {
                        "daqtime": {"$ne": "error"}
                    }
                }
            }
        },
        {
            "$addFields": {
                "signal_metadata": {
                    "$filter": {
                        "input": "$signal_metadata",
                        "as": "signal",
                        "cond": {"$ne": ["$$signal.daqtime", "error"]}
                    }
                }
            }
        },
        {
            "$unwind": "$signal_metadata"
        },
        {
            "$group": {
                "_id": None,
                "max_daqtime": {"$max": "$signal_metadata.daqtime"}
            }
        },
        {
            "$project": {
                "_id": 0,
                "max_daqtime": 1
            }
        }
    ]
    # 执行查询并打印结果
    result = list(meta_collection.aggregate(query))
    if len(result) == 0:
        return 0
    daqtime = result[0].get("max_daqtime").split('.')[0]
    client.close()
    return int(daqtime)
def getMdsdatasize(shot):
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """SELECT sum(fsize)/1073741824 FROM database_east_info WHERE shot = %s"""
    sql1 = """SELECT sum(fsize)/1073741824 FROM database_east1_info WHERE shot = %s"""
    cursor = db.cursor()
    cursor.execute(sql,shot)
    eastsize = cursor.fetchone()[0]
    eastsize = eastsize if eastsize is not None else 0
    cursor.execute(sql1,shot)
    east1size = cursor.fetchone()[0]
    east1size = east1size if east1size is not None else 0
    cursor.close()
    db.close()
    return eastsize + east1size
def insert2offline(args):
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    cursor = db.cursor()
    sql = """INSERT INTO database_datastream_offline(shot_num,daq_time,datastream) values (%s,%s,%s)"""
    try:
        cursor.execute(sql, args)
        db.commit()
        logger.info("database_datastream_offline insert new record {}".format(args))
    except:
        logger.error("insert fail {}" . format(args))
        db.rollback()
    cursor.close()
    db.close()
def updatestatus():
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """UPDATE system_current_status SET update_mdsplustree = 1 WHERE id = 2"""
    cursor = db.cursor()
    try:
        cursor.execute(sql)
        db.commit()
    except:
        db.rollback()
    cursor.close()
    db.close()
def recivemsg():
    kafkaConfig = updateconfig.read_kafka()
    consumer = KafkaConsumer(kafkaConfig["topic1"],group_id = "updatemdsstream",auto_offset_reset='earliest',
                             bootstrap_servers=[kafkaConfig["host"]])
    for message in consumer:
        if int(message.key.decode('utf-8')) == 1:
            logger.info("receive new shotno {}".format(message.value.decode('utf-8')))
            # 获取离线数据流数据库database_datastream_offline最大炮号
            countshotMax = getStreamMaxShot()
            # 以炮号值为区间，计算数据流，以炮号为单位获取database_count_by_shot中的
            for shot in range(countshotMax+1, int(message.value.decode('utf-8'))):
                daqtime = getDaqtime(shot)
                if daqtime == 0:
                    continue
                datasize = getMdsdatasize(shot)
                offstream = round(datasize / daqtime, 2)
                insert2offline((shot, daqtime, offstream))
                updatestatus()
if __name__ == "__main__":
    recivemsg()
    # logger.info("start")
    # 离线操作，在线操作通过接收kafka消息执行
    # countshotMax = getStreamMaxShot()
    # countshotMax = 0 if countshotMax is None else countshotMax
    # # 以炮号值为区间，计算数据流，以炮号为单位获取database_count_by_shot中的
    # for shot in range(countshotMax+1, 135887):
    #     daqtime = getDaqtime(shot)
    #     if daqtime == 0:
    #         continue
    #     datasize = getMdsdatasize(shot)
    #     offstream = round(datasize / daqtime, 2)
    #     insert2offline((shot, daqtime, offstream))
    # logger.info("end")