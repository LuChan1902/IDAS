# Access脚本部署说明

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

## 1. udaonline.py

获取udaclient所在服务器当前访问负载数，服务器地址：202.127.204.41。脚本位于/accessinfo目录下

```shell
# 1. 访问对应目录
cd /accessinfo
# 2. 上传脚本
rz
# 3. 测试运行
source activate py3.6 && python /accessinfo/udaonline.py && source deactivate
```

![image-20231206152936298](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231206152936298.png)

使用 `crontab -e` 设定一分钟更新一次

```shell
# 1. 编辑定时任务
crontab -e
# 2. 添加定时任务
*/5 * * * * source activate py3.6 && python /accessinfo/udaonline.py && source deactivate
# 3. 重启crontab服务
service crond restart
```

以udaweb为例，每分钟更新一次数据。

定时任务需要设置为**脚本所在的完整路径**。

## 2. gateonline.py

获取gate服务器各节点负载情况，需要root用户上传并启动脚本。

```shell
# 1. 测试运行
source activate py3.6 && python /accessinfo/gateonline.py && source deactivate
```

如需修改gate服务器参数，需修改下面字段。

【***nxserver指令必须写入完整路径，否则会出现统计结果为0的情况***】

![image-20231206151939944](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231206151939944.png)

gate服务器id：18003【总量，随机值】；18061；18062；18063；18064

## 3. mdsonline.py

获取mds服务器的当前负载，mds多个服务器节点，**代码中参数需要修改**。

![image-20231206103712835](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231206103712835.png)

- 204.12服务器：20412
- as01~as08的id：101011；101012；101013；101014；101015；101016；101017；101018；
- 10.97服务器：1097
- 204.42服务器：20442

```shell
# 1. 测试运行
source activate py3.6 && python /accessinfo/mdsonline.py && source deactivate
```

## 4. csonline.py

获取cs服务器各节点访问负载，**代码参数需要修改**。

![image-20231206104141043](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231206104141043.png)

cs各服务器结点id：20540；20541；20542；20543；20544；20545；20546；20547；20548

```shell
# 1. 测试运行
source activate py3.6 && python /accessinfo/csonline.py && source deactivate
```

# 定时设定

使用 `crontab` 工具

```shell
# 1. 编辑定时任务
crontab -e
# 2. 添加定时任务
* * * * * python /accessinfo/udaonline.py
# 3. 重启crontab服务
service crond restart
```

以udaweb为例，每分钟更新一次数据。

定时任务需要设置为**脚本所在的完整路径**。