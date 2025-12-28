# 存储数据脚本部署说明

## 1. 环境说明

实验数据管理监测模块涉及的py脚本运行环境统一，使用anaconda单独构建python3.6环境【或者直接将系统中python环境修改为3.6】

| Python版本 | 3.6                                                          |
| ---------- | ------------------------------------------------------------ |
| Anaconda   | 任意可用版本【2021.11：centos7；2021.05：centos6；conda4.4：python3.6】 |

```shell
# 1.获取anaconda安装脚本
wget https://repo.anaconda.com/archive/Anaconda3-4.4.0-Linux-x86_64.sh
# 2. 安装
bash Anaconda3-2021.11-Linux-x86_64.sh
# 3.输入yes确认许可
# 4. 在下面内容中可以修改安装位置，可以不配置默认环境（输入NO）
# 5. 使用conda --version判断安装是否成功
```

![image-20231207124546408](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231207124546408.png)

创建python3.6环境，环境命名py3.6。配置系统路径。

```shell
conda create -n py3.6 python=3.6
# 1.启用
source activate py3.6 
# 2. 导包
conda install pymysql
conda install --channel https://conda.anaconda.org/conda-forge kafka-python
conda install -c conda-forge mdsplus
# 3.退出
source deactivate
```

## 2. storageeast.py

存储主要包含四部分，分别是mdsnew、mdsarch、selfdaq、analysis。

storageeast.py完成mdsnew和mdsarch两部分的存储数据抓取。

脚本同时更新storage_info、storage_type_info，优先通过df -h获取挂载存储情况，数据处理为列表后，根据挂载ip对storage_info中存储的详细列表数据进行更新（总存储、已用、可用、已用率、更新时间）。列表更新完成后，按存储类型计算存储和并更新storage_type_info。

脚本运行流程如下：

```shell
# 1. 访问对应目录
cd /storageinfo
# 2. 测试运行
source activate py3.6 && python3 /storageinfo/storageeast.py && source deactivate
```

![image-20240103113202555](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20240103113202555.png)

代码修改位置：

1. 数据库配置、更新语句部分

   ![image-20240103113552340](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20240103113552340.png)

2. 数据处理部分，以TB为统一单位。![image-20240103113606230](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20240103113606230.png)

3. 更新storage_type_info部分

   ![image-20240103113709234](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20240103113709234.png)

## 3. storagedaq1/cam1/cam2.py

| 脚本名称       | 服务器IP       | 脚本功能                 |
| -------------- | -------------- | ------------------------ |
| storagedaq1.py | 202.127.205.40 | 获取自采系统daq1存储情况 |
| storagecam1.py | 202.127.205.39 | 获取自采系统cam1存储情况 |
| storagecam2.py | 202.127.205.37 | 获取自采系统cam2存储情况 |

三个脚本通过执行df -h获取当前服务器存储使用情况，由于根路径均为“/data1”，无法在数据库中完成单条记录查询，因此重新构建为三个脚本，以storage_name为更新sql的过滤条件。三个服务器的storage_name分别为：**daqsr1、camsr1、camsr2**

脚本运行流程如下：

```shell
# 1. 访问对应目录
cd /storageinfo
# 2. 启动py3.6
source activate py3.6
# 3. 测试运行
# 3.1 storagedaq1.py
python3 /storageinfo/storagedaq1.py
# 3.2 storagecam1.py
python3 /storageinfo/storagecam1.py
# 3.3 storagecam2.py
python3 /storageinfo/storagecam2.py
# 4. 退出环境
source deactivate
```

