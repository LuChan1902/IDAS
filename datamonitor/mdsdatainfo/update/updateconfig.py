import json
def read_rabbitmq():
    with open("../config.json") as json_file:
        config = json.load(json_file)["rabbitMQ"]
    return config
def read_filesize_config():
    """"读取json配置文件"""
    with open("../config.json") as json_file:
        config = json.load(json_file)["filesizedb"]
    return config

def read_kafka():
    with open("../config.json") as json_file:
        config = json.load(json_file)["kafka"]
    return config

def read_mongo_config():
    with open("../config.json") as json_file:
        config = json.load(json_file)["metadatadb"]
    return config

def read_redis():
    with open("../config.json") as json_file:
        config = json.load(json_file)["redis"]
    return config
def read_file_path():
    with open("../config.json") as json_file:
        config = json.load(json_file)["filelocation"]
    return config
def read_file_path():
    with open("../config.json") as json_file:
        config = json.load(json_file)["filelocation"]
    return config