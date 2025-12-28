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
logger = logging.getLogger('gateonline')
logger.setLevel(logging.INFO)
# 2. Create a file handler for writing to log files
fh = logging.FileHandler('gateonline.log',mode='a')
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
    # run shell "nxserver --list|grep 192.168.180.61|wc"
    command = cmd
    output = subprocess.check_output(command, shell=True)
    # extract first number
    result = output.decode().split()[0]
    ctime = datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    logger.info("The "+str(nodeId)+" server online statistics result is: "+str(result))
    args = (result,ctime,nodeId)
    return args
def updatedb():
    database_config = read_file_path()
    db = pymysql.connect(host=database_config['host'], port=database_config['port'], user=database_config['user'],
                         passwd=database_config['password'], db=database_config['database'])
    sql = """UPDATE access_gate_online SET user_sum = %s , ctime = %s WHERE node_id = %s"""
    # ！！！补充nxserver路径！！！否则执行结果为0！！！
    server1 = getAccessInfo("nxserver --list|grep 192.168.180.61|wc",18061)
    time.sleep(1)
    server2 = getAccessInfo("nxserver --list|grep 192.168.180.62|wc",18062)
    time.sleep(1)
    server3 = getAccessInfo("nxserver --list|grep 192.168.180.63|wc",18063)
    time.sleep(1)
    server4 = getAccessInfo("nxserver --list|grep 192.168.180.64|wc",18064)
    serverSum = (int(server1[0]) + int(server2[0])+int(server3[0])+int(server4[0]),datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S"),18003)
    logger.info("The Gate server online statistics result is: " + str(serverSum[0]))
    cursor = db.cursor()
    try:
        cursor.execute(sql,server1)
        cursor.execute(sql,server2)
        cursor.execute(sql,server3)
        cursor.execute(sql,server4)
        cursor.execute(sql,serverSum)
        db.commit()
        logger.info("Gate online statistics result: [sum]"+ str(serverSum[0]) + " [61]"+server1[0]+" [62]"+server2[0]+" [63]"+server3[0]+" [64]"+server4[0] + " insert MySQL")
    except pymysql.Error as e:
        logger.error("MySQL insertion error: %s", str(e))
        db.rollback()
    cursor.close()
    db.close()
if __name__ == "__main__":
    logger.info("Gate online statistics info compute start...")
    updatedb()
    logger.info("Gate online statistics info compute end...")