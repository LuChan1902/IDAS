import logging
import os

import pymysql
import datetime

from kafka import KafkaConsumer
# 2.更新update_by_month
import updateconfig

project_dir = os.path.dirname(os.path.abspath(__file__))
# 获取上一级目录的路径
parent_dir = os.path.dirname(project_dir)
# 创建日志文件夹路径
log_folder = os.path.join(parent_dir, 'logs')
os.makedirs(log_folder, exist_ok=True)
# 设置日志文件路径
log_file = os.path.join(log_folder, 'updateByMonth.log')
# 创建日志记录器
logger = logging.getLogger('updateByMonth')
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
    sql = """UPDATE system_current_status SET update_by_month = %s WHERE id = 2"""
    cursor = db.cursor()
    try:
        cursor.execute(sql,status)
        db.commit()
    except:
        db.rollback()
    cursor.close()
    db.close()
def updateByMonth():
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """SELECT max(mtime) FROM database_count_by_month"""
    cursor = db.cursor()
    cursor.execute(sql)
    mtime = cursor.fetchone()[0]
    curTimeYear = datetime.datetime.today().year
    curTimeMonth = datetime.datetime.today().month
    timeList = mtime.split('-')
    sql1 = """SELECT sum(fsize)/1073741824 as ysize,count(*) as count,count(DISTINCT shot) as shot_count from  database_east_info WHERE date_format(ftime,'%%Y-%%m') = %s"""
    sql2 = """SELECT sum(fsize)/1073741824 as ysize,count(*) as count,count(DISTINCT shot) as shot_count from  database_east1_info WHERE date_format(ftime,'%%Y-%%m') = %s"""
    sql3 = """UPDATE database_count_by_month SET msize=%s,count=%s,shot_count = %s WHERE mtime = %s and subtree = %s"""
    sql4 = """INSERT INTO database_count_by_month(mtime,msize,count,subtree,shot_count) values (%s,%s,%s,%s,%s)"""
    if int(timeList[0]) < curTimeYear:
        # 1. 跟新表中最新一条记录
        if(int(timeList[1]) < 10):
            monthMaxTime = timeList[0] + '-0' + str(timeList[1])
        else:
            monthMaxTime = timeList[0] + '-' + str(timeList[1])
        cursor.execute(sql1, monthMaxTime)
        eastdata = cursor.fetchall()[0]
        cursor.execute(sql2, monthMaxTime)
        east1data = cursor.fetchall()[0]
        east0 = eastdata[0] if eastdata[0] is not None else 0
        east1 = eastdata[1] if eastdata[1] is not None else 0
        east10 = east1data[0] if east1data[0] is not None else 0
        east11 = east1data[1] if east1data[1] is not None else 0
        args0 = (east0+ east10, east1+ east11,eastdata[2] if eastdata[2] >= east1data[2] else east1data[2],monthMaxTime,0)
        args1 = (east0, east1,eastdata[2], monthMaxTime, 1)
        args2 = (east1, east11, east1data[2], monthMaxTime, 2)
        try:
            cursor.execute(sql3, args0)
            cursor.execute(sql3, args1)
            cursor.execute(sql3, args2)
            db.commit()
            logger.info("update count_by_month's newest item")
        except:
            db.rollback()
        #     count_by_month最新记录update完毕，后面的数据要插入
        # 更新表中最新一条记录年份到本年最后一月的各条记录
        for month in range(int(timeList[1])+1,13):
            if (int(timeList[1]) < 10):
                searchTime = timeList[0] + '-0' + str(timeList[1])
            else:
                searchTime = timeList[0] + '-' + str(timeList[1])
            cursor.execute(sql1,searchTime)
            eastdata = cursor.fetchall()[0]
            cursor.execute(sql2,searchTime)
            east1data = cursor.fetchall()[0]
            if eastdata[2] == 0 and east1data[2] == 0:
                continue
            else:
                size1 = 0 if eastdata[0] is None or eastdata[0] == "" else eastdata[0]
                size2 = 0 if east1data[0] is None or eastdata[0] == "" else east1data[0]
                args0 = (searchTime,size1+size2,eastdata[1]+east1data[1],0,eastdata[2] if eastdata[2] >= east1data[2] else east1data[2])
                args1 = (searchTime,size1, eastdata[1], 1,eastdata[2])
                args2 = (searchTime, size2, east1data[1], 2,east1data[2])
                try:
                    cursor.execute(sql4, args0)
                    cursor.execute(sql4, args1)
                    cursor.execute(sql4, args2)
                    db.commit()
                    logger.info("max year not same,insert old year item in count_by_month")
                except:
                    db.rollback()
        for midYear in range(int(timeList[0])+1,curTimeYear+1):
            # for midMonth in range(1,13):
            #     if (int(timeList[1]) < 10):
            #         insertMidTime = timeList[0] + '-0' + str(timeList[1])
            #     else:
            #         insertMidTime = timeList[0] + '-' + str(timeList[1])
            #             cursor.execute(sql1, insertMidTime)
            #             eastdata = cursor.fetchall()[0]
            #             cursor.execute(sql2, insertMidTime)
            #             east1data = cursor.fetchall()[0]
            #             if eastdata[2] == 0 and east1data[2] == 0:
            #                 continue
            #             else:
            #                 size1 = 0 if eastdata[0] is None or eastdata[0] == "" else eastdata[0]
            #                 size2 = 0 if east1data[0] is None or eastdata[0] == "" else east1data[0]
            #                 args0 = (insertMidTime, size1 + size2, eastdata[1] + east1data[1], 0,
            #                          eastdata[2] if eastdata[2] >= east1data[2] else east1data[2])
            #                 args1 = (insertMidTime, size1, eastdata[1], 1, eastdata[2])
            #                 args2 = (insertMidTime, size2, east1data[1], 2, east1data[2])
            #                 try:
            #                     cursor.execute(sql4, args0)
            #                     cursor.execute(sql4, args1)
            #                     cursor.execute(sql4, args2)
            #                     db.commit()
            #                     logger.info("max year not same,insert mid year item in count_by_month")
            #                 except:
            #                     db.rollback()
            #                     db.close()
            for month in range(1, curTimeMonth+1):
                if (int(month) < 10):
                    searchTime1 = str(midYear) + "-0" + str(month)
                else:
                    searchTime1 = str(midYear) + '-' + str(month)
                cursor.execute(sql1, searchTime1)
                eastdata = cursor.fetchall()[0]
                cursor.execute(sql2, searchTime1)
                east1data = cursor.fetchall()[0]
                if eastdata[2] == 0 and east1data[2] == 0:
                    continue
                else:
                    size1 = 0 if eastdata[0] is None or eastdata[0] == "" else eastdata[0]
                    size2 = 0 if east1data[0] is None or eastdata[0] == "" else east1data[0]
                    args0 = (searchTime1, size1 + size2, eastdata[1] + east1data[1], 0,
                             eastdata[2] if eastdata[2] >= east1data[2] else east1data[2])
                    args1 = (searchTime1, size1, eastdata[1], 1, eastdata[2])
                    args2 = (searchTime1, size2, east1data[1], 2, east1data[2])
                    try:
                        cursor.execute(sql4, args0)
                        cursor.execute(sql4, args1)
                        cursor.execute(sql4, args2)
                        db.commit()
                        logger.info("max year not same,insert current year item in count_by_month")
                    except:
                        db.rollback()
                        db.close()
    elif int(timeList[0]) == curTimeYear:
        monthMaxTime = timeList[0] + '-' + str(timeList[1])
        cursor.execute(sql1, monthMaxTime)
        eastdata = cursor.fetchall()[0]
        cursor.execute(sql2, monthMaxTime)
        east1data = cursor.fetchall()[0]
        east0 = eastdata[0] if eastdata[0] is not None else 0
        east1 = eastdata[1] if eastdata[1] is not None else 0
        east10 = east1data[0] if east1data[0] is not None else 0
        east11 = east1data[1] if east1data[1] is not None else 0
        args0 = (east0+east10,east1+east11,eastdata[2] if eastdata[2] >= east1data[2] else east1data[2],monthMaxTime,0)
        args1 = (east0, east1,eastdata[2], monthMaxTime, 1)
        args2 = (east10, east11, east1data[2], monthMaxTime, 2)
        try:
            cursor.execute(sql3, args0)
            cursor.execute(sql3, args1)
            cursor.execute(sql3, args2)
            db.commit()
            logger.info("update count_by_month's new item")
        except:
            db.rollback()
        for month in range(int(timeList[1])+1, curTimeMonth+1):
            if (month < 10):
                searchTime1  = timeList[0] + '-0' + str(month)
            else:
                searchTime1  = timeList[0] + '-' + str(month)
            cursor.execute(sql1, searchTime1)
            eastdata = cursor.fetchall()[0]
            cursor.execute(sql2, searchTime1)
            east1data = cursor.fetchall()[0]
            east0 = eastdata[0] if eastdata[0] is not None else 0
            east1 = eastdata[1] if eastdata[1] is not None else 0
            east10 = east1data[0] if east1data[0] is not None else 0
            east11 = east1data[1] if east1data[1] is not None else 0
            args0 = (searchTime1, east0 + east10, east1 + east11, 0,
                     eastdata[2] if eastdata[2] >= east1data[2] else east1data[2])
            args1 = (searchTime1, east0, east1, 1, eastdata[2])
            args2 = (searchTime1, east10, east11, 2, east1data[2])
            try:
                cursor.execute(sql4, args0)
                cursor.execute(sql4, args1)
                cursor.execute(sql4, args2)
                db.commit()
                logger.info("max year same,insert new year item in count_by_month")
            except:
                db.rollback()
    else:
        logger.info("count_by_month is alreay new")
    cursor.close()
    db.close()
def recivemsg():
    kafkaConfig = updateconfig.read_kafka()
    consumer = KafkaConsumer(kafkaConfig["topic1"],group_id = "updateMonth",auto_offset_reset='earliest',
                             bootstrap_servers=[kafkaConfig["host"]])
    for message in consumer:
        if int(message.key.decode('utf-8')) == 0:
            logger.info("receive new shotno {}".format(message.value.decode('utf-8')))
            updateByMonth()
            updatestatus(1)
if __name__ == "__main__":
    recivemsg()