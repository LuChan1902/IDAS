import datetime
import json
import os
import subprocess
import pymysql
import logging
import sched
import time
import logging
# 1. create logger
logger = logging.getLogger('csonline')
logger.setLevel(logging.INFO)
# 2. Create a file handler for writing to log files
fh = logging.FileHandler('csonline.log',mode='a')
fh.setLevel(logging.INFO)
# 3. log construction:# %(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
# 4. Add formatter to file handler
fh.setFormatter(formatter)
# 5. Add formatter to logger
logger.addHandler(fh)
# python3.6
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')

# read config file
dir_path = os.path.dirname(os.path.realpath(__file__))

def read_file_path():
    with open(os.path.join(dir_path, 'config.json')) as json_file:
        config = json.load(json_file)["database"]
    return config
def getAccessInfo(cmd , nodeId):
    command = cmd
    output = subprocess.check_output(command, shell=True)
    result = output.decode().split()[0]
    ctime = datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    if nodeId != 40:
        logger.info("The "+str(nodeId)+" server online statistics result is: "+str(result))
    else:
        logger.info("The CS server online statistics result is: " + str(result))
    args = (result, ctime, nodeId)
    return args
def updatedb():
    database_config = read_file_path()
    db = pymysql.connect(host=database_config['host'], port=database_config['port'], user=database_config['user'],passwd=database_config['password'], db=database_config['database'])
    sql = """UPDATE access_cs_online SET user_sum = %s , ctime = %s WHERE node_id = %s"""
    sql1 = """UPDATE access_cs_online SET user_sum = %s , ctime = %s WHERE node_id = 20540"""
    sql2 = """SELECT SUM(user_sum) FROM access_cs_online WHERE node_id != 20540"""
    args = getAccessInfo("who | wc", 20541)
    # for i in range(1,9):
    #     args.append(getAccessInfo("nxserver --list|grep 192.168.180."+str(40+i)+"|wc",40+i))
    cursor = db.cursor()
    cursor.execute(sql2)
    userSum = cursor.fetchone()[0]
    try:
        cursor.execute(sql,args)
        cursor.execute(sql1,(userSum,datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")))
        db.commit()
        logger.info("CS online statistics result: [sum]"+ str(args[0][0]) +" insert MySQL")
    except pymysql.Error as e:
        logger.error("MySQL insertion error: %s", str(e))
        db.rollback()
    cursor.close()
    db.close()
if __name__ == "__main__":
    logger.info("CS online statistics info compute start...")
    updatedb()