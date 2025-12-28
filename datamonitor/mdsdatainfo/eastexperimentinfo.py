import concurrent
import datetime
import json
import logging
import multiprocessing as mp
import os
import time

import pymysql
from MDSplus import mdsExceptions
from kafka import KafkaConsumer, KafkaProducer
from pymongo import MongoClient
import MDSplus.connection
import readconfig
# log config
script_dir = os.path.dirname(os.path.abspath(__file__))
logs_dir = os.path.join(script_dir, 'logs')
os.makedirs(logs_dir, exist_ok=True)
log_file = os.path.join(logs_dir, 'eastexperimentinfo.log')
logger = logging.getLogger('eastexperimentinfo')
logger.setLevel(logging.INFO)
fh = logging.FileHandler(log_file)
fh.setLevel(logging.INFO)
formatter = logging.Formatter(
    '%(asctime)s [%(levelname)s] [%(filename)s %(funcName)s line:%(lineno)d] [%(process)d-%(thread)d] %(message)s')
fh.setFormatter(formatter)
logger.addHandler(fh)
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')

mysqlpath = readconfig.read_filesize_config()
# 创建共享字典
manager = mp.Manager()
signal_metadata = manager.list()
signalSum = mp.Value('i',0)
def getMetaInfo(connection, sigName, key):
    tcl = "\\" + sigName + ":" + key
    try:
        res = str(connection.get(tcl).data())
    except:
        res = "error"
    return res
def getSizeInfo(connection,sigName):
    tcl = "\\" + sigName + ":daqtime"
    tcl1 = "\\" + sigName + ":freq"
    try:
        daqtime = connection.get(tcl).data()
        freq = connection.get(tcl1).data()
        res = str(daqtime * freq)
    except:
        res = "error"
    return res
# def getSizeInfo(connection, sigName):
#     tcl = "SIZE(\\" + sigName + ")"
#     try:
#         res = int(connection.get(tcl).data())
#     except:
#         res = "error"
#     return res
# def getMetaInfo(sigName, key):
#     global connection
#     tcl = "\\" + sigName + ":" + key
#     try:
#         res = str(connection.get(tcl).data())
#     except:
#         res = "error"
#     return res
#
# def getSizeInfo(sigName):
#     global connection
#     tcl = "SIZE(\\" + sigName + ")"
#     try:
#         res = int(connection.get(tcl).data())
#     except:
#         res = "error"
#     return res
def multiShotdata(shot_number):
    docu = {"idx_shot": shot_number}
    signal_metadata[:] = []
    pool = mp.Pool(mp.cpu_count())
    # 多进程提升性能
    pool.starmap_async(getSignalinfoBytreeid, ((1,shot_number),(2,shot_number),(3,shot_number),(4,shot_number)
                                                    ,(5,shot_number),(6,shot_number),(7,shot_number),(8,shot_number)))
    pool.close()
    pool.join()
    docu["signal_metadata"] = list(signal_metadata)
    return docu
def process_result(result):
    try:
        print(result)
    except Exception as e:
        print(f"Error in process: {e}")
def getSignalinfoBytreeid(treeid,shot_number):
    global connection
    logger.info(f"-open t{treeid} siglist error")
    connection = MDSplus.connection.Connection("202.127.204.12")
    connection.openTree("east", shot_number)
    try:
        tcl1 = f"TCL(\"set def t{treeid}\")"
        status = connection.get(tcl1)
        if status & 1 == 1:
            tcl2 = "TCL(\"dir\",_output)"
            status = connection.get(tcl2)
            if status & 1 == 1:
                tcl3 = f"_output"
                sigstr = connection.get(tcl3).replace("\n", "").replace(" ", "")[8:]
                siglist = sigstr.split("Total")[0].split(":")[1:]
                signalSum.value = signalSum.value + len(siglist)
                idx_tree = "east"
                idx_subtree = f"t{treeid}"
                # print(generate_metadata(connection, idx_tree, idx_subtree, 'PXI19046_S')) 函数功能验证通过
                # 多进程提升性能,list拼接完毕，传输三个参数,但是mds的connction不能作为参数调用，
                # 而采用全局变量的形式在程序执行过程中出现GetMdsMsg shutdown connection 0: bad msg header, header.ndims=84, client_type=1错误
                # argslist = [( idx_tree, idx_subtree, signame) for signame in siglist]
                # innerpool = mp.Pool()
                # innerpool.starmap_async(generate_metadata,argslist)
                # innerpool.close()
                # innerpool.join()
                mid_generator = ({
                        "idx_tree": idx_tree,
                        "idx_subtree": idx_subtree,
                        "idx_signame": signame,
                        "samplenum": getSizeInfo(connection, signame),
                        "createtime": getMetaInfo(connection, signame, "createtime"),
                        "daqtime": getMetaInfo(connection, signame, "daqtime"),
                        "freq": getMetaInfo(connection, signame, "freq"),
                        "ftrans": getMetaInfo(connection, signame, "ftrans"),
                        "fzero": getMetaInfo(connection, signame, "fzero"),
                        "fzoom": getMetaInfo(connection, signame, "fzoom"),
                        "segnum": getMetaInfo(connection, signame, "segnum"),
                        "segtime": getMetaInfo(connection, signame, "segtime"),
                        "sigunit": getMetaInfo(connection, signame, "sigunit"),
                        "trigtime": getMetaInfo(connection, signame, "trigtime"),
                        "uimax": getMetaInfo(connection, signame, "uimax"),
                        "uiswing": getMetaInfo(connection, signame, "uiswing")
                    }
                    for signame in siglist)
                for item in mid_generator:
                    signal_metadata.append(item)
                logger.info(f"{shot_number} : t{treeid} metainfo dedicate data success ")
                sqldb = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                                        password=mysqlpath['password'], database=mysqlpath['database'],
                                        charset=mysqlpath['charset'])
                cursor = sqldb.cursor()
                sql = """UPDATE system_current_status SET expemetadata = expemetadata + 1 WHERE id = 2"""
                try:
                    cursor.execute(sql)
                    sqldb.commit()
                    logger.info("success update")
                except:
                    sqldb.rollback()
                cursor.close()
                sqldb.close()
            else:
                logger.error(f"-open t{treeid} siglist error")
            connection.disconnect()

        else:
            logger.error(f"open t{treeid} tree error")
    except mdsExceptions.MDSplusException as e:
        logger.error(f"Error: Failed to open tree for shot {shot_number}. Reason: {e}")

# def getShotData(shot_number):
#     # logger.info("start get mds data")
#     global connection
#     docu = {"idx_shot": shot_number}
#     # signal_metadata :[{},{},{}]
#     for treeid in range(1,9):
#         try:
#             connection = MDSplus.connection.Connection("202.127.204.12")
#             connection.openTree("east", shot_number)
#             tcl1 = f"TCL(\"set def t{treeid}\")"
#             status = connection.get(tcl1)
#             if status & 1 == 1:
#                 tcl2 = "TCL(\"dir\",_output)"
#                 status = connection.get(tcl2)
#                 if status & 1 == 1:
#                     tcl3 = f"_output"
#                     sigstr = connection.get(tcl3).replace("\n","").replace(" ","")[8:]
#                     siglist = sigstr.split("Total")[0].split(":")[1:]
#                     signalSum.value = signalSum.value + len(siglist)
#                     idx_tree = "east"
#                     idx_subtree = f"t{treeid}"
#                     siglist = iter(siglist)
#                     for signame in siglist:
#                         idx_signame = signame
#                         samplenum = getSizeInfo(connection,signame)
#                         createtime = getMetaInfo(connection,signame,"createtime")
#                         daqtime = getMetaInfo(connection,signame,"daqtime")
#                         freq = getMetaInfo(connection,signame,"freq")
#                         ftrans = getMetaInfo(connection,signame,"ftrans")
#                         fzero = getMetaInfo(connection,signame,"fzero")
#                         fzoom = getMetaInfo(connection,signame,"fzoom")
#                         segnum = getMetaInfo(connection,signame,"segnum")
#                         segtime = getMetaInfo(connection,signame,"segtime")
#                         sigunit = getMetaInfo(connection,signame,"sigunit")
#                         trigtime = getMetaInfo(connection,signame,"trigtime")
#                         uimax = getMetaInfo(connection,signame,"uimax")
#                         uiswing = getMetaInfo(connection,signame,"uiswing")
#                         cursigdoc = {"idx_tree":idx_tree,"idx_subtree":idx_subtree,"idx_signame":idx_signame,"samplenum":samplenum,"createtime":createtime,"daqtime":daqtime,"freq":freq,"ftrans":ftrans,
#                                      "fzero":fzero,"fzoom":fzoom,"segnum":segnum,"segtime":segtime,"sigunit":sigunit,"trigtime":trigtime,"uimax":uimax,"uiswing":uiswing}
#                         signal_metadata.append(cursigdoc)
#                     # logger.info(f"{shot_number} : t{treeid} metainfo dedicate data success ")
#                 else:
#                     logger.error(f"-open t{treeid} siglist error")
#                 connection.disconnect()
#             else:
#                 logger.error(f"open t{treeid} tree error")
#                 continue
#         except mdsExceptions.MDSplusException as e:
#             logger.error(f"Error: Failed to open tree for shot {shot_number}. Reason: {e}")
#             continue
#         finally:
#             connection.disconnect()
#             logger.info("MDSPlus disconnection")
#     docu["signal_metadata"] = signal_metadata
#     logger.info("end get mds data")
#     return docu
#

# 获取ipm信号的freq元素对应的值的指令  tip = connection.get("\\ipm:freq");getMetaInfo(connection, "ipm", "daqtime");getSieInfo(connection, "ipm")
# 执行TCL指令

def insertMetadata(curshotNum):
    mongoConfig = readconfig.read_mongo_config()
    # 1.获取数据采集区间,[Mongo resource表中的最大值,接收到消息的value值]
    client = MongoClient(mongoConfig["url"])
    db = client.get_database("meta_database")
    metaCollection = db.get_collection("meta_collection")
    resourceCollection = db.get_collection("resource")
    hashCollection = db.get_collection("hash_table")
    mongoMaxShot = metaCollection.find_one({}, {"_id": 0, "idx_shot": 1}, sort=[("idx_shot", -1)])["idx_shot"]
    curshotsum = 0
    for curshot in range(mongoMaxShot+1, curshotNum+1):
        curshotsum += 1
        signalSum.value = 0
        # 2. 循环炮号区间，获取mds中数据并构建文档
        document = multiShotdata(curshot)
        if signalSum.value == 0:
            continue
        # 3. insert into mongodb
        in1 = metaCollection.insert_one(document)
        if in1.acknowledged:
            logger.info(f"{curshot} metadata insert mongodb success")
        else:
            logger.error(f"{curshot} metadata insert mongodb fail")

        # 4. insert hash table
        orderid = hashCollection.find_one({}, {"Order": 1}, sort=[("Order", -1)])["Order"] + 1
        hashdoc = {"Order":orderid,"shotId":curshot,"signal_num":signalSum.value}
        in2 = hashCollection.insert_one(hashdoc)
        if in2.acknowledged:
            logger.info(f"{curshot} hash value insert hash_table success")
        else:
            logger.error(f"{curshot} hash value insert hash_table fail")
        sendMsg(1,curshot)
    # 5. update resource table

    oldresource = resourceCollection.find_one({})
    oldresource["shotNum"] = str(int(oldresource["shotNum"]) + curshotsum)
    oldresource["maxShot"] = str(curshotNum)
    oldresource["SignalNum"] = str(signalSum.value)
    oldresource["LastExtract"] = datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    oldresource["signalRecordSum"] = int(list(hashCollection.aggregate([{ '$group': {'_id': None, 'totalScore': { '$sum': '$signal_num'}}}]))[0]['totalScore'])
    newresource = {"$set": oldresource}
    # 更新单个文档
    result = resourceCollection.update_one({"idx":"resource"},newresource)
    if result.modified_count > 0:
        logger.info("resource table update success")
    else:
        logger.error("resource table update fail")
    client.close()
def sendMsg(key,msg):
    kafkaConfig = readconfig.read_kafka()
    producer = KafkaProducer(
        bootstrap_servers=[kafkaConfig["host"]],
        key_serializer=lambda x: json.dumps(x).encode('utf-8'),
        value_serializer=lambda x: str(x).encode('utf-8')
    )
    # 发送Kafka消息
    producer.send(kafkaConfig['topic1'], key=key,value = msg)
    logger.info('Send message: {}'.format(msg))
    time.sleep(1)

def recivemsg():
    kafkaConfig = readconfig.read_kafka()
    consumer = KafkaConsumer(kafkaConfig["topic2"], group_id="eastexperiment", auto_offset_reset='earliest',
                             bootstrap_servers=[kafkaConfig["host"]])
    for message in consumer:
        if int(message.key.decode('utf-8')) == 1:
            logger.info("Pulse end,start GET east experiment metadata: " + message.value.decode('utf-8'))
            insertMetadata(int(message.value.decode('utf-8')))
        else:
            logger.info("Pulse start")
            continue

if __name__ == "__main__":
    # insertMetadata(138575)
    recivemsg()
    # multiShotdata(138576)
    # logger.info("start")
    # print(datetime.datetime.now())
    # for i in range(10):
    #     multiShotdata(137919)
    # print(datetime.datetime.now())
    # getSignalinfoBytreeid(2,137919)
    # print(signalSum.value)
    # print(signal_metadata)
    # logger.info("end")