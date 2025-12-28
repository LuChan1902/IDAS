# 给curshot赋个初始值
import logging
import os
import time
from json import dumps

import pymysql
from kafka import KafkaProducer
import jtconfig
# 获取项目目录的绝对路径
project_dir = os.path.dirname(os.path.abspath(__file__))
# 获取上一级目录的路径
parent_dir = os.path.dirname(project_dir)
# 创建日志文件夹路径
log_folder = os.path.join(parent_dir, 'logs')
os.makedirs(log_folder, exist_ok=True)
# 设置日志文件路径
log_file = os.path.join(log_folder, 'startEvent.log')
# 创建日志记录器
logger = logging.getLogger('startEvent')
logger.setLevel(logging.INFO)
# 创建文件处理器
fh = logging.FileHandler(log_file)
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
#curShot改成通过数据库抓吧，要不总错误
curShot = 129160
mdspath = jtconfig.read_mdsdata()
def sendMsg(msg,key):
    kafkaConfig = jtconfig.read_kafka()
    producer = KafkaProducer(
        bootstrap_servers=[kafkaConfig["host"]],
        key_serializer=lambda x: dumps(x).encode('utf-8'),
        value_serializer=lambda x: str(x).encode('utf-8')
    )
    # 发送Kafka消息:newFilePath
    producer.send(kafkaConfig['topic2'],key=key,value=msg)
    logger.info('Send end message: {}'.format(msg))

def updateStatus():
    storagepath = jtconfig.read_filesize_config()
    db1 = pymysql.connect(host=storagepath['host'], port=storagepath['port'], user=storagepath['user'],password=storagepath['password'], database=storagepath['database'],charset=storagepath['charset'])
    # sql1 ="""UPDATE system_current_status SET end=0, filemetadata=0 , expemetadata=0 , campdata=0,update_by_year=0,update_by_month=0,
    # update_by_day=0,update_by_shot=0,update_by_campaign = 0,update_md5=0,update_mdsplustree=0,update_staticsinfo=0,update_offstream = 0 where id = 2"""
    sql1 ="""UPDATE system_current_status SET end=0 where id = 2"""
    cursor = db1.cursor()
    try:
        cursor.execute(sql1)
        db1.commit()
        logger.info('update success')
    except:
        db1.rollback()
    cursor.close()
    db1.close()
def getMysqlMaxShot():
    db = pymysql.connect(host=mdspath['host'], port=mdspath['port'], user=mdspath['user'],
                         password=mdspath['password'], database=mdspath['database'], charset=mdspath['charset'])
    global curShot
    sql = """ SELECT treeshot FROM `new_shot`"""
    # 接收到消息，0为开始，-1为结束，由此构建放电开始、结束监听器
    cursor = db.cursor()
    cursor.execute(sql)
    mysqlMaxValue = cursor.fetchone()[0]
    if int(mysqlMaxValue) != curShot:
        curShot = int(mysqlMaxValue)
        updateStatus()
        sendMsg(curShot,0)
    else:
        logger.info("shot number is :{},not change".format(curShot))
        time.sleep(5)
    cursor.close()
    db.close()
def getStorageMaxShot():
    global curShot
    storagepath = jtconfig.read_filesize_config()
    db1 = pymysql.connect(host=storagepath['host'], port=storagepath['port'], user=storagepath['user'],
                         password=storagepath['password'], database=storagepath['database'], charset=storagepath['charset'])
    sql = """ SELECT max(shot_num) FROM `database_count_by_shot`"""
    # 接收到消息，0为开始，-1为结束，由此构建放电开始、结束监听器
    cursor = db1.cursor()
    cursor.execute(sql)
    curShot = cursor.fetchone()[0]
    cursor.close()
    db1.close()
if __name__ == "__main__":
    #先获取storage——count-by-shot最大值，更新程序中的curshot，再判断变化
    getStorageMaxShot()
    while 1:
        logger.info("start query current shot")
        getMysqlMaxShot()