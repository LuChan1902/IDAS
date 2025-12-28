import datetime
import json
import os
import subprocess
import pymysql
import logging
import sched
import time
import logging
logger = logging.getLogger('mdsonline')
logger.setLevel(logging.INFO)
fh = logging.FileHandler('mdsonline.log',mode='a')
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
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
    process = subprocess.Popen(command, shell=True, stdout=subprocess.PIPE)
    output, _ = process.communicate()
    result = output.split()[0]
    ctime = datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    logger.info("The MDS server online statistics result is: " + str(result))
    args = (result, ctime, nodeId)
    return args
def updatedb():
    database_config = read_file_path()
    db = pymysql.connect(host=database_config['host'], port=database_config['port'], user=database_config['user'],
                         passwd=database_config['password'], db=database_config['database'])
    sql = """UPDATE access_mds_online SET user_sum = %s , ctime = %s WHERE node_id = %s"""
    args = getAccessInfo("ps ax | grep mdsplus | wc", 20412)
    cursor = db.cursor()
    try:
        cursor.execute(sql,args)
        db.commit()
        logger.info("MDS online statistics result: [sum]"+ str(args[0][0]) +" insert MySQL")
    except pymysql.Error as e:
        logger.error("MySQL insertion error: %s", str(e))
        db.rollback()
    cursor.close()
    db.close()
if __name__ == "__main__":
    logger.info("MDSPlus online statistics info compute start...")
    updatedb()