import logging
import sys
import pymysql
import redis
import updateonfig
# 文件夹外的py脚本均为测试脚本，对应于多个待补充功能
# 计算坐标，只算过一次，后续需要动态变化

pool = redis.ConnectionPool(host="202.127.205.60",password = "cascas")
r = redis.Redis(connection_pool=pool)
mysqlpath = readconfig.read_filesize_config()
logging.basicConfig(filename='../log/offtimeCompute.log',
                    format='[%(asctime)s-%(filename)s-%(levelname)s:%(message)s]', level=logging.INFO, filemode='a',
                    datefmt='%Y-%m-%d%I:%M:%S %p')
def getShotList(shot):
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    sql = """SELECT shot_num FROM storage_count_by_shot WHERE shot_num > %s and shot_num != 900000"""
    cursor = db.cursor()
    cursor.execute(sql,shot)
    list = cursor.fetchall()
    cursor.close()
    db.close()
    shotList = []
    for i in list:
        shotList.append(i[0])
    return shotList
def computeAndinsert():
    db = pymysql.connect(host=mysqlpath['host'], port=mysqlpath['port'], user=mysqlpath['user'],
                         password=mysqlpath['password'], database=mysqlpath['database'],
                         charset=mysqlpath['charset'])
    # 1. 使用redis做缓存，存储当前计算到的炮号，如果redis没有值，那就设为0
    shot = int(r.get('CoordinateShot:').decode('utf8')) if r.get('CoordinateShot:') != None else 0
    # 2. 从数据库中取出shot列表
    shotList = getShotList(shot)
    cursor = db.cursor()
    # 3. 获取maxshot，求解x和y，获取计算区间
    sql1 = """SELECT MAX(shot_num) FROM storage_count_by_shot where shot_num != 900000"""
    cursor.execute(sql1)
    maxShot = cursor.fetchone()[0]
    # 4. 获取上一次最后计算的坐标,需要结合上面的值确定此次更新区间
    sql = """SELECT xdata,ydata,shot_num FROM shot_coordinate_details ORDER BY id DESC limit 1"""
    cursor.execute(sql)
    lastinfo = cursor.fetchall()
    sql2 = """INSERT INTO shot_coordinate_details(coord,xdata,ydata,shot_num) VALUES (%s,%s,%s,%s)"""
    ymax = maxShot // 400
    if len(lastinfo) != 0:
        lastx = lastinfo[0][0]
        lasty = lastinfo[0][1]
        for x in range(lastx + 1, 400):
            excuteShot = 400 * lasty + x
            if excuteShot in shotList:
                coor = [x, lasty, 1]
                args = (str(coor), x, lasty, excuteShot)
                try:
                    cursor.execute(sql2, args)
                    db.commit()
                    r.set('CoordinateShot:', excuteShot)
                    logging.info(str(excuteShot) + ' coodinate is ' + str(coor) + 'insert db')
                except:
                    db.rollback()
                    logging.error(str(coor) + 'insert db error')
            else:
                if excuteShot > maxShot:
                    sys.exit(0)
                else:
                    coor = [x, lasty, 0]
                    args = (str(coor), x, lasty, excuteShot)
                    try:
                        cursor.execute(sql2, args)
                        db.commit()
                        logging.info(str(coor) + ' execute result not active shot , weight is 0 and insert db')
                    except:
                        db.rollback()
                        logging.error(str(coor) + 'insert db error')
        for y in range(lasty + 1, ymax + 1):
            for x in range(0, 400):
                excuteShot = 400 * y + x
                if excuteShot in shotList:
                    coor = [x, y, 1]
                    args = (str(coor), x, y, excuteShot)
                    try:
                        cursor.execute(sql2, args)
                        db.commit()
                        r.set('CoordinateShot:', excuteShot)
                        logging.info(str(excuteShot) + ' coodinate is ' + str(coor) + 'insert db')
                    except:
                        db.rollback()
                        logging.error(str(coor) + 'insert db error')
                else:
                    if excuteShot > maxShot:
                        sys.exit(0)
                    else:
                        coor = [x, y, 0]
                        args = (str(coor), x, y, excuteShot)
                        try:
                            cursor.execute(sql2, args)
                            db.commit()
                            logging.info(str(coor) + ' execute result not active shot , weight is 0 and insert db')
                        except:
                            db.rollback()
                            logging.error(str(coor) + 'insert db error')
    else:
        for y in range(0, ymax + 1):
            for x in range(0, 400):
                excuteShot = 400 * y + x
                if excuteShot in shotList:
                    coor = [x, y, 1]
                    args = (str(coor), x, y, excuteShot)
                    try:
                        cursor.execute(sql2, args)
                        db.commit()
                        r.set('CoordinateShot:', excuteShot)
                        logging.info(str(excuteShot) + ' coodinate is ' + str(coor) + 'insert db')
                    except:
                        db.rollback()
                        logging.error(str(coor) + 'insert db error')
                else:
                    if excuteShot > maxShot:
                        sys.exit(0)
                    else:
                        coor = [x, y, 0]
                        args = (str(coor), x, y, excuteShot)
                        try:
                            cursor.execute(sql2, args)
                            db.commit()
                            logging.info(str(coor) + ' execute result not active shot , weight is 0 and insert db')
                        except:
                            db.rollback()
                            logging.error(str(coor) + 'insert db error')

    cursor.close()
    db.close()

if __name__ == "__main__":
    kafkaConfig = updateconfig.read_kafka()
    producer = KafkaProducer(
        bootstrap_servers=[kafkaConfig["host"]],
        key_serializer=lambda x: dumps(x).encode('utf-8'),
        value_serializer=lambda x: str(x).encode('utf-8')
    )
    # 发送Kafka消息:newFilePath
    producer.send(kafkaConfig['topic3'],key=0,value="hi")
    print("success")
    # computeAndinsert()