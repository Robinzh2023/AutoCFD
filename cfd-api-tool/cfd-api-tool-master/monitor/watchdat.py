import logging
import time

import redis
from watchdog.events import *
from watchdog.observers import Observer
import requests
import subprocess


def genarate_image(datfile):
    logging.info("生成图片")
    for i in range(4):
        os.system('/root/yyh/tecplot2image/build/tecplot2image ' + str(datfile) + ' ' + str(i))
        os.system('pkill -f tecplot2image')
    logging.info("生成图片完成")

def wait_for_file(filename, max_wait=10, stable_secs=1):
    """Wait for a file to be stable (not change within stable_secs), up to a maximum number of seconds."""
    start_time = time.time()
    last_modification_time = None
    while time.time() - start_time < max_wait:
        if os.path.exists(filename):
            try:
                with open(filename, 'r'):
                    current_modification_time = os.path.getmtime(filename)
                    if last_modification_time is None or current_modification_time != last_modification_time:
                        time.sleep(stable_secs)  # 如果文件最后修改时间发生了变化，sleep 一段时间
                    else:
                        return True  # 如果文件在过去的 stable_secs 秒内没有更改，返回 True
                    last_modification_time = current_modification_time
            except IOError:
                pass
        time.sleep(0.1)
    return False


class FileEventHandler(FileSystemEventHandler):
    def __init__(self):
        FileSystemEventHandler.__init__(self)

    # def on_moved(self, event):
    #     if event.is_directory:
    #         print("directory moved from {0} to {1}".format(event.src_path, event.dest_path))
    #     else:
    #         print("file moved from {0} to {1}".format(event.src_path, event.dest_path))

    def on_created(self, event):
        if event.is_directory:
            print("directory created:{0}".format(event.src_path))
        elif event.src_path.endswith(".dat"):
            if wait_for_file(event.src_path):  # 等待文件准备好
                print("Starting to generate image...")
                genarate_image(event.src_path)
                print("file created:{0}".format(event.src_path))
            else:
                print(f"Warning: File {event.src_path} wasn't accessible within the timeout")
    # def on_created(self, event):
    #     if event.is_directory:
    #         print("directory created:{0}".format(event.src_path))
    #     elif event.src_path.endswith(".dat"):
    #         time.sleep(2)
    #         genarate_image(event.src_path)
    #         print("file created:{0}".format(event.src_path))

    # def on_deleted(self, event):
    #     if event.is_directory:
    #         print("directory deleted:{0}".format(event.src_path))
    #     else:
    #         print("file deleted:{0}".format(event.src_path))
    #
    # def on_modified(self, event):
    #     if event.is_directory:
    #         print("directory modified:{0}".format(event.src_path))
    #     else:
    #         print("file modified:{0}".format(event.src_path))


if __name__ == "__main__":
    observer = Observer()
    event_handler = FileEventHandler()
    observer.schedule(event_handler, "../data", True)
    observer.start()
    try:
        while True:
            time.sleep(1)
    except KeyboardInterrupt:
        observer.stop()
    observer.join()
