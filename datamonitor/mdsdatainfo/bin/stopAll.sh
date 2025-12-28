#!/bin/sh
#ps -ef | grep python3 | grep -v grep | awk '{print $2}' | xargs kill -9
JTEVENT=Event
MAINEVENT=east
UPDATEEVENT=update
MD5EVENT=md5
DATASTREAMEVENT=get
echo "========== 【 Discharge monitoring stop】 =========="
ps -ef | grep $JTEVENT | grep -v grep | awk '{print $2}' | xargs kill -9
echo "========== 【 Shot interval data processing stop】 =========="
ps -ef | grep $MAINEVENT | grep -v grep | awk '{print $2}' | xargs kill -9
echo "========== 【 MDSPlus multidimensional computing stop】 =========="
ps -ef | grep $UPDATEEVENT | grep -v grep | awk '{print $2}' | xargs kill -9
echo "========== 【 MD5 calculate stop】 =========="
ps -ef | grep $MD5EVENT | grep -v grep | awk '{print $2}' | xargs kill -9
echo "========== 【 Real time processing stop】 =========="
ps -ef | grep $DATASTREAMEVENT | grep -v grep | awk '{print $2}' | xargs kill -9