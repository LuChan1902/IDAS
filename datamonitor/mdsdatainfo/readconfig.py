import json
import os

dir_path = os.path.dirname(os.path.realpath(__file__))
def read_mongo_config():
    with open(os.path.join(dir_path, 'config.json')) as json_file:
        config = json.load(json_file)["metadatadb"]
    return config
def read_filesize_config():
    """"读取json配置文件"""
    with open(os.path.join(dir_path, 'config.json')) as json_file:
        config = json.load(json_file)["filesizedb"]
    return config
def read_file_path():
    with open(os.path.join(dir_path, 'config.json')) as json_file:
        config = json.load(json_file)["filelocation"]
    return config

def read_nacos_config():
    with open(os.path.join(dir_path, 'config.json')) as json_file:
        config = json.load(json_file)["nacoscenter"]
    return config

def read_mds():
    with open(os.path.join(dir_path, 'config.json')) as json_file:
        config = json.load(json_file)["mdsAddress"]
    return config

def read_mdsdata():
    with open(os.path.join(dir_path, 'config.json')) as json_file:
        config = json.load(json_file)["mdsData"]
    return config

def read_redis():
    with open(os.path.join(dir_path, 'config.json')) as json_file:
        config = json.load(json_file)["redis"]
    return config
def read_rabbitmq():
    with open(os.path.join(dir_path, 'config.json')) as json_file:
        config = json.load(json_file)["rabbitMQ"]
    return config

def read_kafka():
    with open(os.path.join(dir_path, 'config.json')) as json_file:
        config = json.load(json_file)["kafka"]
    return config
