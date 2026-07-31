import subprocess
# subprocess.call(["/root/dingyj/cfdApi/tecplot2image", "/root/wanglj/step=1440.dat","1"], shell=False)
import os
import psutil

# 使用你的进程完整路径
path_to_program = '/root/cfdresource/resource1/zaran'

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