# 自采系统脚本部署说明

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

## 2. cam1datainfo.py

获取相机系统1中各目录存储容量情况，更新storage_camera1_sizeinfo数据表。各目录对应单独camera1_id【1~10】。

脚本运行流程如下：

```shell
# 1. 访问对应目录
cd /selfdaqdatainfo
# 2. 上传脚本
rz
# 3. 测试运行:运行时间较长，20min左右；需要启动conda环境【可以去掉&&分布执行】
source activate py3.6 && python3 /selfdaqdatainfo/cam1datainfo.py && source deactivate
```

1. 修改camera1_id位置：

![image-20231206215528773](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231206215528773.png)

2. 修改系统路径位置

由于需要执行   `du 【路径】--max-depth=1 -ah`  指令，因此路径需要根据服务器目录路径进行修改。

![image-20231206220051867](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231206220051867.png)

3. 修改指令位置

   使用指令为`du 【路径】--max-depth=1 -ah` ，如果不再采用挂载方式并具有更换指令的需求，可以对指令进行修改。

   ![image-20231206220216062](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231206220216062.png)

   

## 3. cam2datainfo.py

获取相机系统2中各目录存储容量情况，更新storage_camera2_sizeinfo数据表。各目录对应单独camera2_id【1~3】。

脚本运行流程如下：

```shell
# 1. 访问对应目录
cd /selfdaqdatainfo
# 2. 上传脚本
rz
# 3. 测试运行:运行时间中等，5min左右;需要启动conda环境
source activate py3.6 && python3 /selfdaqdatainfo/cam2datainfo.py &&source deactivate
```

1. 修改camera2_id位置：

   ![image-20231206220512515](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231206220512515.png)

2. 修改系统路径位置

由于需要执行   `du 【路径】--max-depth=1 -ah`  指令，因此路径需要根据服务器目录路径进行修改。

![image-20231206220648071](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231206220648071.png)

3. 修改指令位置

使用指令为`du 【路径】--max-depth=1 -ah` ，如果不再采用挂载方式并具有更换指令的需求，可以对指令进行修改。

![image-20231206220710956](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231206220710956.png)

## 4. selfdaqdatainfo.py

获取自采系统各目录存储情况，更新storage_selfdaq_sizeinfo数据表。各目录对应单独selfdaq_id【1~26】。

脚本运行流程如下：

```shell
# 1. 访问对应目录
cd /selfdaqdatainfo
# 2. 上传脚本
rz
# 3. 测试运行:运行时间较长，40min左右；需要启动conda环境
source activate py3.6 && python3 /selfdaqdatainfo/selfdaqdatainfo.py && source deactivate
```

1. 修改selfdaq_id位置：

   ![image-20231206221336786](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231206221336786.png)

2. 修改系统路径位置

由于需要执行   `du 【路径】--max-depth=1 -ah`  指令，因此路径需要根据服务器目录路径进行修改。

![image-20231206221409355](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231206221409355.png)

3. 修改指令位置

使用指令为`du 【路径】--max-depth=1 -ah` ，如果不再采用挂载方式并具有更换指令的需求，可以对指令进行修改。

![image-20231206221432044](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20231206221432044.png)

# 定时设定

该模块脚本设定为实验期间凌晨两点更新一次。使用crontab工具

参考网址：https://c.biancheng.net/view/1092.html

```shell
#1. 进入crontab工具
crontab -e
#2. 设定定时任务
00 02 * * * source activate py3.6 && python3 /selfdaqdatainfo/cam1datainfo.py && python3 /selfdaqdatainfo/cam2datainfo.py && python3 /selfdaqdatainfo/selfdaqdatainfo.py && source deactivate
```

