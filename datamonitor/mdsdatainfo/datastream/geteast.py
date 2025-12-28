import datetime
import logging
import os
import time

import pymysql
from kafka import KafkaConsumer
import dataconfig

mysqlpath = dataconfig.read_filesize_config()
curshot = None
project_dir = os.path.dirname(os.path.abspath(__file__))
parent_dir = os.path.dirname(project_dir)
log_folder = os.path.join(parent_dir, 'logs')
os.makedirs(log_folder, exist_ok=True)
log_file = os.path.join(log_folder, 'geteast.log')
logger = logging.getLogger('geteast')
logger.setLevel(logging.INFO)
fh = logging.FileHandler(log_file)
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')

def getSumsize(ospath):
    numdir = str(curshot // 1000)
    curdir = ospath  + '/' + numdir
    filename1 = 'east' + "_" + str(curshot) + ".characteristics"
    isFile = os.path.exists(curdir + "/" + filename1)
    if isFile == False:
        logger.error(str(curshot) + "dont have file in east")
        return 0
    filedir = []
    filedir.append(filename1)
    filedir.append('east' + "_" + str(curshot) + ".tree")
    filedir.append('east' + "_" + str(curshot) +".datafile")
    sumsize = 0
    for file in filedir:
        fsize = os.path.getsize(curdir + "/" + file)
        sumsize += fsize
    #     mb
    return sumsize * 0.0000000009313
def insertNewInfo(sumsize):
    db = pymysql.connect(host=mysqlpath["host"], port=mysqlpath["port"], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    cursor = db.cursor()
    sql = """INSERT INTO database_east_datastream(shot_num,datastream,ctime,subtree) values (%s,%s,%s,%s)"""
    # 0:sum数据；1：east数据；2：east_1数据
    args = (curshot,sumsize,datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S"),1)
    cursor.execute(sql,args)
    db.commit()
    cursor.close()
    db.close()
def updateInfo(sumsize):
    db = pymysql.connect(host=mysqlpath["host"], port=mysqlpath["port"], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    cursor = db.cursor()
    sql = """UPDATE database_east_datastream SET datastream = %s,ctime = %s WHERE shot_num = %s"""
    args = (sumsize,datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S"),curshot)
    cursor.execute(sql,args)
    db.commit()
    cursor.close()
    db.close()
def recivemsg():
    global curshot
    kafkaConfig = dataconfig.read_kafka()
    consumer = KafkaConsumer(kafkaConfig['topic2'],group_id = "east",auto_offset_reset='earliest',
                             bootstrap_servers=[kafkaConfig["host"]])
    # 循环读取消息并进行处理
    while True:
        # 从Kafka中读取消息
        msg = consumer.poll(timeout_ms=1000)
        # 如果有新的消息到达
        if msg:
            # 从消息中提取数据
            for tp, msgs in msg.items():
                for msg in msgs:
                    # 通过key值进行对比，key=0，更新消息，新炮号来了，k=-1，终止了，可以不再读取数据了
                    key = msg.key.decode('utf-8')
                    if int(key) == 0:
                        logger.info("Start")
                        data = msg.value.decode('utf-8')
                        curshot = int(data)
                        sumsize = getSumsize(dataconfig.read_file_path()['east'])
                        # while sumsize == 0:
                        #     sumsize = getSumsize(dataconfig.read_file_path()['east'])
                        insertNewInfo(sumsize)
                        logger.info("Insert New Record")
                    elif int(key) == 1:
                        logger.info("recive end shot info")
                        curshot = None
                        continue
        else:
            # 添加结束判断
            if curshot != None:
                logger.info("update Start")
                sumsize = getSumsize(dataconfig.read_file_path()['east'])
                updateInfo(sumsize)
                time.sleep(5)
                logger.info("Update Record Done")
if __name__ == "__main__":
    recivemsg()