# python3.10
import datetime    # mdsMaxshot = getMdsMaxShot()
import json
import logging
import os
import subprocess
from json import dumps
import pymysql
from kafka import KafkaProducer
import insertconfig
dir_path = os.path.dirname(os.path.realpath(__file__))
logger = logging.getLogger('cam1datainfo')
logger.setLevel(logging.INFO)
fh = logging.FileHandler(os.path.join(dir_path, 'cam1datainfo.log'),mode='a')
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
mysqlpath = insertconfig.read_filesize_config()
def insertCamera1(ospath):
    logger.info("Camera1数据采集开始：")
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
    sql = """INSERT INTO database_camera1_sizeinfo(camera1_id,datasize,ctime) VALUES (%s,%s,%s)"""
    ctime = datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    camera1_id = 0
    datasize = 0
    for info in sizeinfo:
        if "vuvi" in info["path"]:
            camera1_id = 1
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
        elif "irccdc" in info["path"]:
            camera1_id = 2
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
        elif "irccdf" in info["path"]:
            camera1_id = 3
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
        elif "irccdk" in info["path"]:
            camera1_id = 4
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
        elif "irccdo" in info["path"]:
            camera1_id = 5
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
        elif "vccdc" in info["path"]:
            camera1_id = 6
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
        elif "vccdf" in info["path"]:
            camera1_id = 7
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
        elif "vccdk" in info["path"]:
            camera1_id = 8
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
        elif "vccdd" in info["path"]:
            camera1_id = 9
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
        elif "vccdg" in info["path"]:
            camera1_id = 10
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
        args = (camera1_id, datasize, ctime)
        try:
            cursor.execute(sql, args)
            db.commit()
            logger.info(info["path"]+ "采集完成")
        except:
            db.rollback()
    cursor.close()
    db.close()
    logger.info("Camera1数据采集结束：")
    return ctime
def sendMsg(msg,key):
    kafkaConfig = insertconfig.read_kafka()
    producer = KafkaProducer(
        bootstrap_servers=[kafkaConfig["host"]],
        key_serializer=lambda x: dumps(x).encode('utf-8'),
        value_serializer=lambda x: dumps(x).encode('utf-8')
    )
    # 发送Kafka消息,topic:other-filesize
    producer.send(kafkaConfig['topic3'],key=key,value=msg)

def start():
    # ctime = insertCamera1('/data1/eastcam')
    # sendMsg({"ctime": ctime}, 1)
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    cursor = db.cursor()
    sql1 = """SELECT MAX(ctime) FROM database_camera1_sizeinfo limit 1"""
    sql2 = """SELECT MAX(dtime) FROM database_count_by_day"""
    cursor.execute(sql1)
    dbCamera1Ctime = cursor.fetchone()[0]
    cursor.execute(sql2)
    dbEastTime = cursor.fetchone()[0]
    if dbCamera1Ctime.date() <= dbEastTime :
        ctime = insertCamera1('/data1/eastcam')
        sendMsg({"ctime":ctime},1)
    else:
        logger.error(datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")+"==>新的放电未开始，不执行数据更新")
    cursor.close()
    db.close()
if __name__ == "__main__":
    start()