import json
import os

dir_path = os.path.dirname(os.path.realpath(__file__))
def read_filesize_config():
    """"读取json配置文件"""
    with open(os.path.join(dir_path, 'config.json')) as json_file:
        config = json.load(json_file)["filesizedb"]
    return config
def read_kafka():
    with open(os.path.join(dir_path, 'config.json')) as json_file:
        config = json.load(json_file)["kafka"]
    return config

