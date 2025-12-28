import json
import os

dir_path = os.path.dirname(os.path.realpath(__file__))
def read_kafka():
    with open("../config.json") as json_file:
        config = json.load(json_file)["kafka"]
    return config

def read_mdsdata():
    with open("../config.json") as json_file:
        config = json.load(json_file)["mdsData"]
    return config
def read_filesize_config():
    """"读取json配置文件"""
    with open('../config.json') as json_file:
        config = json.load(json_file)["filesizedb"]
    return config