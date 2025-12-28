import logging
import os
import time
from itertools import chain
from json import dumps

import pymysql
from kafka import KafkaProducer, KafkaConsumer

import readconfig
# 获取当前脚本所在的目录
script_dir = os.path.dirname(os.path.abspath(__file__))
# 创建 logs 文件夹路径
logs_dir = os.path.join(script_dir, 'logs')
os.makedirs(logs_dir, exist_ok=True)
log_file = os.path.join(logs_dir, 'eaststorageinfo.log')
logger = logging.getLogger('eaststorageinfo')
logger.setLevel(logging.INFO)
fh = logging.FileHandler(log_file)
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
mysqlpath = readconfig.read_filesize_config()

def getMysqlMaxShot():
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """select max(shot) from database_east_info;"""
    # sql = """SELECT shot FROM database_east_info where shot < %s Order by shot desc limit 1"""
    cursor = db.cursor()
    cursor.execute(sql)
    mysqlMaxValue = cursor.fetchone()[0]
    cursor.close()
    db.close()
    return mysqlMaxValue
def inserteastMeta(ospath,shotnum):
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    logger.info("scan ospath ...the metadata shotNum is :" + str(shotnum))
    numdir = str(shotnum // 1000)
    # root_dir = os.path.isdir(ospath)  # 判断传入的是不是还是一个文件夹
    # ['east', 't1', 't2', 't3', 't4', 't5', 't6', 't7', 't8']
    dir_list = os.listdir(ospath)
    # 将传入的文件夹继续遍历到列表中
    cursor = db.cursor()
    sql1 = """SELECT name FROM database_east_info WHERE shot=%s"""
    cursor.execute(sql1, shotnum)
    res = list(chain.from_iterable(cursor.fetchall()))
    insertFileList = []
    for dir in dir_list:
        fsubtree = dir
        curdir = ospath + '/' + dir + '/' + numdir
        filename1 = dir+"_"+str(shotnum)+".characteristics"
        isFile = os.path.exists(curdir+"/"+filename1)
        if isFile == False:
            logger.error(str(shotnum)+"dont have file in east1")
            continue
        filedir = []
        filedir.append(filename1)
        filedir.append(dir+"_"+str(shotnum)+".tree")
        filedir.append(dir+"_"+str(shotnum)+".datafile")
        for file in filedir:
            if file not in res:
                fsize = os.path.getsize(curdir + "/" + file)
                ftime = time.strftime("%Y-%m-%d %H:%M:%S", time.localtime((os.path.getmtime(curdir + "/" + file))))
                insertFileList.append((shotnum,fsubtree,file,ftime,fsize,0))
            else:
                continue
    for args in insertFileList:
        sql = """INSERT INTO database_east_info(shot,subtree,name,ftime,fsize,md5) VALUES (%s,%s,%s,%s,%s,%s)"""
        try:
            cursor.execute(sql, args)
            db.commit()
            logger.info(str(shotnum) + "success insert metadata1")
        except:
            db.rollback()
            continue
    cursor.close()
    db.close()
def inserteast1Meta(ospath,shotnum):
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    logger.info("scan ospath ...the meta1data shotNum is: "+str(shotnum))
    numdir = str(shotnum // 1000)
    dir_list = os.listdir(ospath)
    cursor = db.cursor()
    sql1 = """SELECT name FROM database_east1_info WHERE shot=%s"""
    cursor.execute(sql1, shotnum)
    res = list(chain.from_iterable(cursor.fetchall()))
    # 将传入的文件夹继续遍历到列表中
    insertFileList = []
    for dir in dir_list:
        fsubtree = dir
        curdir = ospath + '/' + dir + '/' + numdir
        filename1 = dir+"_"+str(shotnum)+".characteristics"
        isFile = os.path.exists(curdir+"/"+filename1)
        if isFile == False:
            logger.error(str(shotnum)+"dont have file in east1")
            continue
        filedir = []
        filedir.append(filename1)
        filedir.append(dir+"_"+str(shotnum)+".tree")
        filedir.append(dir+"_"+str(shotnum)+".datafile")
        for file in filedir:
            if file not in res:
                fsize = os.path.getsize(curdir + "/" + file)
                ftime = time.strftime("%Y-%m-%d %H:%M:%S", time.localtime((os.path.getmtime(curdir + "/" + file))))
                insertFileList.append((shotnum,fsubtree,file,ftime,fsize,0))
            else:
                continue
    for args in insertFileList:
        sql = """INSERT INTO database_east1_info(shot,subtree,name,ftime,fsize,md5) VALUES (%s,%s,%s,%s,%s,%s)"""
        try:
            cursor.execute(sql, args)
            db.commit()
            logger.info(str(shotnum) + "success insert metadata1")
        except:
            db.rollback()
            continue
    cursor.close()
    db.close()
def sendMsg(key,msg):
    kafkaConfig = readconfig.read_kafka()
    producer = KafkaProducer(
        bootstrap_servers=[kafkaConfig["host"]],
        key_serializer=lambda x: dumps(x).encode('utf-8'),
        value_serializer=lambda x: str(x).encode('utf-8')
    )
    # 发送Kafka消息
    producer.send(kafkaConfig['topic1'], key=key,value = msg)
    logger.info('Send message: {}'.format(msg))
    time.sleep(1)
def updatestatus(status):
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """UPDATE system_current_status SET filemetadata = %s WHERE id = 2"""
    cursor = db.cursor()
    try:
        cursor.execute(sql,status)
        db.commit()
    except:
        db.rollback()
    cursor.close()
    db.close()
def getMetaInsert(curshotNum):
    logger.info("recive shot num: "+str(curshotNum))
    mysqlMaxShot = getMysqlMaxShot()
    if mysqlMaxShot >= curshotNum:
        time.sleep(5)
    else:
        for i in range(mysqlMaxShot, curshotNum+1):
            logger.info("Start get new shot storage")
            inserteastMeta(readconfig.read_file_path()['path1'], i)
            updatestatus(1)
            inserteast1Meta(readconfig.read_file_path()['path2'], i)
            updatestatus(2)
            logger.info("End get new shot storage")
            try:
                sendMsg(0,i)
            except:
                continue
            # try 发送消息

def recivemsg():
    kafkaConfig = readconfig.read_kafka()
    consumer = KafkaConsumer(kafkaConfig["topic2"],group_id = "eaststorage",auto_offset_reset='earliest',
                             bootstrap_servers=[kafkaConfig["host"]])
    for message in consumer:
        if int(message.key.decode('utf-8')) == 1:
            logger.info("Pulse end,start GET data: "+ message.value.decode('utf-8'))
            # curshot = message.value.decode('utf-8')
            getMetaInsert(int(message.value.decode('utf-8')))
        else:
            logger.info("Pulse start")
            continue
if __name__ == "__main__":
    recivemsg()



