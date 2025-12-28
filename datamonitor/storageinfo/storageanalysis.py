import datetime
import logging
import os
import subprocess

import pymysql
import insertconfig

dir_path = os.path.dirname(os.path.realpath(__file__))
logger = logging.getLogger('storageanalysis')
logger.setLevel(logging.INFO)
fh = logging.FileHandler(os.path.join(dir_path, 'storageanalysis.log'),mode='a')
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
def getStorageinfo():
    command = "df | grep data1"
    output = subprocess.check_output(command, shell=True).decode('utf-8')
    lines = output.split('\n') # 去除标题行和空行
    df_list = [line.split() for line in lines]
    return df_list
def updatedb():
    mysqlpath = insertconfig.read_filesize_config()
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    cursor = db.cursor()
    sql = """UPDATE storage_info SET size_sum = %s , used_sum = %s , avail_sum = %s , storage_rate = %s , ctime = %s WHERE storage_name = %s"""
    sql1= """UPDATE storage_type_info SET size_sum = %s , used_sum = %s , avail_sum = %s , storage_rate = %s , ctime = %s WHERE storage_type_id = %s"""
    sql2 = """SELECT SUM(size_sum) , SUM(used_sum),SUM(avail_sum) FROM storage_info WHERE storage_type_id = %s"""
    dfinfo = getStorageinfo()[0]
    logger.info(dfinfo)
    tb = 1024 * 1024 * 1024
    sizeSum = float(dfinfo[1]) / tb
    usedSum = float(dfinfo[2]) / tb
    availSum = float(dfinfo[3]) / tb
    rate = float(dfinfo[4].replace('%',''))
    ctime = datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    arg = (int(sizeSum),round(usedSum,3),round(availSum,3),rate,ctime,"das")
    try:
        cursor.execute(sql, arg)
        logger.info("analysis update success, sum is {},used is {} , avail is {}".format(sizeSum,usedSum,availSum))
        db.commit()
    except Exception as e:
        logger.error(e)
        db.rollback()
    cursor.execute(sql2, 4)
    selfinfo = cursor.fetchone()
    selfrate = round(selfinfo[1] / float(selfinfo[0]) * 100, 3)
    arg1 = (float(selfinfo[0]),selfinfo[1] ,selfinfo[2],selfrate,datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S"),4)
    logger.info(arg1)
    try:
        cursor.execute(sql1, arg1)
        db.commit()
        logger.info("analysis type update success")
    except Exception as e:
        logger.error(e)
        db.rollback()
    db.close()
if __name__ == "__main__":
    logger.info("analysis storage info update start ... ")
    updatedb()
    logger.info("analysis storage info update end ... ")