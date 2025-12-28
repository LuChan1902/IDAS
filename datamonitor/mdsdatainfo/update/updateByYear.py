import logging
import os

import pymysql
import datetime

from kafka import KafkaConsumer

# 2.更新update_by_year
import updateconfig
project_dir = os.path.dirname(os.path.abspath(__file__))
# 获取上一级目录的路径
parent_dir = os.path.dirname(project_dir)
# 创建日志文件夹路径
log_folder = os.path.join(parent_dir, 'logs')
os.makedirs(log_folder, exist_ok=True)
# 设置日志文件路径
log_file = os.path.join(log_folder, 'updateByYear.log')
# 创建日志记录器
logger = logging.getLogger('updateByYear')
logger.setLevel(logging.INFO)
# 创建文件处理器
fh = logging.FileHandler(log_file)
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
mysqlpath = updateconfig.read_filesize_config()

def updatestatus(status):
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """UPDATE system_current_status SET update_by_year = %s WHERE id = 2"""
    cursor = db.cursor()
    try:
        cursor.execute(sql,status)
        db.commit()
    except:
        db.rollback()
    cursor.close()
    db.close()
def updateByYear():
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """SELECT max(ytime) FROM database_count_by_year"""
    cursor = db.cursor()
    cursor.execute(sql)
    ytime = cursor.fetchone()[0]
    curTime = datetime.datetime.today().year
    sql1 = """SELECT sum(fsize)/1073741824 as ysize,count(*) as count,count(DISTINCT shot) as shot_count from database_east_info WHERE date_format(ftime,'%%Y') = %s"""
    sql2 = """SELECT sum(fsize)/1073741824 as ysize,count(*) as count,count(DISTINCT shot) as shot_count from database_east1_info WHERE date_format(ftime,'%%Y') = %s"""
    ytime = int(ytime)
    curTime = int(curTime)
    if ytime <= curTime:
        cursor.execute(sql1,ytime)
        eastdata = cursor.fetchall()[0]
        cursor.execute(sql2,ytime)
        east1data = cursor.fetchall()[0]
        sql3 = """UPDATE database_count_by_year SET ysize=%s,count=%s,shot_count = %s WHERE ytime = %s and subtree = %s"""
        # (78904.81464791577, 115989, 4293)
        args0 = (eastdata[0]+east1data[0],eastdata[1]+east1data[1],eastdata[2] if eastdata[2] >= east1data[2] else east1data[2],ytime,0)
        args1 = (eastdata[0], eastdata[1],eastdata[2], ytime, 1)
        # (822.8260180111974, 105768, 4294)
        args2 = (east1data[0], east1data[1], east1data[2], ytime, 2)
        try:
            cursor.execute(sql3, args0)
            cursor.execute(sql3, args1)
            cursor.execute(sql3, args2)
            db.commit()
            logger.info("update count_by_year")
        except:
            db.rollback()
    if ytime < curTime:
        for insertTime in range(ytime+1,curTime+1):
            cursor.execute(sql1,insertTime)
            eastdata = cursor.fetchall()[0]
            cursor.execute(sql2, insertTime)
            east1data = cursor.fetchall()[0]
            sql3 = """INSERT INTO database_count_by_year(ytime,ysize,count,subtree,shot_count) values (%s,%s,%s,%s,%s)"""
            args0 = (insertTime,eastdata[0]+east1data[0],eastdata[1]+east1data[1],0,eastdata[2] if eastdata[2] >= east1data[2] else east1data[2])
            args1 = (insertTime, eastdata[0], eastdata[1], 1,eastdata[2])
            args2 = (insertTime, east1data[0], east1data[1], 2,east1data[2])
            try:
                cursor.execute(sql3, args0)
                cursor.execute(sql3, args1)
                cursor.execute(sql3, args2)
                db.commit()
                logger.info("insert new year in count_by_year")
            except:
                db.rollback()
    cursor.close()
    db.close()

def recivemsg():
    kafkaConfig = updateconfig.read_kafka()
    consumer = KafkaConsumer(kafkaConfig["topic1"],group_id = "updateYear",auto_offset_reset='earliest',
                             bootstrap_servers=[kafkaConfig["host"]])
    for message in consumer:
        if int(message.key.decode('utf-8')) == 0:
            logger.info("receive new shotno {}".format(message.value.decode('utf-8')))
            updateByYear()
            updatestatus(1)
    #     # 1 str
if __name__ == "__main__":
    recivemsg()