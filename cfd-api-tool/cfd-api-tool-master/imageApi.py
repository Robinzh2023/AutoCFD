import os
import time

from flask import request, Flask
from flask_cors import CORS

app = Flask(__name__)
@app.route("/generateImage", methods=['GET'])
def generate_image():
    # 获取get请求参数
    datfile = request.args.get('datfile')
    time.sleep(2)
    print("生成图片")
    os.system('/root/yyh/tecplot2image/build/tecplot2image '+str(datfile)+' 1')

    # subprocess.call(["/root/yyh/tecplot2image/build/tecplot2image "+str(datfile)+" 1"], shell=True)
    print("生成图片完成")
    return "success"
if __name__ == "__main__":
    CORS(app, supports_credentials=True)
    app.run(host="0.0.0.0", port=8081, debug=True)
