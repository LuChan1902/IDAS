DATASTREAMDIR=/home/IDAS/datamonitor/mdsdatainfo/datastream

cd $DATASTREAMDIR
echo "========== 【 Real time processing start ... 】 =========="
for file in *.py
do
  if [[ $file != "dataconfig.py" ]]; then
        # 执行 Python 文件
    nohup python3 -u $file >/dev/null 2>&1 &
  fi
done