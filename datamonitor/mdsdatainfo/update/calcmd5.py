import hashlib
import logging
import os
import time
from itertools import takewhile, repeat

import multiprocessing as mp
import pymysql
import json

# 1. 用redis缓存当前md5值取到哪里；metadata MD5 file port = getFromRedis metadata1 MD5 file port = getFromRedis
# 2. 获取数据库metadta和metadata1列表：redis中没有值，就获取全部列表值，有值就获取大于redis中炮号的值列表。
# 3. 遍历列表，取一个炮号，根据炮号取所有该炮好对应的文件名和md5，如果一个（）中md5为0，那就拼接再去计算；
# 4. metadata中的炮号，是arch1和arch2的east中的数据。107之前的都在arch1；108开始120628结束在arch2；120629开始在new
# 5. 判断完成后，拼接路径，读md5；根据shot值更新数据库。先更新eastdata 在更新east_1_data.
# 6. 列表遍历完成后，更新redis中的值。
#
from kafka import KafkaConsumer

import updateconfig

BUFFER=1024*1024*2048
project_dir = os.path.dirname(os.path.abspath(__file__))
# 获取上一级目录的路径
parent_dir = os.path.dirname(project_dir)
# 创建日志文件夹路径
log_folder = os.path.join(parent_dir, 'logs')
os.makedirs(log_folder, exist_ok=True)
# 设置日志文件路径
log_file = os.path.join(log_folder, 'calcmd5.log')
# 创建日志记录器
logger = logging.getLogger('calcmd5')
logger.setLevel(logging.INFO)
# 创建文件处理器
fh = logging.FileHandler(log_file)
fh.setLevel(logging.INFO)
formatter = logging.Formatter('%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')

mysqlpath = updateconfig.read_filesize_config()

def getMd5max():
    with open("calcmd5.json", "r", encoding="utf-8") as f:
        return json.load(f)
def updateMd5max(newinfo):
    with open("calcmd5.json", "w", encoding="utf-8") as f:
        json.dump(newinfo, f)
def insertMd5InEastMeta(curport):
    logger.info("update east info md5")
    global subtreedir
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    cursor = db.cursor()
    if curport == None:
        sql = """SELECT shot FROM database_east_info group by shot"""
        cursor.execute(sql)
        list = cursor.fetchall()
    else:
        sql = """SELECT shot FROM database_east_info where shot >= %s group by shot"""
        cursor.execute(sql,curport)
        list = cursor.fetchall()
    for i in list:
        sql1 = """SELECT name,md5 FROM database_east_info WHERE shot = %s"""
        cursor.execute(sql1, i[0])
        nameMd5 = cursor.fetchall()
        filepath = updateconfig.read_file_path()
        # 进度更新步长
        for item in nameMd5:
            name = item[0]
            fmd5 = item[1]
            if fmd5 != '0':
                logger.info(name+"md5 not 0")
                continue
            else:
                # 子树下的目录
                if i[0] == 0:
                    fullFilepath = filepath['path3'] + '/' + 'east' + '/' + 'model' + '/' + name
                elif i[0] // 1000 <= 107:
                    # 分割name 获取subtree
                    namecut = name.split('_')
                    if len(namecut) > 2:
                        subtree = namecut[0] + '_'+namecut[1]
                    else:
                        subtree = namecut[0]
                    if i[0] // 1000 < 10:
                        subtreedir = "00" + str(i[0] // 1000)
                    elif 10 <= i[0] // 1000 < 100:
                        subtreedir = "0" + str(i[0] // 1000)
                    else:
                        subtreedir = str(i[0] // 1000)
                    fullFilepath = filepath['path3'] + '/'+subtree +'/'+ subtreedir +'/'+ name
                #     离线的是i【0】区间需要修改
                elif i[0] // 1000 >= 108 and i[0] <= 129208:
                    namecut = name.split('_')
                    if len(namecut) > 2:
                        subtree = namecut[0] + '_' + namecut[1]
                    else:
                        subtree = namecut[0]
                    fullFilepath = filepath['path5'] + '/'+subtree +'/'+ str(i[0] // 1000) +'/'+ name
                else:
                    namecut = name.split('_')
                    if len(namecut) > 2:
                        subtree = namecut[0] + '_' + namecut[1]
                    else:
                        subtree = namecut[0]
                    fullFilepath = filepath['path1'] +'/'+subtree +'/'+ str(i[0] // 1000) +'/'+ name
                isFile = os.path.exists(fullFilepath)
                if isFile == False:
                    continue
                with open(fullFilepath, "rb") as fa:
                    buf_gen = takewhile(lambda x: x, (fa.read(BUFFER) for _ in repeat(None)))
                    md5 = hashlib.md5()
                    for line in buf_gen:
                        md5.update(line)
                    fmd5 = md5.hexdigest()
                try:
                    args = (fmd5, name)
                    updatesql = """UPDATE database_east_info SET md5 = %s  WHERE name = %s """
                    prosql = """UPDATE system_current_status SET update_md5 = update_md5 + %s WHERE id = 2"""
                    cursor.execute(updatesql,args)
                    cursor.execute(prosql, 1)
                    db.commit()
                    logger.info("update meta " + name + " md5")
                except:
                    db.rollback()
        jsonMeta = getMd5max()
        jsonMeta['FilesizeMetaMD5Port:'] = i[0]
        updateMd5max(jsonMeta)
    cursor.close()
    db.close()
def insertMd5InEast1Meta(curport):
    logger.info("update east_1 info md5")
    global subtreedir
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    cursor = db.cursor()
    if curport == None:
        sql = """SELECT shot FROM database_east1_info group by shot"""
        cursor.execute(sql)
        list = cursor.fetchall()
    else:
        sql = """SELECT shot FROM database_east1_info where shot >= %s group by shot"""
        cursor.execute(sql,curport)
        list = cursor.fetchall()
    for i in list:
        sql1 = """SELECT name,md5 FROM database_east1_info WHERE shot = %s"""
        cursor.execute(sql1, i[0])
        nameMd5 = cursor.fetchall()
#         (('east_1_9433.datafile', '0'), ('east_1_9433.characteristics', '0'), ('east_1_9433.tree', '0'))
        filepath = updateconfig.read_file_path()
        for item in nameMd5:
            name = item[0]
            fmd5 = item[1]
            if fmd5 != '0':
                logger.info(name+"md5 not 0")
                continue
            else:
                # 子树下的目录
                if i[0] == 0:
                    fullFilepath = filepath['path4'] + '/' + 'east_1' + '/' + 'model' + '/' + name
                elif i[0] // 1000 <= 107:
                    # 分割name 获取subtree
                    namecut = name.split('_')
                    if len(namecut) > 2:
                        subtree = namecut[0] + '_'+namecut[1]
                    else:
                        subtree = namecut[0]
                    if i[0] // 1000 < 10:
                        subtreedir = "00" + str(i[0] // 1000)
                    elif 10 <= i[0] // 1000 < 100:
                        subtreedir = "0" + str(i[0] // 1000)
                    else:
                        subtreedir = str(i[0] // 1000)
                    fullFilepath = filepath['path4'] + '/'+subtree +'/'+ subtreedir +'/'+ name
                elif i[0] // 1000 >= 108 and i[0] <= 129208:
                    namecut = name.split('_')
                    if len(namecut) > 2:
                        subtree = namecut[0] + '_' + namecut[1]
                    else:
                        subtree = namecut[0]
                    fullFilepath = filepath['path6'] + '/'+subtree +'/'+ str(i[0] // 1000) +'/'+ name
                else:
                    namecut = name.split('_')
                    if len(namecut) > 2:
                        subtree = namecut[0] + '_' + namecut[1]
                    else:
                        subtree = namecut[0]
                    fullFilepath = filepath['path2'] +'/'+subtree +'/'+ str(i[0] // 1000) +'/'+ name
                isFile = os.path.exists(fullFilepath)
                if isFile == False:
                    continue
                with open(fullFilepath, "rb") as fa:
                    buf_gen = takewhile(lambda x: x, (fa.read(BUFFER) for _ in repeat(None)))
                    md5 = hashlib.md5()
                    for line in buf_gen:
                        md5.update(line)
                    fmd5 = md5.hexdigest()
                try:
                    args = (fmd5, name)
                    updatesql = """UPDATE database_east1_info SET md5 = %s  WHERE name = %s """
                    prosql = """UPDATE system_current_status SET update_md5 = update_md5 + %s WHERE id = 2"""
                    cursor.execute(updatesql,args)
                    cursor.execute(prosql,1)
                    db.commit()
                    logger.info("update meta1" + name + " md5")
                except:
                    db.rollback()
        jsonMeta = getMd5max()
        jsonMeta['FilesizeMeta1MD5Port:'] = i[0]
        updateMd5max(jsonMeta)
    cursor.close()
    db.close()
def getMetadataMaxShot():
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """SELECT max(shot) FROM database_east_info"""
    cursor = db.cursor()
    cursor.execute(sql)
    meta = cursor.fetchone()[0]
    cursor.close()
    db.close()
    return meta
def getMeta1dataMaxShot():
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """SELECT max(shot) FROM database_east1_info"""
    cursor = db.cursor()
    cursor.execute(sql)
    meta1 = cursor.fetchone()[0]
    cursor.close()
    db.close()
    return meta1

def updateMd5():
    metaMaxShot = getMetadataMaxShot()
    meta1MaxShot = getMeta1dataMaxShot()
    # 由redis修改为文件读写
    jsonMeta = getMd5max()
    redisMeta = jsonMeta['FilesizeMetaMD5Port:']
    redisMeta1 = jsonMeta['FilesizeMeta1MD5Port:']
    # redisMeta = int(r.get('FilesizeMetaMD5Port:').decode('utf8')) if r.get('FilesizeMetaMD5Port:')!= None else 0
    # redisMeta1 = int(r.get('FilesizeMeta1MD5Port:').decode('utf8')) if r.get('FilesizeMeta1MD5Port:') != None else 0
    if redisMeta >= metaMaxShot and redisMeta1 >= meta1MaxShot:
        time.sleep(60)
    else:
        # print(redisMeta)
        # # 创建两个进程并分别执行函数
        # p1 = mp.Process(target=insertMd5InEastMeta, args=(redisMeta,))
        # p2 = mp.Process(target=insertMd5InEast1Meta, args=(redisMeta1,))
        #
        # # 启动进程
        # p1.start()
        # p2.start()
        #
        # # 等待两个进程执行完毕
        # p1.join()
        # p2.join()
        # pool = mp.Pool(mp.cpu_count())
        # # 多进程提升性能
        # pool.apply_async(insertMd5InEastMeta,(redisMeta))
        # pool.apply_async(insertMd5InEast1Meta, (redisMeta1))
        # pool.close()
        # pool.join()
        insertMd5InEastMeta(redisMeta)
        insertMd5InEast1Meta(redisMeta1)
def recivemsg():
    kafkaConfig = updateconfig.read_kafka()
    consumer = KafkaConsumer(kafkaConfig["topic1"],group_id = "calcmd5",auto_offset_reset='earliest',
                             bootstrap_servers=[kafkaConfig["host"]])
    for message in consumer:
        if int(message.key.decode('utf-8')) == 0:
            logger.info("receive new shotno {}".format(message.value.decode('utf-8')))
            updateMd5()
if __name__ == "__main__":
    # jsonMeta = getMd5max()
    # jsonMeta['FilesizeMeta1MD5Port:'] = 1
    # updateMd5max(jsonMeta)
    recivemsg()
    # updateMd5()
#     下一步，接收文件元数据采集完成然后更新


