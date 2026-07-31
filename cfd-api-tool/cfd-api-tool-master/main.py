# -*- coding: utf-8 -*-
from threading import Thread

import numpy as np
from flask import Flask, request
from flask_cors import CORS
import json
from cfdtool import startTask, stopTask, endTask, goonTask
from photo2point.utils import generateDat

app = Flask(__name__)


'''
??????????
'''
@app.route("/start", methods=['POST'])
def start():
    return_dict = {'return_code': '200', 'return_info': '??????', 'result': False}
    if not request.data:
        return ('fail')

    get_data = json.loads(request.data)


    # ???????
    cfl = get_data['cfl']
    maxx = get_data['maxx']
    maxy = get_data['maxy']
    minx = get_data['minx']
    miny = get_data['miny']
    xnum = get_data['xnum']
    ynum = get_data['ynum']
    startTime = get_data['startTime']
    endTime = get_data['endTime']
    initField = get_data['initField']
    solver = get_data['solver']
    stepEcho = get_data['stepEcho']
    inflowMa = get_data['inflowMa']
    coordinatesArr = json.loads(get_data['coordinatesArr'])
    arrLength = get_data['coordinatesLen']
    picture = get_data['picture']

    arr = np.array(list(coordinatesArr))
    arr1 = []
    for i in arr:
        arr1.append(i["x"])
        arr1.append(i["y"])
    t = Thread(target=startTask, args=(cfl, maxx, maxy, minx, miny, xnum, ynum, startTime, endTime, initField, solver, stepEcho, inflowMa, arr1,
        arrLength,picture))
    t.start()


    return_dict['result'] = "?????????"
    return json.dumps(return_dict, ensure_ascii=False)


'''
???????
'''
@app.route("/end", methods=["POST"])
def end():
    get_data = json.loads(request.data)
    path = get_data['cfdResourcePath']
    endTask(path)
    return_dict = {'return_code': '200', 'return_info': '?????', 'result': False}
    return return_dict

'''
???????
'''
@app.route("/stop", methods=["GET"])
def stop():
    stopTask()
    return_dict = {'return_code': '200', 'return_info': '??????', 'result': False}
    return return_dict

'''
???????
'''
@app.route("/goon", methods=["GET"])
def goon():
    goonTask()
    return_dict = {'return_code': '200', 'return_info': '???????', 'result': False}
    return return_dict

'''
????
'''
@app.route("/refresh", methods=["POST"])
def refresh():

    return_dict = {'return_code': '200', 'return_info': '??????', 'result': False}
    if not request.data:
        return ('fail')

    get_data = json.loads(request.data)
    picture = get_data['picture']
    coordinatesArr = json.loads(get_data['coordinatesArr'])
    arr = np.array(list(coordinatesArr))
    arr1 = []
    for i in arr:
        arr1.append(i["x"])
        arr1.append(i["y"])
    # ??????
    with open("status.txt", "w") as file:
        file.write("Status = stop")
    print("状态修改为stop")

    generateDat(picture, "pointcloud.dat")

    # ???????
    with open("status.txt", "w") as file2:
        file2.write("Status = run")
    print("状态修改为run")

    return json.dumps(return_dict, ensure_ascii=False)


if __name__ == "__main__":
    CORS(app, supports_credentials=True)
    app.run(host="0.0.0.0", port=8081, debug=True)
