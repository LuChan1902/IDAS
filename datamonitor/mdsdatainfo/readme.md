mdsdatainfo脚本部署说明

## 0  环境说明

### 0.1 conda环境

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

### 0.2 Kafka环境

使用Docker启动kafka；

采用直接部署的方式启动kafka。

目前，kafka使用docker启动，运行在202.127.205.60服务器。

后续涉及重新部署kafka，会更新流程，并重新构建topic。

**重新构建topic后，需要重新测试各脚本功能。**

## 1  项目说明

### 1.1 项目目录说明

![image-20231212154028108](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231212154028108.png)

### 1.2 项目依赖关系

监听模块【目录2】：控制实时模块【目录3】、炮间元数据模块【目录4.1】

炮间元数据模块【目录4.1】：控制多维计算模块【目录4.2】、md5计算模块【目录4.3】

![image-20231212165328928](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231212165328928.png)

### 1.3 执行脚本说明

由于mds数据信息包含的数据抓取、处理的python程序较多，因此构建sh脚本用于在linux系统中完成脚本的整体启动以及停止。

| 脚本名称           | 脚本功能                         |
| ------------------ | -------------------------------- |
| startAll.sh        | 启动除实时模块外的全部python程序 |
| stopAll.sh         | 中止全部python程序               |
| startDatastream.sh | 启动实时模块python程序脚本       |

#### 1.3.1 startAll.sh

启动脚本：startAll.sh。按模块分别启动系统功能，脚本修改项如下所示。

![image-20231210151829781](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231210151829781.png)

启动流程：

```shell
# 1. 赋予脚本权限
chmod +x startAll.sh
# 2. 启动py3.10环境【必须先启用python3.10环境才能执行脚本，如果本机服务器python>3应该也可以正常使用，但是python2将会启动失败】
source activate py3.10
# 3. 启动startAll.sh
./startAll.sh
# 4. 查看脚本状态
ps -ef | grep python3
# 5. 退出虚拟环境
conda deactivate
```

![image-20231212154051457](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231212154051457.png)

#### 1.3.2 stopAll.sh

终止脚本：stopAll.sh。依次获取系统对应python进程，并kill。

![image-20231212154120546](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231212154120546.png)

```shell
# 1. 赋予脚本权限
chmod +x stopAll.sh
# 2. 启动stopAll.sh
./stopAll.sh
# 3. 查看脚本状态
ps -ef | grep python3
```

![image-20231212154104957](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231212154104957.png)

### 1.4 配置文件说明

mdsdatainfo的相关配置下均在/mdsdatainfo目录下的config.json中。

若添加配置项，按json格式进行添加。并在新建模块目录下构建**config.py文件获取对应配置项。

![image-20231210154154820](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231210154154820.png)

## 2  监听模块

该模块用于监听实验放电开始和放电结束的事件触发点。

python程序列表如下：

| 程序名称      | 程序功能     |
| ------------- | ------------ |
| startEvent.py | 监听放电开始 |
| endEvent.py   | 监听放电结束 |

### 2.1 startEvent.py

获取放电开始触发节点。

通过web_scope中cur_shot和eastdatadb中storage_count_by_shot的max(shot)作为初步比较条件循环获取当前最新炮号值。

单独测试时，启动流程为：

```shell
# 1. 启动py3.10环境
source activate py3.10
# 2. 启动startEvent.py
python3 startEvent.py
# 3. 退出虚拟环境
conda deactivate
```

![image-20231210153951161](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231210153951161.png)

### 2.2 endEvent.py

获取放电结束触发节点。

通过监听mdsplus发送的“WFEVENT SHOT_COMPLETE”信号获取信息。

单独测试时，启动流程为：

```shell
# 1. 启动py3.10环境
source activate py3.10
# 2. 启动startEvent.py
python3 endEvent.py
# 3. 退出虚拟环境
conda deactivate
```

![image-20231210153815431](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231210153815431.png)

## 3  实时模块

### 3.1 路径配置

目前，实时模块仅完成对east树下数据的监控，后续需要补充east_1树下对应的数据抓取python程序。因此首先需要在配置文件中补充east_1不同子树路径。

以同样命名规则添加east_1路径。**禁止修改原有路径。**

![image-20231210160030349](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231210160030349.png)

### 3.2 模块说明

相关程序位于/mdsdatainfo/datastream目录下，dataconfig用于获取配置信息。其他九项对应east子树下的九颗子树。在实验放电期间，分别获取east、t1~t8的存储容量变化，单位：MB。

![image-20231210160145519](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231210160145519.png)

### 3.3 get*.py脚本说明

*： *号对应的值即为该程序获取的子树数据。

| 程序名称   | 程序功能                             |
| ---------- | ------------------------------------ |
| geteast.py | 获取、存储east子树下新炮号文件总容量 |
| getT1.py   | 获取、存储T1子树下新炮号文件总容量   |
| getT2.py   | 获取、存储T2子树下新炮号文件总容量   |
| getT3.py   | 获取、存储T3子树下新炮号文件总容量   |
| getT4.py   | 获取、存储T4子树下新炮号文件总容量   |
| getT5.py   | 获取、存储T5子树下新炮号文件总容量   |
| getT6.py   | 获取、存储T6子树下新炮号文件总容量   |
| getT7.py   | 获取、存储T7子树下新炮号文件总容量   |
| getT8.py   | 获取、存储T8子树下新炮号文件总容量   |

#### 3.3.1 启动流程

各脚本构建流程、方案、编码模式基本相同，以geteast.py为例展示单独脚本启动流程：

```shell
# 1. 启动py3.10环境
source activate py3.10
# 2. 启动startEvent.py
python3 geteast.py
# 3. 退出虚拟环境
conda deactivate
```

#### 3.3.2 修改模块

待修改模块：

1. kafka配置、路径配置：

   ![image-20231210161035471](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231210161035471.png)

2. eastdatadb数据库配置修改位置

   ![image-20231210161141698](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231210161141698.png)

3. 文件相关信息修改位置

   ![image-20231210161331084](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231210161331084.png)

4. 日志修改位置

   ![image-20231210161405474](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231210161405474.png)

## 4 炮间处理模块

在本炮放电结束到下一炮放电开始期间，对最终固定的文件元数据、实验元数据进行抓取和存储操作。

calcmd5.py在抓取结束后更新每一条文件元数据记录对应的md5值。

### 4.1 炮间元数据

#### 4.1.1 文件元数据eaststorageinfo.py

在接收到放电结束消息后，获取刚结束的炮号值，通过炮号值获取炮号前三个数字，并由此构建目录路径，获取文件元数据。

```shell
# 1. 启动py3.10环境
source activate py3.10
# 2. 启动eaststorageinfo.py
python3 eaststorageinfo.py
# 3. 退出虚拟环境
conda deactivate
```

![image-20231210164007014](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231210164007014.png)

#### 4.1.2 信号元数据模块eastexperimentinfo.py

在接收到放电结束消息后，获取刚结束的炮号值，使用python提供的MDSPlus连接库构建mds connection，依次完成打开east树，访问t1~t8子树获取每棵子树包含的信号列表，对每一个信号包含的creattime、daqtime等元数据进行抓取，并构建如下结构，插入mongodb。

```json
{"idx_shot": shotnumber,
 "signal_metadata": [
					{
							"idx_tree":"east",
							"idx_subtree":"t1",
							"idx_signame":"***",
								...
					},
					{
							"idx_tree":"east",
							"idx_subtree":"t1",
							"idx_signame":"***",
								...
					}
		]
}
```

实验元数据存储库名称：**meta_database**，该数据库包含三个collection，分别是元数据信息表【meta_collection】、资源状态表【resource】和哈希表【hash_table】。

在实验元数据抓取存储过程中，每炮实验抓到的实验元数据存储到meta_collection；对应炮号、信号总量和哈希值三项数据存储到hash_table；每一组数据插入完成后，更新resource表中记录，代表当前元数据采集到的炮号、有效记录数、最新抓取日期等内容。

```shell
# 1. 启动py3.10环境
source activate py3.10
# 2. 启动eaststorageinfo.py
python3 eastexperimentinfo.py
# 3. 退出虚拟环境
conda deactivate
```

代码待修改位置：

1. Kafka配置项：作为consumer运行代码，对于kafka的配置，在下图展示函数中进行修改。

   ![image-20231222215024243](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231222215024243.png)

2. resource更新位置。原本在一组数据完成插入后更新，也可以每采集完一个炮号对应数据就更新一次。

   ![image-20231222215335718](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231222215335718.png)

3. 执行tcl指令位置。getMetaInfo用于执行类似  **"\\\ipm:creattime"**  这样的tcl指令，使用时传递key参数，tcl指令格式可改，返回值类型可改。getSizeInfo是执行tcl指令类似 **"SIZE(\\\"ipm")"**  的计算，返回值可以改。

   ![image-20231222215518569](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231222215518569.png)

### 4.2 多维数据计算

多维计算模块的python程序位于/mdsdatainfo/update目录下。

在放电结束、该炮对应的文件元数据抓取完成后，开始按年、月、日、炮号和实验轮次分别对存储总量进行计算和存储的任务。

| 程序名称         | 程序功能              |
| ---------------- | --------------------- |
| updateByCamp.py  | 按轮次更新mds存储信息 |
| updateByDay.py   | 按天更新mds存储信息   |
| updateByMonth.py | 按月更新mds存储信息   |
| updateByYear.py  | 按年更新mds存储信息   |
| updateByShot.py  | 按炮号更新mds存储信息 |

#### 4.2.1 updateBycamp.py

在文件元数据采集完成后，按照实验轮次给定时间更新存储信息。

脚本启动后，在接收到eaststorageinfo.py发来的消息后才会开始执行。

单独脚本启动流程如下：

```shell
# 1. 启动py3.10环境
source activate py3.10
# 2. 启动updateBycamp.py
python3 updateBycamp.py
# 3. 退出虚拟环境
conda deactivate
```

#### 4.2.2 updateByDay.py

在文件元数据采集完成后，按照天数【实验期间，非实验期间不计算】更新存储信息。

脚本启动后，在接收到eaststorageinfo.py发来的消息后才会开始执行。

单独脚本启动流程如下：

```shell
# 1. 启动py3.10环境
source activate py3.10
# 2. 启动updateByDay.py
python3 updateByDay.py
# 3. 退出虚拟环境
conda deactivate
```

#### 4.2.3 updateByMonth.py

在文件元数据采集完成后，按照月份【实验期间，非实验期间不计算】更新存储信息。

脚本启动后，在接收到eaststorageinfo.py发来的消息后才会开始执行。

单独脚本启动流程如下：

```shell
# 1. 启动py3.10环境
source activate py3.10
# 2. 启动updateByMonth.py
python3 updateByMonth.py
# 3. 退出虚拟环境
conda deactivate
```

####  4.2.4 updateByYear.py

在文件元数据采集完成后，按照年份更新存储信息。

脚本启动后，在接收到eaststorageinfo.py发来的消息后才会开始执行。

单独脚本启动流程如下：

```shell
# 1. 启动py3.10环境
source activate py3.10
# 2. 启动updateByYear.py
python3 updateByYear.py
# 3. 退出虚拟环境
conda deactivate
```

#### 4.2.5 updateByShot.py

在文件元数据采集完成后，按照实验炮号更新存储信息。

脚本启动后，在接收到eaststorageinfo.py发来的消息后才会开始执行。

单独脚本启动流程如下：

```shell
# 1. 启动py3.10环境
source activate py3.10
# 2. 启动updateByShot.py
python3 updateByShot.py
# 3. 退出虚拟环境
conda deactivate
```

### 4.3 calcmd5.py

更新文件的md5值，使用redis存储程序更新到的炮号值，重新划定md5更新范围。

脚本单独启动流程如下：

```shell
# 1. 启动py3.10环境
source activate py3.10
# 2. 启动eaststorageinfo.py
python3 /mdsdatainfo/update/calcmd5.py
# 3. 退出虚拟环境
conda deactivate
```

