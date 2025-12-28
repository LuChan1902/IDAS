import datetime
import logging
import os
import subprocess

import pymysql
import insertconfig
# 0 2 * * * source activate py3.6 && python /storageinfo/storageeast.py && source deactivate

dir_path = os.path.dirname(os.path.realpath(__file__))
logger = logging.getLogger('storageeast')
logger.setLevel(logging.INFO)
fh = logging.FileHandler(os.path.join(dir_path, 'storageeast.log'),mode='a')
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
def getStorageinfo():
    command = "df"
    output = subprocess.check_output(command, shell=True).decode('utf-8')
    lines = output.split('\n')[1:-1]  # 去除标题行和空行
    df_list = [line.split() for line in lines]
    return df_list
def updatedb():
    mysqlpath = insertconfig.read_filesize_config()
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    cursor = db.cursor()
    sql = """UPDATE storage_info SET size_sum = %s , used_sum = %s , avail_sum = %s , storage_rate = %s , ctime = %s WHERE storage_ip = %s"""
    sql1= """UPDATE storage_type_info SET size_sum = %s , used_sum = %s , avail_sum = %s , storage_rate = %s , ctime = %s WHERE storage_type_id = %s"""
    sql2 = """SELECT SUM(size_sum) , SUM(used_sum),SUM(avail_sum) FROM storage_info WHERE storage_type_id = %s"""
    dflist = getStorageinfo()
    for dfinfo in dflist:
        if ':' in dfinfo[0]:
            storageIp = dfinfo[0].split(":")[0]
            tb = 1024 * 1024 * 1024
            sizeSum = float(dfinfo[1]) / tb
            usedSum = float(dfinfo[2]) / tb
            availSum = float(dfinfo[3]) / tb
            rate = float(dfinfo[4].replace('%',''))
            ctime = datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")
            arg = (int(sizeSum),round(usedSum,3),round(availSum,3),rate,ctime,storageIp)
            try:
                cursor.execute(sql, arg)
                db.commit()
            except Exception as e:
                logger.error(e)
                db.rollback()
        else:
            continue
    cursor.execute(sql2, 1)
    newinfo = cursor.fetchone()
    cursor.execute(sql2, 2)
    archinfo = cursor.fetchone()
    ratenew = round(newinfo[1] / float(newinfo[0]) * 100, 3)
    ratearch = round(archinfo[1] / float(archinfo[0]) * 100, 3)
    utime = datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    arg1 = (float(newinfo[0]),round(newinfo[1],3) ,round(newinfo[2],3),ratenew,utime,1)
    arg2 = (float(archinfo[0]),round(archinfo[1],3) ,round(archinfo[2],3),ratearch,utime,2)
    sql3 = """UPDATE storage_statistics_info SET storage_sum = %s , storage_used = %s , storage_avail = %s , storage_rate = %s , ctime = %s WHERE id = 1"""
    sql4 = """SELECT SUM(size_sum),SUM(used_sum),SUM(avail_sum) FROM storage_type_info"""
    try:
        cursor.execute(sql1, arg1)
        cursor.execute(sql1, arg2)
        logger.info("UPDATE storage_type_info {} ".format(arg1))
        logger.info("UPDATE storage_type_info {} ".format(arg2))
        db.commit()
    except Exception as e:
        logger.error(e)
        db.rollback()
    cursor.execute(sql4)
    storageinfo = cursor.fetchall()[0]
    # (Decimal('4291'), 2793.446, 1504.6370000000002)
    sumrate = int(storageinfo[1]/float(storageinfo[0]) * 100)
    sumarg = (int(storageinfo[0]),int(storageinfo[1]),int(storageinfo[2]),sumrate,utime)
    try:
        cursor.execute(sql3, sumarg)
        logger.info("UPDATE storage_statistics_info {} ".format(sumarg))
        db.commit()
    except Exception as e:
        logger.error(e)
        db.rollback()
    db.close()
if __name__ == "__main__":
    # print(getStorageinfo())
    logger.info("east storage info update start ... ")
    updatedb()
    logger.info("east storage info update end ... ")