#!/bin/sh
ROOTDIR=/home/IDAS/datamonitor
JTDIR=$ROOTDIR/mdsdatainfo/jt
DATASTREAMDIR=$ROOTDIR/mdsdatainfo/datastream
MAINDIR=$ROOTDIR/mdsdatainfo
UPDATEDIR=$ROOTDIR/mdsdatainfo/update
MD5DIR=$ROOTDIR/mdsdatainfo/calcmd5
# Traverse all Python files in the specified folder
cd $JTDIR
echo "========== 【 Discharge monitoring start ... 】 =========="
for file in *.py
do
  if [[ $file != "jtconfig.py" ]]; then
        # Run Python File
    nohup python3 -u $file >/dev/null 2>&1 &
  fi
done

cd $MAINDIR
echo "========== 【 Shot interval data processing start ... 】 =========="
for file in *.py
do
  if [[ $file != "readconfig.py" ]]; then
        # Run Python File
    nohup python3 -u $file >/dev/null 2>&1 &
  fi
done


cd $UPDATEDIR
echo "========== 【 MDSPlus multidimensional computing && MD5 calculate processing start ... 】 =========="
for file in *.py
do
      # updateconfig.py dont run
  if [[ $file != "updateconfig.py" && $file != "calcmd5.py"]]; then
    nohup python3 -u $file >/dev/null 2>&1 &
  fi
done

exit 0