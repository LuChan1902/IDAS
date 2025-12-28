#!/bin/bash
PROJECT_NAME=startAll
AUTH=IDAS-auth.jar
ADMIN=User-boot.jar
GATEWAY=IDAS-gateway.jar
EXPERIMENTINFO=ExperimentInfo-boot.jar
SIGNALINFO=Signalinfo-boot.jar
STORAGEKAFKA=Storage-Kafka.jar
LOGBOOK=logbook-boot.jar
DIR=/home/IDAS/webserver

AUTH_port=9099
ADMIN_port=9091
GATEWAY_port=9095
EXPERIMENTINFO_port=8077
LOGBOOK_port=9096
SIGNALINFO_port=8089
STORAGEKAFKA_port=8044

:<<!

Script Use Function：
\[start|stop|restart|status\] , start webserver | stop webserver | restrat webserver | webserver status
./startAll.sh start

!

case "$1" in

start)
        ## User-boot
        echo "========== 【 User jar starting 。。。 】 =========="
        source /etc/profile
        cd $DIR
        nohup java -jar $ADMIN -Dlogging.path=/home/IDAS/logs >/dev/null &
        ADMIN_pid=`ps -ef | grep -w $ADMIN | grep -v "grep" | awk '{print $2}'`
        if \[ -n "$ADMIN_pid" \]; then
        echo "ADMIN pid is $ADMIN_pid"
        sleep 3
            echo -e "【 User-boot jar Startup success 】\\n"
        else
            echo -e "【 User-boot jar Startup failed 】\\n"
        fi

        ## AUTH
        echo "========== 【 AUTH jar starting 。。。 】 =========="
        source /etc/profile
        cd $DIR
        nohup java -jar $AUTH -Dlogging.path=/home/IDAS/logs >/dev/null &
        AUTH_pid=`ps -ef | grep -w $AUTH | grep -v "grep" | awk '{print $2}'`
        if \[ -n "$AUTH_pid" \]; then
        echo "AUTH pid is $AUTH_pid"
        sleep 3
            echo -e "【 AUTH jar Startup success 】\\n"
        else
            echo -e "【 AUTH jar Startup failed 】\\n"
        fi

        ## GATEWAY
        echo "========== 【 GATEWAY jar starting 。。。 】 =========="
        source /etc/profile
        cd $DIR
        nohup java -jar -Dcsp.sentinel.app.type=1 -Dlogging.path=/home/IDAS/logs $GATEWAY >/dev/null &
        GATEWAY_pid=`ps -ef | grep -w $GATEWAY | grep -v "grep" | awk '{print $2}'`
        if \[ -n "$GATEWAY_pid" \]; then
        echo "GATEWAY pid is $GATEWAY_pid"
        sleep 3
            echo -e "[IDAS-gateway jar Startup success 】\\n"
        else
            echo -e "【 IDAS-gateway jar Startup failed 】\\n"
        fi

        ## FILESIZE
        echo "========== 【 EXPERIMENTINFO jar starting 。。。 】 =========="
        source /etc/profile
        cd $DIR
        nohup java -jar $EXPERIMENTINFO -Dlogging.path=/home/IDAS/logs >/dev/null &
        EXPERIMENTINFO_pid=`ps -ef | grep -w $EXPERIMENTINFO | grep -v "grep" | awk '{print $2}'`
        if \[ -n "$EXPERIMENTINFO_pid" \]; then
        echo "EXPERIMENTINFO pid is $EXPERIMENTINFO_pid"
        sleep 3
            echo -e "【 EXPERIMENTINFO-boot jar Startup success 】\\n"
        else
            echo -e "【 EXPERIMENTINFO-boot jar Startup failed 】\\n"
        fi


        echo "========== The start function is completed this time. =========="
        ;;

stop)
        ## ADMIN
        if ps -ef|grep $ADMIN |grep -v "grep" &>/dev/null; then
        pid=`ps -ef | grep $ADMIN | grep -v "grep" | awk '{print $2}'`
            kill -9 ${pid}
            echo "【 User-boot jar Stop success 】"
        else
            echo "========== 【 User-boot jar process does not exist, does not need to be stopped 】=========="
        fi

        ## AUTH
        if ps -ef|grep $AUTH |grep -v "grep" &>/dev/null; then
        pid=`ps -ef | grep $AUTH | grep -v "grep" | awk '{print $2}'`
            kill -9 ${pid}
            echo "【 IDAS-AUTH jar Stop success 】"
        else
            echo "========== 【 IDAS-AUTH jar process does not exist, does not need to be stopped 】=========="
        fi

        ## GATEWAY
        if ps -ef|grep $GATEWAY |grep -v "grep" &>/dev/null; then
        pid=`ps -ef | grep $GATEWAY | grep -v "grep" | awk '{print $2}'`
            kill -9 ${pid}
            echo "【 IDAS-GATEWAY jar Stop success 】"
        else
            echo "========== 【 IDAS-GATEWAY jar process does not exist, does not need to be stopped 】=========="
        fi

        ## EXPERIMENTINFO
        if ps -ef|grep $EXPERIMENTINFO |grep -v "grep" &>/dev/null; then
        pid=`ps -ef | grep $EXPERIMENTINFO | grep -v "grep" | awk '{print $2}'`
            kill -9 ${pid}
            echo "【 EXPERIMENTINFO-boot jar Stop success 】"
        else
            echo "========== 【 EXPERIMENTINFO-boot jar process does not exist, does not need to be stopped 】=========="
        fi
        ;;

restart)
        $0 stop
        sleep 10
        $0 start
        echo "【 All jar packages have been restarted 】"
        ;;

status)
        ## ADMIN
        echo "========== 【 Checking User-boot jar running status 】 =========="
        ADMIN_pid=`ps -ef | grep -w $ADMIN | grep -v "grep" | awk '{print $2}'`
        if \[ -n "$ADMIN_pid" \]; then
            echo -e "【 User-boot jar Normal operation  】\\n"
        else
            echo -e "【 User-boot jar Abnormal operation 】\\n"
        fi

        ## AUTH
        echo "========== 【 Checking IDAS-auth jar running status 】 =========="
        AUTH_pid=`ps -ef | grep -w $AUTH | grep -v "grep" | awk '{print $2}'`
        if \[ -n "$AUTH_pid" \]; then
            echo -e "【 IDAS-auth jar Normal operation 】\\n"
        else
            echo -e "【 IDAS-auth jar Abnormal operation 】\\n"
        fi

        ## GATEWAY
        echo "========== 【 Checking IDAS-gateway jar running status 】 =========="
        GATEWAY_pid=`ps -ef | grep -w $GATEWAY | grep -v "grep" | awk '{print $2}'`
        if \[ -n "$GATEWAY_pid" \]; then
            echo -e "【 IDAS-gateway jar Normal operation 】\\n"
        else
            echo -e "【 IDAS-gateway jar Abnormal operation 】\\n"
        fi

        ## EXPERIMENTINFO
        echo "========== 【 Checking EXPERIMENTINFO-boot jar running status 】 =========="
        EXPERIMENTINFO_pid=`ps -ef | grep -w $EXPERIMENTINFO | grep -v "grep" | awk '{print $2}'`
        if \[ -n "$EXPERIMENTINFO_pid" \]; then
            echo -e "【 EXPERIMENTINFO-boot jar Normal operation 】\\n"
        else
            echo -e "【 EXPERIMENTINFO-boot jar Abnormal operation 】\\n"
        fi

        echo "========== The status function is completed this time. =========="
        ;;
esac
exit 0

