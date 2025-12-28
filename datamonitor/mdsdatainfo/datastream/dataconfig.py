import json
import os


def read_filesize_config():
    """"读取json配置文件"""
    with open("../config.json") as json_file:
        config = json.load(json_file)["filesizedb"]
    return config


def read_file_path():
    with open('../config.json') as json_file:
        config = json.load(json_file)["filelocation"]
    return config

def read_kafka():
    with open('../config.json') as json_file:
        config = json.load(json_file)["kafka"]
    return config