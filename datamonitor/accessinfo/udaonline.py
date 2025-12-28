import datetime
import json
import os
import subprocess
import pymysql
import sched
import time
import logging
logger = logging.getLogger('udaonline')
logger.setLevel(logging.INFO)
fh = logging.FileHandler('udaonline.log',mode='a')
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')
dir_path = os.path.dirname(os.path.realpath(__file__))

def read_file_path():
    with open(os.path.join(dir_path, 'config.json')) as json_file:
        config = json.load(json_file)["database"]
    return config
def udaAccessInfo():
    command = "ps -ax | grep java | wc"
    output = subprocess.check_output(command, shell=True)
    result = output.decode().split()[0]
    return int(result) - 1
def updatedb():
    database_config = read_file_path()
    db = pymysql.connect(host=database_config['host'], port=database_config['port'], user=database_config['user'],passwd=database_config['password'], db=database_config['database'])
    sql = """UPDATE access_uda_online SET user_sum = %s , ctime = %s"""
    userSum = udaAccessInfo()
    ctime = datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    cursor = db.cursor()
    try:
        cursor.execute(sql,(userSum,ctime))
        db.commit()
        logger.info("UDA online statistics result: [sum]"+ str(userSum) +" insert MySQL")
    except pymysql.Error as e:
        logger.error("MySQL insertion error: %s", str(e))
        db.rollback()
    cursor.close()
    db.close()
if __name__ == "__main__":
    logger.info("UDA online statistics info compute start...")
    updatedb()
    # scheduler = sched.scheduler(time.time, time.sleep)
    # def schedule_task():
    #     updatedb()
    #     scheduler.enter(10, 1, schedule_task, ())
    # scheduler.enter(10, 1, schedule_task, ())
    # while True:
    #     scheduler.run()
