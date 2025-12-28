import datetime
import logging
import os
import subprocess
from json import dumps

import pymysql
from kafka import KafkaProducer

import insertconfig
dir_path = os.path.dirname(os.path.realpath(__file__))
logger = logging.getLogger('selfdaqdatainfo')
logger.setLevel(logging.INFO)
fh = logging.FileHandler(os.path.join(dir_path, 'selfdaqdatainfo.log'),mode='a')
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')

# python3.10
mysqlpath = insertconfig.read_filesize_config()
def insertselfDaq(ospath):
    logger.info("SelfDAQ数据采集开始：")
    # 创建新进程，并连接到标准输出管道
    # 执行 du 命令，并获取输出结果
    result = subprocess.run(['du', ospath, '--max-depth=1', '-ah'], stdout=subprocess.PIPE)
    # 解码字节流为字符串
    output = result.stdout.decode('utf-8')
    # 输出结果
    lines = output.strip().split('\n')
    sizeinfo = []
    for line in lines:
        size, path = line.split('\t')
        if(path == ospath):
            continue
        else:
            sizeinfo.append({"size": size, "path": path})
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    cursor = db.cursor()
    sql = """INSERT INTO database_selfdaq_sizeinfo(selfdaq_id,datasize,ctime) VALUES (%s,%s,%s)"""
    ctime = datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    selfdaq_id = 0
    datasize = 0
    for info in sizeinfo:
        if "reflippj" in info["path"]:
            selfdaq_id = 1
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "reflfluc" in info["path"]:
            selfdaq_id = 2
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "cece" in info["path"]:
            selfdaq_id = 3
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "cxrs" in info["path"] and "ecxrs" not in info["path"] and "pcxrs" not in info["path"]:
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
            args1 = (4, datasize, ctime)
            args2 = (5, datasize, ctime)
            try:
                cursor.execute(sql, args1)
                cursor.execute(sql, args2)
                db.commit()
                logger.info(info["path"]+ "采集完成")
            except:
                db.rollback()
                logger.error(info["path"]+"采集失败")
            continue
        elif "ecxrs" in info["path"]:
            selfdaq_id = 6
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "pcxrs" in info["path"]:
            selfdaq_id = 7
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "dcbes" in info["path"]:
            selfdaq_id = 8
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "dmse" in info["path"]:
            selfdaq_id = 9
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "xeuvs" in info["path"]:
            selfdaq_id = 10
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "xeuvl" in info["path"]:
            selfdaq_id = 11
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "fastvuv" in info["path"]:
            selfdaq_id = 12
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "srvuv" in info["path"]:
            selfdaq_id = 13
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "neutron" in info["path"]:
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
            args1 = (14, datasize, ctime)
            args2 = (15, datasize, ctime)
            try:
                cursor.execute(sql, args1)
                cursor.execute(sql, args2)
                db.commit()
                logger.info(info["path"]+"采集完成")
            except:
                db.rollback()
                logger.error(info["path"]+"采集失败")
            continue
        elif "fild" in info["path"]:
            selfdaq_id = 16
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "vissp" in info["path"]:
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
            args1 = (17, datasize, ctime)
            args2 = (18, datasize, ctime)
            try:
                cursor.execute(sql, args1)
                cursor.execute(sql, args2)
                db.commit()
                logger.info(info["path"]+"采集完成")
            except:
                db.rollback()
                logger.error(info["path"]+"采集失败")
            continue
        elif "gamma" in info["path"]:
            selfdaq_id = 19
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "euv" in info["path"] and "xeuvl" not in info["path"] and "xeuvs" not in info["path"] :
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
            args1 = (20, datasize, ctime)
            args2 = (21, datasize, ctime)
            args3 = (22, datasize, ctime)
            try:
                cursor.execute(sql, args1)
                cursor.execute(sql, args2)
                cursor.execute(sql, args3)
                db.commit()
                logger.info(info["path"]+"采集完成")
            except:
                db.rollback()
                logger.error(info["path"]+"采集失败")
            continue
        elif "ground1" in info["path"]:
            selfdaq_id = 23
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "ground2" in info["path"]:
            selfdaq_id = 24
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "txcs" in info["path"]:
            selfdaq_id = 25
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        elif "pxcs" in info["path"]:
            selfdaq_id = 26
            if "T" in info["size"]:
                datasize = float(info["size"].split('T')[0])
            elif "G" in info["size"]:
                datasize = float(info["size"].split('G')[0]) / 1024
            elif "M" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024
            elif "K" in info["size"]:
                datasize = float(info["size"].split('M')[0]) / 1024 * 1024 * 1024
            else:
                logger.error("possible error")
        args = (selfdaq_id, datasize, ctime)
        try:
            cursor.execute(sql, args)
            db.commit()
            logger.info(info["path"]+"采集完成")
        except:
            db.rollback()
    cursor.close()
    db.close()
    logger.info("SelfDAQ数据采集结束：")
    return ctime
def sendMsg(msg,key):
    kafkaConfig = insertconfig.read_kafka()
    # producer = KafkaProducer(bootstrap_servers=[kafkaConfig["host"]],
    #                          value_serializer = lambda x:json.dumps(x).encode('utf-8'))
    producer = KafkaProducer(
        bootstrap_servers=[kafkaConfig["host"]],
        key_serializer=lambda x: dumps(x).encode('utf-8'),
        value_serializer=lambda x: dumps(x).encode('utf-8')
    )
    # 发送Kafka消息,topic:east-file-info
    producer.send(kafkaConfig['topic3'],key=key,value=msg)
def start():
    # ctime = insertselfDaq('/data1/mds2')
    # sendMsg({"ctime":ctime}, 3)
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    cursor = db.cursor()
    sql1 = """SELECT MAX(ctime) FROM database_selfdaq_sizeinfo limit 1"""
    sql2 = """SELECT MAX(dtime) FROM database_count_by_day"""
    cursor.execute(sql1)
    dbselfCtime = cursor.fetchone()[0]
    cursor.execute(sql2)
    dbEastTime = cursor.fetchone()[0]
    if dbselfCtime.date() <= dbEastTime :
        ctime = insertselfDaq('/data1/mds2')
        sendMsg({"ctime":ctime}, 3)
    else:
        logger.error(datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")+"==>新的放电未开始，不执行数据更新")
    cursor.close()
    db.close()
if __name__ == "__main__":
    start()
