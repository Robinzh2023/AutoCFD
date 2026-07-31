import logging
import os

import requests
url = 'http://127.0.0.1:8080/image/upload'  # 替换链接
# 上传图片至文件系统
def uploadImg(taskId,imgPath):
    print("上传图片")
    files = {'file': open(imgPath, 'rb')} # 图片文件foo.png需和脚本在同一个目录
    payload = {
        'taskId': taskId,
        'cfdName': 'http://10.106.0.145:8081',
        'imageName': imgPath,
    }
    try:
        r = requests.post(url,  data=payload, files=files)
    except:
        logging.error("调用接口异常")
        return "调用接口异常"
    else:
        logging.info("上传图片返回结果："+str(r.status_code))
        os.remove(imgPath)
        if r.status_code==400:
            return "上传失败"
        else:
            # 删除图片
            return "上传成功"



