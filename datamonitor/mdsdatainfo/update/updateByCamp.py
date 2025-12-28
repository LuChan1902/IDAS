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
log_file = os.path.join(log_folder, 'updateByCamp.log')
# 创建日志记录器
logger = logging.getLogger('updateByCamp')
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
    sql = """UPDATE system_current_status SET update_by_campaign = 1 WHERE id = 2"""
    cursor = db.cursor()
    try:
        cursor.execute(sql)
        db.commit()
    except:
        db.rollback()
    cursor.close()
    db.close()
def updateByCampaign():
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """SELECT max(camp_id) FROM database_count_by_campaign"""
    sql1 = """SELECT max(cam_id) FROM campaign_signal_info"""
    cursor = db.cursor()
    cursor.execute(sql)
    countByCamMaxCampId = cursor.fetchone()[0]
    cursor.execute(sql1)
    maxCampId = cursor.fetchone()[0]
    #以上获取最新一轮的id和count_by_cam中统计到的最大轮次id。下面开始处理。所有流程都是先更新，后插入。

    #搜索轮次id对应的起止shot炮号
    sql2 = """SELECT start_shot,end_shot FROM campaign_signal_info WHERE cam_id = %s"""
    cursor.execute(sql2,countByCamMaxCampId)
    res = cursor.fetchall()[0]
    # (120626, None)最新一轮的end_shot == null,所以最新一轮对应的shotsize = 0/null
    start_shot = res[0]
    end_shot = res[1]
    sql3 = """UPDATE database_count_by_campaign SET camp_size=%s,count=%s,shot_count = %s WHERE camp_id = %s"""
    sql4 = """UPDATE database_count_by_campaign_east SET camp_size=%s,count=%s,shot_count = %s WHERE camp_id = %s"""
    sql5 = """UPDATE database_count_by_campaign_east1 SET camp_size=%s,count=%s,shot_count = %s WHERE camp_id = %s"""
    sql6 = """SELECT IFNULL(sum(fsize)/1073741824,0),IFNULL(count(*),0),IFNULL(count(DISTINCT shot),0) from database_east_info where shot between %s and %s"""
    sql7 = """SELECT IFNULL(sum(fsize)/1073741824,0),IFNULL(count(*),0) ,IFNULL(count(DISTINCT shot),0) from database_east1_info where shot between %s and %s"""
    cursor.execute(sql6, (start_shot,end_shot))
    eastdata = cursor.fetchall()[0]
    cursor.execute(sql7, (start_shot,end_shot))
    east1data = cursor.fetchall()[0]
    args0 = (eastdata[0] + east1data[0], eastdata[1] + east1data[1],
             eastdata[2] if eastdata[2] >= east1data[2] else east1data[2], countByCamMaxCampId)
    args1 = (eastdata[0], eastdata[1], eastdata[2], countByCamMaxCampId)
    args2 = (east1data[0], east1data[1], east1data[2], countByCamMaxCampId)
    try:
        cursor.execute(sql3, args0)
        cursor.execute(sql4, args1)
        cursor.execute(sql5, args2)
        db.commit()
        logger.info("count_by_campaign current camp_id update success")
    except:
        logger.error("count_by_campaign current camp_id update false")
        db.rollback()
    for camId in range(countByCamMaxCampId+1,maxCampId+1):
        cursor.execute(sql2, camId)
        res = cursor.fetchall()[0]
        # (120626, None)最新一轮的end_shot == null,所以最新一轮对应的shotsize = 0/null
        new_start_shot = res[0]
        new_end_shot = res[1]
        cursor.execute(sql6, (new_start_shot, new_end_shot))
        eastvalue = cursor.fetchall()[0]
        cursor.execute(sql7, (new_start_shot, new_end_shot))
        east1value = cursor.fetchall()[0]
        sql8 = """INSERT INTO database_count_by_campaign(camp_id,camp_size,count,shot_count) values (%s,%s,%s,%s)"""
        sql9 = """INSERT INTO database_count_by_campaign_east(camp_id,camp_size,count,shot_count) values (%s,%s,%s,%s)"""
        sql10 = """INSERT INTO database_count_by_campaign_east1(camp_id,camp_size,count,shot_count) values (%s,%s,%s,%s)"""
        try:
            args0 = (camId,eastvalue[0] + east1value[0], eastvalue[1] + east1value[1],
                     eastvalue[2] if eastvalue[2] >= east1value[2] else east1value[2] )
            args1 = (camId,eastvalue[0], eastvalue[1], eastvalue[2])
            args2 = (camId,east1value[0], east1value[1], east1value[2])
            cursor.execute(sql8, args0)
            cursor.execute(sql9, args1)
            cursor.execute(sql10, args2)
            db.commit()
            logger.info("count_by_campaign new camp_id insert success")
        except:
            logger.error("count_by_campaign new camp_id insert false")
            db.rollback()
    cursor.close()
    db.close()
def recivemsg():
    kafkaConfig = updateconfig.read_kafka()
    consumer = KafkaConsumer(kafkaConfig["topic1"],group_id = "updateCamp",auto_offset_reset='earliest',
                             bootstrap_servers=[kafkaConfig["host"]])
    for message in consumer:
        if int(message.key.decode('utf-8')) == 0:
            logger.info("receive new shotno {}".format(message.value.decode('utf-8')))
            updateByCampaign()
            updatestatus()
if __name__ == "__main__":
    recivemsg()