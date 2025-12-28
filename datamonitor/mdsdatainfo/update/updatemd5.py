# 新的md5实时采集探针，calcmd5后面切换成离线采集的程序，不在用于实时

import hashlib
import logging
import os
import time
from itertools import takewhile, repeat

import multiprocessing as mp
import pymysql
import json
#
from kafka import KafkaConsumer

import updateconfig

BUFFER=1024*1024*2048
project_dir = os.path.dirname(os.path.abspath(__file__))
# 获取上一级目录的路径
parent_dir = os.path.dirname(project_dir)
# 创建日志文件夹路径
log_folder = os.path.join(parent_dir, 'logs')
os.makedirs(log_folder, exist_ok=True)
# 设置日志文件路径
log_file = os.path.join(log_folder, 'updatemd5.log')
# 创建日志记录器
logger = logging.getLogger('updatemd5')
logger.setLevel(logging.INFO)
# 创建文件处理器
fh = logging.FileHandler(log_file)
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')

mysqlpath = updateconfig.read_filesize_config()
locationpath = updateconfig.read_file_path()
def getMd5max():
    with open("calcmd5.json", "r", encoding="utf-8") as f:
        return json.load(f)
def updateMd5max(newinfo):
    with open("calcmd5.json", "w", encoding="utf-8") as f:
        json.dump(newinfo, f)
def getMetadataMaxShot():
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """SELECT max(shot) FROM database_east_info"""
    cursor = db.cursor()
    cursor.execute(sql)
    meta = cursor.fetchone()[0]
    cursor.close()
    db.close()
    return meta
def getMeta1dataMaxShot():
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """SELECT max(shot) FROM database_east1_info"""
    cursor = db.cursor()
    cursor.execute(sql)
    meta1 = cursor.fetchone()[0]
    cursor.close()
    db.close()
    return meta1
def udpateEastMd5info(curport,treename,path):
    numdir = str(curport // 1000)
    namelist = [treename + "_" + str(curport) + ".characteristics", treename + "_" + str(curport) + ".datafile",
                treename + "_" + str(curport) + ".tree"]
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    cursor = db.cursor()
    for name in namelist:
        fullFilepath = path + '/' + numdir + '/' + name
        isFile = os.path.exists(fullFilepath)
        if isFile == False:
            continue
        with open(fullFilepath, "rb") as fa:
            buf_gen = takewhile(lambda x: x, (fa.read(BUFFER) for _ in repeat(None)))
            md5 = hashlib.md5()
            for line in buf_gen:
                md5.update(line)
            fmd5 = md5.hexdigest()
        try:
            args = (fmd5, name)
            updatesql = """UPDATE database_east_info SET md5 = %s  WHERE name = %s """
            cursor.execute(updatesql, args)
            db.commit()
            logger.info("update meta " + name + " md5")
        except:
            db.rollback()
    try:
        prosql = """UPDATE system_current_status SET update_md5 = update_md5 + %s WHERE id = 2"""
        cursor.execute(prosql, 1)
        db.commit()
        logger.info(treename + "collect complete,status update complete")
    except:
        db.rollback()
    cursor.close()
    db.close()
def insertMd5InEastMeta(lastport,curport):
    for shot in range(lastport+1,curport+1):
        logger.info("update {} east info md5".format(shot))
        pool = mp.Pool(mp.cpu_count())
        # 多进程提升性能
        pool.starmap_async(udpateEastMd5info, ((shot,'east',locationpath['east']),(shot,'t1',locationpath['t1']),(shot,'t2',locationpath['t2']),
                                               (shot,'t3',locationpath['t3']),(shot,'t4',locationpath['t4']),(shot,'t5',locationpath['t5']),
                                               (shot,'t6',locationpath['t6']),(shot,'t7',locationpath['t7']),(shot,'t8',locationpath['t8'])))
        pool.close()
        pool.join()
        jsonMeta = getMd5max()
        jsonMeta['FilesizeMetaMD5Port:'] = shot
        updateMd5max(jsonMeta)
def udpateEast1Md5info(curport,treename,path):
    numdir = str(curport // 1000)
    namelist = [treename + "_" + str(curport) + ".characteristics", treename + "_" + str(curport) + ".datafile",
                treename + "_" + str(curport) + ".tree"]
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    cursor = db.cursor()
    for name in namelist:
        fullFilepath = path + '/' + numdir + '/' + name
        isFile = os.path.exists(fullFilepath)
        if isFile == False:
            continue
        with open(fullFilepath, "rb") as fa:
            buf_gen = takewhile(lambda x: x, (fa.read(BUFFER) for _ in repeat(None)))
            md5 = hashlib.md5()
            for line in buf_gen:
                md5.update(line)
            fmd5 = md5.hexdigest()
        try:
            args = (fmd5, name)
            updatesql = """UPDATE database_east1_info SET md5 = %s  WHERE name = %s """
            cursor.execute(updatesql, args)
            db.commit()
            logger.info("update meta " + name + " md5")
        except:
            db.rollback()
    try:
        prosql = """UPDATE system_current_status SET update_md5 = update_md5 + %s WHERE id = 2"""
        cursor.execute(prosql, 1)
        db.commit()
        logger.info(treename + "collect complete,status update complete")
    except:
        db.rollback()
    cursor.close()
    db.close()
def insertMd5InEast1Meta(lastport,curport):
    for shot in range(lastport+1,curport+1):
        logger.info("update {} east_1 info md5".format(shot))
        pool1 = mp.Pool(mp.cpu_count())
        # 多进程提升性能
        pool1.starmap_async(udpateEast1Md5info, ((shot,'east_1',locationpath['east1']),(shot,'e1t1',locationpath['e1t1']),(shot,'e1t2',locationpath['e1t2']),
                                               (shot,'e1t3',locationpath['e1t3']),(shot,'e1t4',locationpath['e1t4']),(shot,'e1t5',locationpath['e1t5']),
                                               (shot,'e1t6',locationpath['e1t6']),(shot,'e1t7',locationpath['e1t7']),(shot,'e1t8',locationpath['e1t8'])))
        pool1.close()
        pool1.join()
        jsonMeta = getMd5max()
        jsonMeta['FilesizeMeta1MD5Port:'] = shot
        updateMd5max(jsonMeta)
def updateMd5(shotNo):
    metaMaxShot = getMetadataMaxShot()
    meta1MaxShot = getMeta1dataMaxShot()
    jsonMeta = getMd5max()
    redisMeta = jsonMeta['FilesizeMetaMD5Port:']
    redisMeta1 = jsonMeta['FilesizeMeta1MD5Port:']
    # 没有新纪录不更新
    if redisMeta >= metaMaxShot and redisMeta1 >= meta1MaxShot:
        time.sleep(5)
    else:
        insertMd5InEast1Meta(redisMeta1,shotNo)
        insertMd5InEastMeta(redisMeta,shotNo)
def recivemsg():
    kafkaConfig = updateconfig.read_kafka()
    consumer = KafkaConsumer(kafkaConfig["topic1"],group_id = "updatemd5",
                             bootstrap_servers=[kafkaConfig["host"]])
    for message in consumer:
        if int(message.key.decode('utf-8')) == 0:
            logger.info("receive new shotno {}".format(message.value.decode('utf-8')))
            updateMd5(int(message.value.decode('utf-8')))
if __name__ == "__main__":
    recivemsg()