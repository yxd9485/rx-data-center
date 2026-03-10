#!/bin/bash
cd `dirname $0`
echo "$(date) enter directory: `pwd`"
source ./env.sh

ALIVE=`echo 0`
function checkPidAlive {
    for i in `ls -t ${SERVICE_NAME}*.pid 2>/dev/null`
    do
        read pid < ${i}

        result=$(ps -p "$pid")
        if [[ "$?" -eq 0 ]]; then
          ALIVE=`echo 0`
          return 0
        else
          ALIVE=`echo 1`
          return 1;
        fi
    done

    ALIVE=`echo 1`
    return 1;
}


SERVER_URL="http://127.0.0.1:"${SERVER_PORT}"/actuator/shutdown"
PID=`cat ${SERVICE_NAME}".pid"`
if [[ "$PID" == "" ]];then
echo "$(date) There has no pid file, Server has been shutdown or failed."
  exit 1;
else
  #kill -9 "$PID"
  if [[ "$(curl -X POST --silent --connect-timeout 1 --max-time 2 ${SERVER_URL} | grep "\"message\":\"Shutting down, bye...\"")" != "" ]]; then
    printf "$(date) Waiting for server shutdown"

    until [[ (( counter -ge max_counter )) || "$ALIVE" == "1" ]];
    do
        printf "."
        counter+=1
        sleep 1

        checkPidAlive
    done
    printf "\n"
    echo "$(date) Server shutdown success!"
  else
    sleep 5
    kill -9 "$PID"
    echo "$(date) Server shutdown forced by kill -9!!!!!!!"
  fi
  rm -f ${SERVICE_NAME}".pid"
  exit 0;
fi
