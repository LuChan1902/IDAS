import logging
import os

import pymysql
import datetime

from kafka import KafkaConsumer

import updateconfig
project_dir = os.path.dirname(os.path.abspath(__file__))
# 获取上一级目录的路径
parent_dir = os.path.dirname(project_dir)
# 创建日志文件夹路径
log_folder = os.path.join(parent_dir, 'logs')
os.makedirs(log_folder, exist_ok=True)
# 设置日志文件路径
log_file = os.path.join(log_folder, 'updateByDay.log')
# 创建日志记录器
logger = logging.getLogger('updateByDay')
logger.setLevel(logging.INFO)
# 创建文件处理器
fh = logging.FileHandler(log_file)
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
mysqlpath = updateconfig.read_filesize_config()

def updatestatus():
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """UPDATE system_current_status SET update_by_day = 1 WHERE id = 2"""
    cursor = db.cursor()
    try:
        cursor.execute(sql)
        db.commit()
    except:
        db.rollback()
    cursor.close()
    db.close()
def updateByDay():
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """SELECT max(dtime) FROM database_count_by_day"""
    cursor = db.cursor()
    cursor.execute(sql)
    dtime = cursor.fetchone()[0]
    end = datetime.date.today()
    delta = datetime.timedelta(days=1)
    sql0 = """SELECT sum(fsize)/1073741824 as ysize,count(*) as count,count(DISTINCT shot) as shot_count from database_east_info WHERE ftime = %s"""
    sql1 = """SELECT sum(fsize)/1073741824 as ysize,count(*) as count,count(DISTINCT shot) as shot_count from database_east1_info WHERE ftime = %s"""
    sql2 = """UPDATE database_count_by_day SET dsize=%s,count=%s,shot_count = %s WHERE dtime = %s"""
    sql3 = """UPDATE database_count_by_day_east SET dsize=%s,count=%s,shot_count = %s WHERE dtime = %s"""
    sql4 = """UPDATE database_count_by_day_east1 SET dsize=%s,count=%s,shot_count = %s WHERE dtime = %s"""
    cursor.execute(sql0, dtime)
    eastdata = cursor.fetchall()[0]
    cursor.execute(sql1, dtime)
    east1data = cursor.fetchall()[0]
    east0 = eastdata[0] if eastdata[0] is not None else 0
    east1 = eastdata[1] if eastdata[1] is not None else 0
    east10 = east1data[0] if east1data[0] is not None else 0
    east11 = east1data[1] if east1data[1] is not None else 0
    args0 = (east0 + east10, east1 + east11,
             eastdata[2] if eastdata[2] >= east1data[2] else east1data[2], dtime.strftime("%Y-%m-%d"))
    args1 = (east0, east1, eastdata[2], dtime.strftime("%Y-%m-%d"))
    args2 = (east10, east11, east1data[2], dtime.strftime("%Y-%m-%d"))
    try:
        cursor.execute(sql2,args0)
        cursor.execute(sql3,args1)
        cursor.execute(sql4,args2)
        db.commit()
        logger.info("count_by_day current day update success")
    except:
        logger.error("count_by_day current day update false")
        db.rollback()
    begin = dtime+delta
    while begin <= end:
        cursor.execute(sql0, begin)
        eastvalue = cursor.fetchall()[0]
        cursor.execute(sql1, begin)
        east1value = cursor.fetchall()[0]
        if eastvalue[2] == 0 and east1value[2] == 0:
            begin += delta
            continue
        else:
            east0 = eastvalue[0] if eastvalue[0] is not None else 0
            east1 = eastvalue[1] if eastvalue[1] is not None else 0
            east10 = east1value[0] if east1value[0] is not None else 0
            east11 = east1value[1] if east1value[1] is not None else 0
            sql5 =  """INSERT INTO database_count_by_day(dtime,dsize,count,shot_count) values (%s,%s,%s,%s)"""
            sql6 = """INSERT INTO database_count_by_day_east(dtime,dsize,count,shot_count) values (%s,%s,%s,%s)"""
            sql7 = """INSERT INTO database_count_by_day_east1(dtime,dsize,count,shot_count) values (%s,%s,%s,%s)"""
            args0 = (begin, east0 + east10, east1 + east11,
                     eastvalue[2] if eastvalue[2] >= east1value[2] else east1value[2])
            args1 = (begin,east0, east1, eastvalue[2])
            args2 = (begin,east10, east11, east1value[2])
            begin += delta
            try:
                cursor.execute(sql5, args0)
                cursor.execute(sql6, args1)
                cursor.execute(sql7, args2)
                db.commit()
                logger.info("count by day subtable update success")
            except:
                logger.error("every count by day subtable update false")
                db.rollback()
    cursor.close()
    db.close()

def recivemsg():
    kafkaConfig = updateconfig.read_kafka()
    consumer = KafkaConsumer(kafkaConfig["topic1"],group_id = "updateDay",auto_offset_reset='earliest',
                             bootstrap_servers=[kafkaConfig["host"]])
    for message in consumer:
        if int(message.key.decode('utf-8')) == 0:
            logger.info("receive new shotno {}".format(message.value.decode('utf-8')))
            updateByDay()
            updatestatus()
if __name__ == "__main__":
    recivemsg()