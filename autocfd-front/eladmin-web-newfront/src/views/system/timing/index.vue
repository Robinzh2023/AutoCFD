<template>
  <div class="app-container">



    <!--工具栏-->
    <div class="head-container">
      <div v-if="crud.props.searchToggle">
        <!-- 搜索 -->
        <el-input
          v-model="query.jobName"
          clearable
          size="small"
          placeholder="输入任务名称搜索"
          style="width: 200px;"
          class="filter-item"
          @keyup.enter.native="crud.toQuery"
        />

        <rrOperation />
      </div>
      <!--如果想在工具栏加入更多按钮，可以使用插槽方式， slot = 'left' or 'right'-->

      <crudOperation :permission="permission" class="crud-opts-left">
        <template slot="left">
          <el-button
            style="display:inline-flex;align-items: center;margin: 0 3px 10px 0;padding: 7px 15px;"
            type="primary"
            icon="el-icon-plus"
            @click="tomain()"
            >添加</el-button
          >
          <!-- <el-button>hi</el-button> -->
        </template>
      </crudOperation>

      <!--表单组件-->

      <el-dialog
        :close-on-click-modal="false"
        :before-close="crud.cancelCU"
        :visible.sync="crud.status.cu > 0"
        title="查看参数"
        append-to-body
        width="730px"
      >
        <el-form
          ref="form"
          :inline="true"
          :model="form"
          :rules="rules"
          size="small"
          label-width="100px"
        >
          <el-form-item label="任务名称">
            <el-input
              v-model="form.jobName"
              :disabled="true"
              style="width: 220px;"
            />
          </el-form-item>
          <el-form-item label="CFL">
            <el-input
              v-model="form.cfl"
              :disabled="true"
              style="width: 220px;"
            />
          </el-form-item>
          <el-form-item label="startTime">
            <el-input
              v-model="form.startTime"
              :disabled="true"
              style="width: 220px;"
            />
          </el-form-item>
          <el-form-item label="endTime">
            <el-input
              v-model="form.endTime"
              :disabled="true"
              style="width: 220px;"
            />
          </el-form-item>
          <el-form-item label="initField">
            <el-input
              v-model="form.initField"
              :disabled="true"
              style="width: 220px;"
            />
          </el-form-item>
          <el-form-item label="MaxX">
            <el-input
              v-model="form.maxx"
              :disabled="true"
              style="width: 220px;"
            />
          </el-form-item>
          <el-form-item label="MaxY">
            <el-input
              v-model="form.maxy"
              :disabled="true"
              style="width: 220px;"
            />
          </el-form-item>
          <el-form-item label="MinX">
            <el-input
              v-model="form.minx"
              :disabled="true"
              style="width: 220px;"
            />
          </el-form-item>
          <el-form-item label="MinY">
            <el-input
              v-model="form.miny"
              :disabled="true"
              style="width: 220px;"
            />
          </el-form-item>
          <el-form-item label="Solver">
            <el-input
              v-model="form.solver"
              :disabled="true"
              style="width: 220px;"
            />
          </el-form-item>

          <el-form-item label="stepEcho">
            <el-input
              v-model="form.stepEcho"
              :disabled="true"
              style="width: 220px;"
            />
          </el-form-item>
          <el-form-item label="XNum">
            <el-input
              v-model="form.xnum"
              :disabled="true"
              style="width: 220px;"
            />
          </el-form-item>
          <el-form-item label="YNum">
            <el-input
              v-model="form.ynum"
              :disabled="true"
              style="width: 220px;"
            />
          </el-form-item>
          <el-form-item label="inflowMa">
            <el-input
              v-model="form.inflowMa"
              :disabled="true"
              style="width: 220px;"
            />
          </el-form-item>
          <el-form-item label="原始图片">
            <el-image
              style="width: 200px; height: 200px;"
              :src="form.picture"
              fit="fit"
            />
          </el-form-item>
          <el-form-item label="计算结果">
            <template slot-scope="scope">
              <el-image
                v-if="scope.row.pictureDone !== ''"
                style="width: 200px; height: 200px;filter: blur(4px);transition: all 100s ease-out;"
                :src="scope.row.pictureDone"
                fit="fit"
              />
              <!--              <el-empty v-else description="暂无计算结果"></el-empty>-->
            </template>
          </el-form-item>
        </el-form>

        <div slot="footer" class="dialog-footer">
          <el-button type="text" @click="crud.cancelCU">取消</el-button>
          <el-button type="primary" @click="crud.cancelCU">确认</el-button>
        </div>
      </el-dialog>

      <!--表格渲染-->
      <el-table
        ref="table"
        v-loading="crud.loading"
        :data="crud.data"
        size="small"
        style="width: 100%;"
        @selection-change="crud.selectionChangeHandler"
      >
        <el-table-column type="selection" width="55" />
        <!--        任务ID，任务名称，运行服务器，运行核数，任务状态，开始时间，结束时间，-->
        <el-table-column prop="jobName" label="任务名称" />
        <el-table-column prop="computeResourceId" label="计算资源id"/>
        <el-table-column prop="createTime" label="创建时间" />
        <el-table-column prop="updateTime" label="最新状态变更时间" />
        <el-table-column prop="status" label="任务状态">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.status == 0" size="small" type="danger"
              >未开始
            </el-tag>
            <el-tag v-if="scope.row.status == 1" size="small" type="warning"
              >正在计算
            </el-tag>
            <el-tag v-if="scope.row.status == 2" size="small" type="success"
              >计算完成
            </el-tag>
            <el-tag v-if="scope.row.status == 3" size="small" type="danger"
              >计算失败
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column label="操作" width="250px" align="center">
          <template slot-scope="scope">
            <el-button
              style="display: inline;"
              type="primary"
              @click="showPicture(scope.row.taskId)"
              >图库</el-button
            >

            <!-- 如果status为0或者为1，说明正在计算或还在队列中，则可以编辑 -->

            <el-button
              v-show="scope.row.status !== 0 && scope.row.status !== 3"
              style="display: inline;"
              type="warning"
              @click="tomain(scope.row.taskId, scope.row.jobName,scope.row.status)"
              >详情</el-button
            >
            <el-button
              style="display: inline;"
              type="danger"
              v-show="scope.row.status === 2 || scope.row.status === 3"
              @click="
                deletetask(scope.row.taskId)

              "
              >删除</el-button
            >
            <!-- 正在计算 -->
            <!-- 实时去掉，改成到详情里显示 -->
            <!-- <el-button
              v-show="scope.row.status === 1"
              style="display: inline;margin-top: 2px;"
              type="warning"
              @click="beginCheck(scope.row.taskId)"
              >实时</el-button
            > -->
            <!-- 已完成的只能查看 -->
            <el-button
              v-show="scope.row.status !== 2 && scope.row.status !== 3"
              style="display: inline;margin-top: 2px;"
              type="danger"
              @click="stopTask(scope.row.taskId)"
              >停止</el-button
            >

            <!-- 实施任务渲染 -->

            <!-- <el-dialog
              title="实时状态"
              :visible.sync="thisMomentVisible"
              width="30%"
            >
              <el-image
                id="thisMomentImage"
                v-if="hasImage"
                style="width: 100%;height: 100%;"
                :src="thisMomentURL"
                fit="fit"
              ></el-image>
              <el-empty
                v-else
                style="width: 100%;height: 100%;"
                description="正在生成中……请稍等"
              ></el-empty>
              <span slot="footer" class="dialog-footer">
                <el-button
                  @click="
                    thisMomentVisible = false
                    beginCheckButton = false
                  "
                  >取 消</el-button
                >
                <el-button
                  type="primary"
                  @click="
                    thisMomentVisible = false
                    beginCheckButton = false
                    showPicture(scope.row.taskId)
                  "
                  >查看详情</el-button
                >

                <el-button
                  type="primary"
                  :loading="loadingBtn"
                  @click="
                    thisMomentVisible = false
                    beginCheckButton = false
                    loadingBtn = true
                    beginCheck(scope.row.taskId)
                  "
                  >{{ loadingBtn ? '生成中' : '重新生成' }}</el-button
                >

                <el-button
                  type="primary"
                  @click="
                    thisMomentVisible = false
                    beginCheckButton = false
                  "
                  >确 定</el-button
                >
              </span>
            </el-dialog> -->
          </template>
        </el-table-column>
      </el-table>
      <!--分页组件-->
      <pagination />
    </div>
  </div>
</template>

<script>
// import crudMntServer from '@/api/mntServer'
import {
  crudServer,
  stopTask,
  deleteTask,
  getCFDTasking,
  get,
  getThisMoment
} from '@/api/cfd/cfd'
// import { add } from '@/api/mnt/serverDeploy'
import CRUD, { presenter, header, form, crud } from '@crud/crud'
import rrOperation from '@crud/RR.operation'
import crudOperation from '@crud/CRUD.operation'
import udOperation from '@crud/UD.operation'
import pagination from '@crud/Pagination'
import VueDrawingCanvas from 'vue-drawing-canvas'
import background from '@/assets/painter/background.png'
import axios from 'axios'

const defaultForm = {
  minx: 0.0,
  maxx: 1.0,
  miny: 0.0,
  maxy: 1.0,
  xnum: 100,
  ynum: 100,
  solver: 'VanLeer',
  initField: 0,
  inflowMa: 3.5,
  cfl: 0.8,
  startTime: 0,
  endTime: 100,
  stepEcho: 100,
  coordinatesLen: 0,
  coordinatesArr: []
}
// const defaultForm = { serverId: null, createBy: null, createTime: null, updateBy: null, updateTime: null, cfl: null, endTime: null, initField: null, maxx: null, maxy: null, minx: null, miny: null, solver: null, startTime: null, stepEcho: null, xnum: null, ynum: null, account: null, inflowMa: null, ip: null, jobName: null, name: null, password: null, port: null }
export default {
  name: 'Server',
  // eslint-disable-next-line vue/no-unused-components
  components: {
    pagination,
    crudOperation,
    rrOperation,
    udOperation,
    VueDrawingCanvas
  },
  mixins: [presenter(), header(), form(defaultForm), crud()],
  cruds() {
    return CRUD({
      title: '任务参数',
      url: '/api/cfdTask',
      idField: 'taskId',
      sort: 'taskId,desc',
      crudMethod: { ...crudServer },
      optShow: {
        add: false,
        edit: false,
        del: false,
        reset: true,
        download: true
      }
      // queryOnPresenterCreated: false
    })
  },
  data() {
    return {
      loadingBtn: false,
      hasImage: false,
      timer: undefined,
      beginCheckButton: false,
      thisMomentURL: '',
      thisMomentVisible: false,
      tableData: [],
      coordinatesArr: [],
      coordinatesLen: 0,
      picturenull: '',
      erase: false,
      background: background,
      permission: {
        add: ['admin', 'cfdTask:add'],
        edit: ['admin', 'cfdTask:edit']
        // del: ['admin', 'cfdTask:del'],
      },

      rules: {
        jobName: [
          { required: true, message: '请输入任务名称', trigger: 'blur' }
        ],
        minx: [{ required: true, message: '请输入MinX', trigger: 'blur' }],
        maxx: [
          // Bean
          { required: true, message: '请输入MaxX', trigger: 'blur' }
        ],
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
  mounted(){
    this.getBannerData();
  },

  methods: {


    async getBannerData(){
      await getCFDTasking()
      .then((res) => {
        var data = res.content
        console.log(res.content)
        let counts = data.reduce((acc, curr) => {
            if (curr.status === "0") {
                acc.available += 1;
            } else if (curr.status === "1") {
                acc.occupied += 1;
            }
            return acc;
        }, { available: 0, occupied: 0 });
        console.log(counts.occupied)
        this.bannerdata.avaliable = String(counts.available)
        this.bannerdata.used = String(counts.occupied)
        this.bannerdata.total = String(data.length)

      })

    },


    toDetail(e) {
      console.log(e)
    },
    beginCheck(taskId) {
      this.loadingBtn = true
      this.hasImage = false
      this.$forceUpdate()
      this.thisMomentVisible = true
      this.hasImage = false
      this.thisMoment(taskId)
    },
    thisMoment(taskId) {
      axios
        // .get(`http://10.106.0.145:8080/api/cfdTaskImage/getLastImgByTaskId?taskId=${taskId}`)
        .get(
          `http://10.106.0.145:8080/api/cfdTaskImage/gengif?taskId=${taskId}`
        )
        .then(res => {
          console.log(res.data)

          if (res.data) {
            this.hasImage = true
            this.thisMomentURL =
              'http://10.10.22.106:9000/cfdimages/' + res.data
            localStorage.setItem('thisMomentPicture', res.data)
            this.loadingBtn = false
            this.$forceUpdate()
          } else {
            this.thisMomentURL = ''
            this.hasImage = false
          }
        })
        .catch(err => {
          console.error(err)
        })
    },
    async deletetask(taskId) {
      await deleteTask(taskId)
        .then(() => {
          this.$message.success('删除成功')
        })
        .catch(() => {
          this.$message.error('删除失败')
        })
      this.crud.refresh()
    },
    refreshPage() {
      this.$router.go(0)
    },
    tomain(taskId, jobName,status) {
      this.$router.push({
        path: '/mnt/serverDeploy/index',
        query: {
          taskId: taskId,
          jobName: jobName,
          status: status
        }
      })
    },
    showPicture(id) {
      this.$router.push('/cfd/picture/index/' + id)
    },
    async stopTask(taskId) {
      await stopTask(taskId)
        .then(() => {
          this.$message.success('停止成功')
          this.refreshPage()
        })
        .catch(err => {
          this.$message.error('停止失败')
        })
    },

    [CRUD.HOOK.beforeRefresh]() {
      return true
    }
  },
  watch: {
    beginCheckButton() {
      if (this.beginCheckButton === false) {
        clearInterval(this.timer)
      }
    }
  },
  beforeDestroy() {
    clearInterval(this.timer)
  }
}
</script>

<style scoped>
.fadeout {
  -webkit-transition: all 0.67s;
  -moz-transition: all 0.67s;
  -ms-transition: all 0.67s;
  -o-transition: all 0.67s;
  transition: all 0.67s;
  opacity: 0;
}

.fadein {
  -webkit-transition: all 0.67s;
  -moz-transition: all 0.67s;
  -ms-transition: all 0.67s;
  -o-transition: all 0.67s;
  transition: all 0.67s;
  opacity: 1;
}
.crud-opts-left {
  display: flex;
}

</style>
