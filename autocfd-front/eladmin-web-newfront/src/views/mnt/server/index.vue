<template>
  <div class="app-container">
    <!--工具栏-->
    <div class="head-container">
      <!--表单组件-->
      <el-row>
        <!--角色管理-->
        <el-col
          :xs="24"
          :sm="24"
          :md="24"
          :lg="24"
          :xl="24"
          style="margin-bottom: 10px"
        >
          <el-card class="box-card" shadow="never">
            <div slot="header" class="clearfix">
              <span class="role-span">参数配置</span>
            </div>
            <el-form
              ref="form"
              :disabled="disabled"
              :inline="true"
              :model="form"
              :rules="rules"
              size="small"
              label-width="100px"
            >
              <el-form-item label="任务名称" prop="jobName" required>
                <el-input v-model="form.jobName" style="width: 200px" />
              </el-form-item>
              <el-form-item label="CFL" prop="cfl" required>
                <el-input v-model="form.cfl" style="width: 200px" />
              </el-form-item>
              <el-form-item label="inflowMa" prop="inflowMa" required>
                <el-input v-model="form.inflowMa" style="width: 200px" />
              </el-form-item>
              <el-form-item label="startTime" prop="startTime" required>
                <el-input v-model="form.startTime" style="width: 200px" />
              </el-form-item>
              <el-form-item label="endTime" prop="endTime" required>
                <el-input v-model="form.endTime" style="width: 200px" />
              </el-form-item>
              <el-form-item label="initField" prop="initField" required>
                <el-input v-model="form.initField" style="width: 200px" />
              </el-form-item>
              <el-form-item label="MinX" prop="minx" required>
                <el-input v-model="form.minx" style="width: 200px" />
              </el-form-item>
              <el-form-item label="MaxX" prop="maxx" required>
                <el-input v-model="form.maxx" style="width: 200px" />
              </el-form-item>
              <el-form-item label="MinY" prop="miny" required>
                <el-input v-model="form.miny" style="width: 200px" />
              </el-form-item>
              <el-form-item label="MaxY" prop="maxy" required>
                <el-input v-model="form.maxy" style="width: 200px" />
              </el-form-item>
              <el-form-item label="XNum" prop="xnum" required>
                <el-input v-model="form.xnum" style="width: 200px" />
              </el-form-item>
              <el-form-item label="YNum" prop="ynum" required>
                <el-input v-model="form.ynum" style="width: 200px" />
              </el-form-item>
              <el-form-item label="Solver" prop="solver" required>
                <el-input
                  v-model="form.solver"
                  :disabled="true"
                  style="width: 200px"
                />
              </el-form-item>

              <el-form-item label="StepEcho" prop="stepEcho" required>
                <el-input v-model="form.stepEcho" style="width: 200px" />
              </el-form-item>

              <el-form-item label="选择服务器" prop="ip" required>
                <el-select
                  v-model="value"
                  placeholder="请选择"
                  style="width: 200px"
                >
                  <el-option
                    v-for="item in options"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
                  />
                </el-select>
              </el-form-item>
            </el-form>

            <el-button
              type="primary"
              :loading="crud.status.cu === 2"
              :disabled="disabled ? true : false"
              @click="submit()"
              >确认</el-button
            >
          </el-card>
        </el-col>
        <!-- 菜单授权 -->
      </el-row>
      <el-row :gutter="20">
        <el-col :xs="24" :sm="24" :md="12" :lg="12" :xl="12">
          <el-card class="box-card" shadow="never">
            <div
              slot="header"
              class="clearfix"
              v-if="
                this.$route.query.status === undefined ||
                  this.$route.query.status == null ||
                  this.$route.query.status === 1
              "
            >
              <el-tooltip
                class="item"
                effect="dark"
                content="选择指定角色分配菜单"
                placement="top"
              >
                <span class="role-span">画板</span>
              </el-tooltip>
              <el-button
                icon="el-icon-edit"
                size="mini"
                style="
                  display: inline-block;
                  margin-right: 2px;
                  margin-left: 6px;
                "
                type="success"
                round
                @click="
                  //
                  changeErase('paint')
                "
                >画笔</el-button
              >

              <el-button
                icon="el-icon-delete"
                size="mini"
                style="
                  display: inline-block;
                  margin-right: 2px;
                  margin-left: auto;
                "
                type="danger"
                round
                @click="changeErase('reset')"
                >清空</el-button
              >
              <el-button
                v-show="!disabled"
                size="mini"
                style="
                  display: inline-block;
                  margin-right: 2px;
                  margin-left: auto;
                "
                type="warning"
                icon="el-icon-star-off"
                round
                @click="getPicture"
                >读取历史图片</el-button
              >

              <el-button
                v-show="!disabledrefresh"
                icon="el-icon-check"
                size="mini"
                type="primary"
                :loading="crud.status.cu === 2"
                round
                style="display:inline-block ;"
                @click="
                  //
                  changeErase('done')
                "
                >更新</el-button
              >

              <el-button
                v-show="!disabledrefresh"
                size="mini"
                type="danger"
                :loading="crud.status.cu === 2"
                v-if="this.$route.query.status === 1"
                round
                style="display:inline-block ;"
                @click="
                  //
                  stopTask()
                "
                >停止</el-button
              >
            </div>

            <div style="border:dashed 0.5px #e6ebf5;width: 502px;height:502px">
              <vue-drawing-canvas
                ref="VueCanvasDrawing"
                canvas-id="canvas"
                :lock="
                  this.$route.query.status === 2 ||
                  this.$route.query.status === 3
                    ? true
                    : false
                "
                :line-width="3"
                width="500"
                height="500"
                :stroke-type="strokeType"
                :line-cap="lineCap"
                :line-join="lineJoin"
                :fill-shape="fillShape"
                :background-image="background"
                :eraser="erase"
                :initial-image="initialImage"
                save-as="png"
              />
            </div>
          </el-card>
        </el-col>
        <el-col :xs="24" :sm="24" :md="11" :lg="11" :xl="11">
          <el-card class="box-card" shadow="never" style="width:100%;">
            <div slot="header" class="clearfix" style="display: block;">
              物理量：
              <el-select
                v-model="imageType"
                placeholder="请选择要展示的物理量"
                style="width: 200px; justify-self: flex-start; "
              >
                <el-option
                  v-for="item in options1"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
                  :disabled="hasResult"
                >
                </el-option>
              </el-select>
            </div>

            <div
              v-loading="
                loading && (this.taskstatus === 0 || this.taskstatus === 1)
              "
              element-loading-text="正在生成中"
            >
              <img
                id="img"
                style="width: 300px;align-self: center;justify-self: center;"
              />
            </div>
            <div>
              <el-slider
                :max="allimgs.length"
                :min="1"
                v-model="animationIndex"
                @change="updateStart"
                v-if="this.taskstatus === 2"
              ></el-slider>
              <el-alert
                v-if="this.taskstatus === 2"
                title="拖动进度条播放"
                type="info"
                show-icon
                :closable="false"
              >
              </el-alert>
              <el-empty
                v-if="this.taskstatus === 0 || this.taskstatus === 3"
                description="当前尚未生成数据"
              ></el-empty>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <el-dialog
      title="选择图片进行导入"
      :visible.sync="picturedialog"
      width="30%"
      :before-close="handleClose"
    >
      <el-row
        type="flex"
        justify="space-around"
        style="flex-wrap: wrap; flex-direction: row"
      >
        <el-col
          v-for="(o, index) in historyPicture"
          :key="index"
          :span="7"
          :offset="1"
          style="margin-bottom: 10px"
        >
          <el-card :body-style="{ padding: '0px' }" shadow="hover">
            <img :src="o.picture" class="image" />
            <el-button
              style="display: block;margin: 0 auto;"
              type="text"
              @click="
                //
                refreshDrawBoard(o)
              "
              >{{ o.jobName }}</el-button
            >
          </el-card>
        </el-col>
      </el-row>
      <span slot="footer" class="dialog-footer">
        <el-button @click="picturedialog = false">取 消</el-button>
        <el-button type="primary" @click="picturedialog = false"
          >确 定</el-button
        >
      </span>
    </el-dialog>
  </div>
</template>

<script>
//
import crudServer from '@/api/cfd/cfd'
// import { get, edit, add, getAll } from '@/api/mnt/serverDeploy';
//
import { addCFDTask, get, edit, getImgs } from '@/api/cfd/cfd'
//
import CRUD, { presenter, header, form, crud } from '@crud/crud'

import VueDrawingCanvas from 'vue-drawing-canvas'
//
import { nextTick } from 'vue'
import { stopTask } from '@/api/cfd/cfd'
const defaultForm = {
  // serverId: null,
  // taskId: null,

  jobName: null,
  minx: 0.0,
  maxx: 1.5,
  miny: 0.0,
  maxy: 1.2,
  xnum: 150,
  ynum: 120,
  solver: 'VanLeer',
  initField: 1,
  inflowMa: 3.5,
  cfl: 0.8,
  startTime: 0,
  endTime: 100,
  stepEcho: 50,
  coordinatesLen: 0,
  coordinatesArr: [],
  // taskstatus: 0,
  picture: '',
  pictureDone: '',
  currenttaskId: null,
  currentjobName: null
}
export default {
  name: 'Server',
  components: {
    VueDrawingCanvas
  },
  mixins: [presenter(), header(), form(defaultForm), crud()],
  cruds() {
    return CRUD({
      title: '任务参数',
      url: '/api/cfdTask',
      idField: 'taskId',
      sort: 'taskId,asc',
      crudMethod: { ...crudServer },
      optShow: {
        add: true,
        edit: false,
        del: false,
        reset: false
      }
    })
  },
  data() {
    return {
      maxIdx: 1,
      startIdx: 1,
      animationIndex: 1,
      hasResult: true,
      imageType: 'U',
      allimgs: [],
      disabled: false,
      disabledrefresh: false,
      value: '',
      options1: [
        {
          value: 'U',
          label: 'U'
        },
        {
          value: 'V',
          label: 'V'
        },
        {
          value: 'RHO',
          label: 'RHO'
        },
        {
          value: 'P',
          label: 'P'
        }
      ],
      options: [
        {
          value: '10.106.0.205',
          label: '10.106.0.205'
        },
        {
          value: '10.10.8.8',
          label: '10.10.8.8'
        }
      ],
      strokeType: 'dash',
      lineCap: 'round',
      lineJoin: 'round',
      fillShape: true,
      coordinatesArr: [],
      // 存变化后的数组
      _coordinatesArr: [],
      coordinatesLen: 0,
      erase: false,
      background: '',
      initialImage: [],
      // image: [],
      permission: {
        add: ['admin', 'cfdTask:add'],
        edit: ['admin', 'cfdTask:edit'],
        del: ['admin', 'cfdTask:del']
      },
      yAxis: 1,
      xAxis: 1,
      historyPicture: [],
      picturedialog: false,
      formtemp: [],
      jobName: '',
      serverIdTemp: '',
      rules: {
        jobName: [
          { required: true, message: '请输入任务名称', trigger: 'blur' }
        ],
        minx: [{ required: true, message: '请输入MinX', trigger: 'blur' }],
        ynum: [{ required: true, message: '请输入YNum', trigger: 'blur' }],
        maxx: [{ required: true, message: '请输入MaxX', trigger: 'blur' }],
        miny: [{ required: true, message: '请输入MinY', trigger: 'blur' }],
        maxy: [{ required: true, message: '请输入MaxY', trigger: 'blur' }],
        xnum: [{ required: true, message: '请输入XNum', trigger: 'blur' }],
        solver: [{ required: true, message: '请输入Solver', trigger: 'blur' }],
        initField: [
          { required: true, message: '请输入InitField', trigger: 'blur' }
        ],
        inflowMa: [
          { required: true, message: '请输入inflowMa', trigger: 'blur' }
        ],
        cfl: [{ required: true, message: '请输入CFL', trigger: 'blur' }],
        startTime: [
          { required: true, message: '请输入StartTime', trigger: 'blur' }
        ],
        endTime: [
          { required: true, message: '请输入EndTime', trigger: 'blur' }
        ],
        stepEcho: [
          { required: true, message: '请输入StepEcho', trigger: 'blur' }
        ]
      }
    }
  },
  watch: {
    imageType(newVal) {
      this.hasResult = true
      this.imageType = newVal
      this.getImages(this.currenttaskId, newVal).then(() => {
        if (this.allimgs.length === 0) {
          this.loading = true
        } else {
          this.updateStart(0)
        }
      })
    }
  },
  mounted() {
    //
    this.currenttaskId = this.$route.query.taskId
    this.taskstatus = this.$route.query.status
    this.currentjobName = this.$route.query.jobName
    if (this.currenttaskId && this.currentjobName) {
      // 编辑正在进行的任务
      this.disabled = true
      this.disabledrefresh = false
      this.getjobByName(this.currenttaskId)
      if (this.taskstatus === 1) {
        this.startTimer()
      } else {
        this.getImages(this.currenttaskId, this.imageType).then(() => {
          if (this.allimgs.length === 0) {
            this.loading = true
          } else {
            this.updateStart(0)
          }
        })
      }
    } else {
      // 创建任务
      this.disabledrefresh = true
      this.disabled = false
    }
  },

  methods: {
    async stopTask() {
      await stopTask(this.$route.query.taskId)
        .then(() => {
          this.$message.success('停止成功')
          this.$router.push('/timing/index')
        })
        .catch(err => {
          console.log(err)
        })
    },
    updateStart(val) {
      this.startIdx = val
      this.animationIndex = val
      console.log(this.startIdx)
      const imageObjects = this.allimgs.map(src => {
        const imgObj = new Image()
        imgObj.src = src
        return imgObj
      })
      const img = document.getElementById('img')
      const delay = 300
      const animation = i => {
        if (i === this.allimgs.length) {
          this.hasResult = false
          this.$forceUpdate
          return
        }

        img.src = imageObjects[i].src
        img.onload = () => {
          setTimeout(() => {
            animation(i + 1)
            this.animationIndex = i + 1 // 更新 animationIndex 以驱动滑动条
          }, delay)
        }
      }
      animation(this.startIdx) // 从指定的下标开始播放
    },

    // 获取图片
    async getImages(taskId, imageType) {
      this.allimgs = []
      var data = await getImgs(taskId, imageType)
      var content = data.content
      for (var item in content) {
        this.allimgs.push(content[item]['imageUrl'])
      }
    },

    async getwaitingjobByName(jobName) {
      const data = await getwaitingjob({ jobName: jobName })
        .then(res => {
          const temp = res.content[0]
          this.background = temp.picture
          this.refreshDrawBoard(temp)
        })
        .catch(err => {
          this.$message.error('获取图片信息失败')
        })
    },
    // 获取要编辑的图片
    async getjobByName(taskId) {
      const data = await get({ taskId: taskId })
        .then(res => {
          const temp = res.content[0]
          this.background = temp.picture
          this.refreshDrawBoard(temp)
        })

        .catch(err => {
          this.$message.error('获取图片信息失败')
        })
    },
    // 导入已有图片
    async refreshDrawBoard(o) {
      this.oToForm(o)
      this.background = o.picture

      await this.$refs.VueCanvasDrawing.redraw()
    },
    oToForm(o) {
      const form = this.$refs.form.model
      form.taskId = this.currenttaskId ? this.currenttaskId : null
      form.jobName = this.currentjobName ? this.currentjobName : null
      // 两种情况：一种编辑，一种创建时导入图片
      // 编辑要么status为0，要么为1
      // status为2说明任务已完成，说明是通过导入图片创建的，此时不能带
      if (o.status !== 2) form.status = o.status
      form.minx = o.minx
      form.miny = o.miny
      form.maxx = o.maxx
      form.maxy = o.maxy
      form.xnum = o.xnum
      form.ynum = o.ynum
      form.solver = o.solver
      form.initField = o.initField
      form.inflowMa = o.inflowMa
      form.cfl = o.cfl
      form.startTime = o.startTime
      form.endTime = o.endTime
      form.stepEcho = o.stepEcho
      form.coordinatesLen = o.coordinatesLen
      form.coordinatesArr = o.coordinatesArr
      form.picture = o.picture
      form.initialStrokes = o.initialStrokes
      this.coordinatesArr = o.coordinatesArr
      this.coordinatesLen = o.coordinatesLen
    },
    async getPicture() {
      const data = await get()
      this.historyPicture = data.content
      this.picturedialog = true
    },
    handleClose(done) {
      this.$confirm('确认关闭？')
        .then(_ => {
          done()
        })
        .catch(_ => {})
    },
    async submit() {
      if (this.$refs.VueCanvasDrawing.getAllStrokes().length !== 0) {
        if (
          Object.prototype.toString.call(this.coordinatesArr) ===
          '[object String]'
        ) {
          this.coordinatesArr = JSON.parse(this.coordinatesArr)
        }
        for (
          let i = 0;
          i < this.$refs.VueCanvasDrawing.getAllStrokes().length;
          i++
        ) {
          this.coordinatesArr.push(
            this.$refs.VueCanvasDrawing.getAllStrokes()[i]['coordinates']
          )
        }
        this.coordinatesArr = this.coordinatesArr.flat(Infinity)
        const minx = this.$refs.form.model.minx
        const miny = this.$refs.form.model.miny
        const maxx = this.$refs.form.model.maxx
        const maxy = this.$refs.form.model.maxy

        this._coordinatesArr = _.cloneDeep(this.coordinatesArr)
        this._coordinatesArr.forEach(function(item) {
          item['x'] = (
            parseFloat(minx) +
            (maxx - minx) * (item['x'] / 500)
          ).toFixed(5)
          item['y'] = (
            parseFloat(miny) +
            (maxy - miny) * ((500 - item['y']) / 500)
          ).toFixed(5)
        })
        this.coordinatesLen = this._coordinatesArr.length
        this._coordinatesArr = JSON.stringify(this._coordinatesArr)
        this.coordinatesArr = JSON.stringify(this.coordinatesArr)
        this.$refs.form.model.coordinatesLen = this.coordinatesLen
        this.$refs.form.model.coordinatesArr = this._coordinatesArr
        // 获取原始图片的base64编码
        this.$refs.form.model.picture = this.$refs.VueCanvasDrawing.save()
      }

      if (this.coordinatesLen === 0 || this.coordinatesArr.length === 0) {
        this.$message.error('绘图板不能为空！')
      } else {
        await addCFDTask(this.$refs.form.model)
          .then(res => {
            this.$message.success('提交成功')
            this.$router.push({ path: '/timing/index' })
          })
          .catch(err => {
            this.$message.error('提交失败')
          })
      }
    },

    async changeErase(choose) {
      if (choose === 'erase') this.erase = true
      else if (choose === 'paint') this.erase = false
      else if (choose === 'reset') {
        // 清空
        this.coordinatesArr = []
        this.coordinatesLen = 0
        this.erase = false
        this.background = ''
        await this.$refs.VueCanvasDrawing.redraw()
        this.$refs.VueCanvasDrawing.reset()
      } else {
        const temp = []
        for (
          let i = 0;
          i < this.$refs.VueCanvasDrawing.getAllStrokes().length;
          i++
        ) {
          for (
            let j = 0;
            j <
            this.$refs.VueCanvasDrawing.getAllStrokes()[i]['coordinates']
              .length;
            j++
          ) {
            temp.push(
              this.$refs.VueCanvasDrawing.getAllStrokes()[i]['coordinates'][j]
            )
          }
        }
        this.coordinatesArr = JSON.parse(this.coordinatesArr)
        for (let i = 0; i < temp.length; i++) {
          this.coordinatesArr.push(temp[i])
        }
        const minx = this.$refs.form.minx

        const miny = this.$refs.form.miny
        const maxx = this.$refs.form.maxx
        const maxy = this.$refs.form.maxy
        // this._coordinatesArr = [].concat(this.coordinatesArr);
        const _temp = _.cloneDeep(temp)
        this._coordinatesArr = _.cloneDeep(this.coordinatesArr)
        _temp.forEach(function(item) {
          item['x'] = (
            parseFloat(minx) +
            (maxx - minx) * (item['x'] / 500)
          ).toFixed(5)
          item['y'] = (
            parseFloat(miny) +
            (maxy - miny) * ((500 - item['y']) / 500)
          ).toFixed(5)
        })

        for (let i = 0; i < _temp.length; i++) {
          this._coordinatesArr.push(_temp[i])
        }
        this.coordinatesArr = JSON.stringify(_.cloneDeep(this._coordinatesArr))
        this.$refs.form.model.coordinatesLen = this._coordinatesArr.length
        this.$refs.form.model.coordinatesArr = this._coordinatesArr

        // 获取原始图片的base64编码
        this.$refs.form.model.picture = this.$refs.VueCanvasDrawing.save()

        this.refreshArray()
      }
    },

    async refreshArray() {
      await edit(this.$refs.form.model)
        .then(res => {
          this.$message.success('更新成功！')
        })
        .catch(err => {
          this.$message.error('更新失败！')
        })
    },
    // 钩子：在获取表格数据之前执行，false 则代表不获取数据
    [CRUD.HOOK.beforeRefresh]() {
      return true
    },
    startTimer() {
      this.timer = setInterval(() => {
        // 这里写定时任务的具体逻辑
        this.getImages(this.currenttaskId, this.imageType).then(() => {
          console.log(this.allimgs.length, this.beforelength)
          if (this.allimgs.length === 0) {
            this.loading = true
          } else {
            this.loading = false
            this.updateStart(this.allimgs.length - 1)
            this.beforelength = this.allimgs.length
          }
        })
      }, 2000)
    },
    stopTimer() {
      clearInterval(this.timer)
    }
  },
  beforeDestroy() {
    this.stopTimer()
  }
}
</script>

<style scoped>
/* .button {
  padding: 0;
  float: right;
} */

.image {
  width: 100%;
  display: block;
}

.clearfix:before,
.clearfix:after {
  display: table;
  content: '';
}

.clearfix:after {
  clear: both;
}
.el-col {
  margin-bottom: 20px;
}

.mask {
  background-color: rgb(0, 0, 0);
  opacity: 0.3;
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  z-index: 1;
}
</style>
