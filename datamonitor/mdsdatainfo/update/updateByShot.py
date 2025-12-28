import logging
import os

import pymysql
from kafka import KafkaConsumer

import updateconfig
project_dir = os.path.dirname(os.path.abspath(__file__))
# 获取上一级目录的路径
parent_dir = os.path.dirname(project_dir)
# 创建日志文件夹路径
log_folder = os.path.join(parent_dir, 'logs')
os.makedirs(log_folder, exist_ok=True)
# 设置日志文件路径
log_file = os.path.join(log_folder, 'updateByShot.log')
# 创建日志记录器
logger = logging.getLogger('updateByShot')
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
    sql = """UPDATE system_current_status SET update_by_shot = %s WHERE id = 2"""
    cursor = db.cursor()
    try:
        cursor.execute(sql,status)
        db.commit()
    except:
        db.rollback()
    cursor.close()
    db.close()
def updateByShot(countshotMaxShot,east1MaxShot):
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    cursor = db.cursor()
    #     124274 124275
    # print(countshotMaxShot,east1MaxShot)
    sql0 = """SELECT sum(fsize)/1073741824 ,count(*) from database_east_info WHERE shot = %s"""
    sql1 = """SELECT sum(fsize)/1073741824 ,count(*) from database_east1_info WHERE shot = %s"""
    sql2 = """UPDATE database_count_by_shot SET shot_size=%s,count=%s WHERE shot_num = %s"""
    sql3 = """UPDATE database_count_by_shot_east SET shot_size=%s,count=%s WHERE shot_num = %s"""
    sql4 = """UPDATE database_count_by_shot_east1 SET shot_size=%s,count=%s WHERE shot_num = %s"""
    cursor.execute(sql0, countshotMaxShot)
    eastdata = cursor.fetchall()[0]
    cursor.execute(sql1, countshotMaxShot)
    east1data = cursor.fetchall()[0]
    east0 = eastdata[0] if eastdata[0] is not None else 0
    east1 = eastdata[1] if eastdata[1] is not None else 0
    east10 = east1data[0] if east1data[0] is not None else 0
    east11 = east1data[1] if east1data[1] is not None else 0
    args0 = (east0 + east10, east1 + east11,countshotMaxShot)
    args1 = (east0, east1,countshotMaxShot)
    args2 = (east10, east11,countshotMaxShot)
    # print(args0,args1,args2)
    # (14.993180536665022, 27)(0.13892126083374023, 24)
    try:
        cursor.execute(sql2,args0)
        cursor.execute(sql3,args1)
        cursor.execute(sql4,args2)
        db.commit()
        logger.info("count_by_shot cur_shot update success")
    except:
        logger.error("count_by_shot cur_shot update false")
        db.rollback()
    east1MaxShot = int(east1MaxShot)
    for cur_shot in range(countshotMaxShot+1,east1MaxShot+1):
        cursor.execute(sql0, cur_shot)
        eastvalue = cursor.fetchall()[0]
        cursor.execute(sql1, cur_shot)
        east1value = cursor.fetchall()[0]
        if eastvalue[1] == 0 and east1value[1] == 0:
            continue
        else:
            sql5 =  """INSERT INTO database_count_by_shot(shot_num,shot_size,count) values (%s,%s,%s)"""
            sql6 = """INSERT INTO database_count_by_shot_east(shot_num,shot_size,count) values (%s,%s,%s)"""
            sql7 = """INSERT INTO database_count_by_shot_east1(shot_num,shot_size,count) values (%s,%s,%s)"""
            east0 = eastvalue[0] if eastvalue[0]  is not None else 0
            east1 = eastvalue[1] if eastvalue[1]  is not None else 0
            east10 = east1value[0] if east1value[0] is not None else 0
            east11 = east1value[1] if east1value[1] is not None else 0
            args0 = (cur_shot,east0 + east10, east1 + east11)
            args1 = (cur_shot,east0, east1)
            args2 = (cur_shot,east10, east11)
            try:
                cursor.execute(sql5, args0)
                cursor.execute(sql6, args1)
                cursor.execute(sql7, args2)
                db.commit()
                logger.info("every count by shot subtable update success")
            except:
                logger.error("every count by shot subtable update false")
                db.rollback()
    cursor.close()
    db.close()
    # 获取count_by_shot中数值小于east_1_metadatas最新炮号的最后一条数据的shot_num
    #

def getcountByShotMaxShot():
    mysqlpath = updateconfig.read_filesize_config()
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """SELECT MAX(shot_num) FROM database_count_by_shot"""
    cursor = db.cursor()
    cursor.execute(sql)
    meta = cursor.fetchone()[0]
    cursor.close()
    db.close()
    return meta


def recivemsg():
    kafkaConfig = updateconfig.read_kafka()
    consumer = KafkaConsumer(kafkaConfig["topic1"],group_id = "updateShot",auto_offset_reset='earliest',
                             bootstrap_servers=[kafkaConfig["host"]])
    for message in consumer:
        if int(message.key.decode('utf-8')) == 0:
            logger.info("receive new shotno {}".format(message.value.decode('utf-8')))
            countshotMax = getcountByShotMaxShot()
            updateByShot(countshotMax, message.value.decode('utf-8'))
            updatestatus(1)
if __name__ == "__main__":
    recivemsg()