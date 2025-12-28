import logging
import os
from json import dumps
from kafka import KafkaConsumer, KafkaProducer
import MDSplus.connection
import pymysql
import updateconfig
def sendMsg(msg,key):
    kafkaConfig = updateconfig.read_kafka()
    producer = KafkaProducer(
        bootstrap_servers=[kafkaConfig["host"]],
        key_serializer=lambda x: dumps(x).encode('utf-8'),
        value_serializer=lambda x: str(x).encode('utf-8')
    )
    # 发送Kafka消息:newFilePath
    producer.send(kafkaConfig['topic3'],key=key,value=msg)
    print("success")
def recivemsg():
    kafkaConfig = updateconfig.read_kafka()
    consumer = KafkaConsumer(kafkaConfig["topic3"], group_id="text", auto_offset_reset='earliest',
                             bootstrap_servers=[kafkaConfig["host"]])
    for message in consumer:
        print(message)

if __name__ == "__main__":
    # sendMsg("text",0)
    recivemsg()