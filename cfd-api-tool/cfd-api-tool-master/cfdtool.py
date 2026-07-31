import os.path
import shutil
import subprocess
from concurrent.futures import ThreadPoolExecutor

import psutil

from photo2point.utils import generateDat

'''
开始一个新的cfd任务
with open打开文件会自动关闭
'''
import os


def kill_cfd_process(path):
    path_to_program = path + 'cfd'
    for proc in psutil.process_iter(['pid', 'name', 'exe']):
        # 检查进程路径是否和你要找的路径匹配
        if proc.info['exe'] == path_to_program:
            print(f'Killing process {proc.info["pid"]}...')
            # 杀死进程
            try:
                proc.kill()
                print(f'Process {proc.info["pid"]} killed.')
            except (PermissionError, ProcessLookupError):
                print(f'Failed to kill process {proc.info["pid"]}.')
def kill_exe(path):
    """
    杀死exe进程
    :param exe_name:进程名字
    :return:无
    """
    # os.system('taskkill /f /t /im '+exe_name)#MESMTPC.exe程序名字
    # os.system('kill -9 `pgrep '+exe_name+'`')
    path_to_program = path+'zaran'
    for proc in psutil.process_iter(['pid', 'name', 'exe']):
        # 检查进程路径是否和你要找的路径匹配
        if proc.info['exe'] == path_to_program:
            print(f'Killing process {proc.info["pid"]}...')
            # 杀死进程
            try:
                proc.kill()
                print(f'Process {proc.info["pid"]} killed.')
            except (PermissionError, ProcessLookupError):
                print(f'Failed to kill process {proc.info["pid"]}.')

def kill_tec2img(path):
    """
    杀死exe进程
    :param exe_name:进程名字
    :return:无
    """
    path_to_program = '/root/yyh/tecplot2image/build/tecplot2image'
    for proc in psutil.process_iter(['pid', 'name', 'exe']):
        # 检查进程路径是否和你要找的路径匹配
        if proc.info['exe'] == path_to_program:
            print(f'Killing process {proc.info["pid"]}...')
            # 杀死进程
            try:
                proc.kill()
                print(f'Process {proc.info["pid"]} killed.')
            except (PermissionError, ProcessLookupError):
                print(f'Failed to kill process {proc.info["pid"]}.')
import signal
def kill_process_by_name(filename):
    # 遍历所有正在运行的进程
    for proc in psutil.process_iter():
        try:
            # 获取进程的命令行参数
            cmdline = proc.cmdline()
            # 判断命令行参数中是否包含要关闭的文件名
            if filename in " ".join(cmdline):
                # 发送终止信号以关闭进程
                proc.send_signal(signal.SIGTERM)
                print(f'Process {proc.info["pid"]} {filename} killed.')
        except (psutil.NoSuchProcess, psutil.AccessDenied, psutil.ZombieProcess):
            pass

def start_exe():
    # os.chdir("/root/cfdresource/resource1")
    subprocess.run(['./zaran'])

#删除一个文件夹下的所有所有文件
def del_file(path):
    ls = os.listdir(path)
    for i in ls:
        c_path = os.path.join(path, i)
        if os.path.isdir(c_path):#如果是文件夹那么递归调用一下
            del_file(c_path)
        else:                    #如果是一个文件那么直接删除
            os.remove(c_path)
    print ('文件已经清空完成')

def startTask(cfl, maxx, maxy, minx, miny, xnum, ynum, startTime, endTime, initField, solver, stepEcho, inflowMa,
       coordinatesArr, arrLength,picture):

    # 关闭程序
    # kill_exe("zaran.exe")
    kill_exe("zaran")
    print("关闭exe")

    # 停止计算
    with open('status.txt', 'w') as f:
        f.write('Status = stop')
    print("停止计算")

    # 删除data文件
    if os.path.exists("data"):
        del_file("data")
        print("删除data文件")


    # 清空并写入ctrl.dat文件
    with open("ctrl.dat", "w") as file:
        file.write("Xmin=" + str(minx) + "\n")
        file.write("Ymin=" + str(miny) + "\n")
        file.write("Xmax=" + str(maxx) + "\n")
        file.write("Ymax=" + str(maxy) + "\n")
        file.write("!x方向节点数目\n")
        file.write("Xnum=" + str(xnum) + "\n")
        file.write("!y方向节点数目\n")
        file.write("Ynum=" + str(ynum) + "\n")
        file.write("!流场初始化方式，=1静止流场, =0来流\n")
        file.write("initField = " + "1" + "\n")
        # file.write("initField = " + "0" + "\n")
        # file.write("inflowMa = " + inflowMa + "\n")
        file.write("!CFL数?\n")
        file.write("CFL=" + str(cfl) + "\n")
        file.write("!流场输出间隔步数\n")
        # file.write("start_time = " + "0" + "\n")
        # file.write("end_time = " + "100" + "\n")
        file.write("step_echo=" + str(stepEcho) + "\n")
        file.write("!点云文件名\n")
        file.write("geometryFileName=pointcloud.dat")

    # 清空并写入pointcloud.dat文件
    generateDat(picture,"pointcloud.dat")
    # with open("pointcloud.dat", "w") as file1:
    #     for i in range(0, len(coordinatesArr)):
    #         if i % 2 == 0 and i != 0:
    #             file1.write("\n")
    #         file1.write(str(coordinatesArr[i]) + " ")


    # 修改状态为运行
    with open("status.txt", "w") as file2:
        file2.write("Status = run")
    print("修改状态")

     # 启动exe
    start_exe()

def endTask(path):
    # kill_exe("zaran.exe")
    # kill_exe(path)
    # kill_tec2img(path)
    kill_cfd_process(path+'zaran')
    kill_cfd_process('/root/yyh/tecplot2image/build/tecplot2image')
    kill_process_by_name('watchdat.py')
    # 进入目录
    os.chdir("/root/dingyj/cfdApi/monitor")
    # 执行watchimg.py脚本
    subprocess.Popen(["nohup", "python3", "watchdat.py"], stdout=open("watchdat.log", "a"), stderr=subprocess.STDOUT)
    os.chdir("/root/dingyj/cfdApi/")
    # 停止计算
    with open('status.txt', 'w') as f:
        f.write('Status = stop')
    print("停止计算")

    # 删除data文件
    if os.path.exists("data"):
        del_file("data")
        print("删除data文件")


def stopTask():

    # 停止计算
    with open('status.txt', 'w') as f:
        f.write('Status = stop')
    print("停止计算")

def goonTask():

    # 继续计算
    with open('status.txt', 'w') as f:
        f.write('Status = run')
    print("继续计算")
