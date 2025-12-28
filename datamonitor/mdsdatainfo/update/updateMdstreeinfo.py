# 文件元数据采集完成后更新mdsplus各子树的数据总量，database_mds_treeinfo,单位TB
import datetime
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
log_file = os.path.join(log_folder, 'updateMdstreeinfo.log')
# 创建日志记录器
logger = logging.getLogger('updateMdstreeinfo')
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
    sql = """UPDATE system_current_status SET update_offstream = %s WHERE id = 2"""
    cursor = db.cursor()
    try:
        cursor.execute(sql,status)
        db.commit()
    except:
        db.rollback()
    cursor.close()
    db.close()
def updateMdsinfo():
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    cursor = db.cursor()
    sql1 = """SELECT SUM(fsize)/1099511627776 FROM database_east_info"""
    sql2 = """SELECT SUM(fsize)/1099511627776 FROM database_east1_info"""
    sql3 = """UPDATE database_mds_treeinfo SET tree_size = %s , ctime = %s WHERE tree_name = %s"""
    cursor.execute(sql1)
    eastSum = round(cursor.fetchone()[0],2)
    cursor.execute(sql2)
    east1Sum = round(cursor.fetchone()[0],2)
    ctime = datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    try:
        cursor.execute(sql3,(eastSum,ctime,"east"))
        cursor.execute(sql3, (east1Sum, ctime,"east_1"))
        db.commit()
        logger.info("update database mds datainfo {}".format(eastSum))
    except:
        logger.info("fail database mds datainfo")
        db.rollback()
    cursor.close()
    db.close()
def recivemsg():
    kafkaConfig = updateconfig.read_kafka()
    consumer = KafkaConsumer(kafkaConfig["topic1"],group_id = "updatemdstreeinfo",auto_offset_reset='earliest',
                             bootstrap_servers=[kafkaConfig["host"]])
    for message in consumer:
        if int(message.key.decode('utf-8')) == 0:
            updateMdsinfo()
            updatestatus(1)
    #     # 1 str
if __name__ == "__main__":
    recivemsg()
    # updateMdsinfo()