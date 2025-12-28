#测试实验元数据中samplenum字段能否使用freq*daqtime替换size函数，size需要遍历整个信号树，非常耗时
import MDSplus
from pymongo import MongoClient

import updateconfig

mongoConfig = updateconfig.read_mongo_config()
client = MongoClient(mongoConfig["url"])
db = client.get_database("meta_database")
metaCollection = db.get_collection("meta_collection")
resourceCollection = db.get_collection("resource")
hashCollection = db.get_collection("hash_table")
sample = 0
old = 0
def getSizeInfoa(connection, sigName):
    tcl = "SIZE(\\" + sigName + ")"
    try:
        res = int(connection.get(tcl).data())
    except:
        res = "error"
    return res
def getSizeInfo(connection,sigName):
    tcl = "\\" + sigName + ":daqtime"
    tcl1 = "\\" + sigName + ":freq"
    try:
        daqtime = connection.get(tcl).data()
        freq = connection.get(tcl1).data()
        print(daqtime,freq)
        res = str(daqtime * freq)
    except:
        res = "error"
    return res
if __name__ == "__main__":
    connection = MDSplus.connection.Connection("202.127.204.12")
    connection.openTree("east", 106915)
    tcl1 = f"TCL(\"set def t2\")"
    # print(getSizeInfoa(connection,'AXUV_DIV1'))
    print(type(getSizeInfo(connection, 'AXUV_DIV1')))
    # cursor = metaCollection.find({"idx_shot":106915}, {"idx_shot":1,"signal_metadata.idx_signame":1,"signal_metadata.daqtime":1,"signal_metadata.freq":1,"signal_metadata.samplenum":1})
    # for record in cursor:
    #     shotNo = record["idx_shot"]
    #     for item in record["signal_metadata"]:
    #         old = item["samplenum"]
    #         if item["daqtime"] == "error" or item["freq"] == "error":
    #             continue
    #         else:
    #             print(item)
    #             # print(item["daqtime"],item["freq"],sample)
    #             sample += int(item["daqtime"].split(".")[0]) * int(item["freq"])
    # print(sample)
    # print(old)
