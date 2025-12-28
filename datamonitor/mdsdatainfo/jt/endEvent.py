import logging
import os
from json import dumps

import MDSplus.connection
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
log_file = os.path.join(log_folder, 'endEvent.log')
# 创建日志记录器
logger = logging.getLogger('endEvent')
logger.setLevel(logging.INFO)
# 创建文件处理器
fh = logging.FileHandler(log_file)
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
def updatestatus():
    mysqlpath = jtconfig.read_filesize_config()
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """UPDATE system_current_status SET end=1 , filemetadata=0 , expemetadata=0 , campdata=0,update_by_year=0,update_by_month=0,
    update_by_day=0,update_by_shot=0,update_by_campaign = 0,update_md5=0,update_mdsplustree=0,update_staticsinfo=0,update_offstream = 0 where id = 2"""
    cursor = db.cursor()
    try:
        cursor.execute(sql)
        db.commit()
    except:
        db.rollback()
    cursor.close()
    db.close()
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
def getStatus():
    # 创建 MDSplus 连接
    connection = MDSplus.connection.Connection('202.127.204.12')
    # 连接到 MDSplus 数据库
    event_info = "TCL(\"WFEVENT SHOT_COMPLETE\")"

    status = connection.get(event_info)
    # 显示数据
    if not status:
        logger.error("Error with WFEVENT command")
    cutshot_event_info =  "CURRENT_SHOT(\"east\") "
    shotnum = connection.get(cutshot_event_info)
    logger.info(shotnum)

    sendMsg(shotnum,1)
    updatestatus()
if __name__ == "__main__":
    # sendMsg(135886, 1)
    while 1:
        getStatus()
