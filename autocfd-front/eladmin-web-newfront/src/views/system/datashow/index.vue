<template>
  <div class="app-container">
    <!--工具栏-->
    <div class="head-container">
      <div v-if="crud.props.searchToggle">
        <!-- 搜索 -->
        <el-input v-model="query.jobName" clearable size="small" placeholder="输入任务名称搜索" style="width: 200px;" class="filter-item" @keyup.enter.native="crud.toQuery" />

        <rrOperation />
      </div>
      <!--如果想在工具栏加入更多按钮，可以使用插槽方式， slot = 'left' or 'right'-->
      <crudOperation :permission="permission" />
      <!--表单组件-->

      <el-dialog :close-on-click-modal="false" :before-close="crud.cancelCU" :visible.sync="crud.status.cu > 0" title="查看参数" append-to-body width="730px">
        <el-form ref="form" :inline="true" :model="form" :rules="rules" size="small" label-width="100px">
          <el-form-item label="任务名称">
            <el-input :disabled="true" v-model="form.jobName" style="width: 220px;" />
          </el-form-item>
          <el-form-item label="CFL">
            <el-input :disabled="true" v-model="form.cfl" style="width: 220px;" />
          </el-form-item>
          <el-form-item label="startTime">
            <el-input :disabled="true" v-model="form.startTime" style="width: 220px;"/>
          </el-form-item>
          <el-form-item label="endTime">
            <el-input :disabled="true" v-model="form.endTime" style="width: 220px;" />
          </el-form-item>
          <el-form-item label="initField">
            <el-input :disabled="true" v-model="form.initField" style="width: 220px;" />
          </el-form-item>
          <el-form-item label="MaxX">
            <el-input :disabled="true" v-model="form.maxx" style="width: 220px;" />
          </el-form-item>
          <el-form-item label="MaxY">
            <el-input :disabled="true" v-model="form.maxy" style="width: 220px;" />
          </el-form-item>
          <el-form-item label="MinX">
            <el-input :disabled="true" v-model="form.minx" style="width: 220px;" />
          </el-form-item>
          <el-form-item label="MinY">
            <el-input :disabled="true" v-model="form.miny" style="width: 220px;" />
          </el-form-item>
          <el-form-item label="Solver">
            <el-input :disabled="true" v-model="form.solver" style="width: 220px;" />
          </el-form-item>

          <el-form-item label="stepEcho">
            <el-input :disabled="true" v-model="form.stepEcho" style="width: 220px;" />
          </el-form-item>
          <el-form-item label="XNum">
            <el-input :disabled="true" v-model="form.xnum" style="width: 220px;" />
          </el-form-item>
          <el-form-item label="YNum">
            <el-input :disabled="true" v-model="form.ynum" style="width: 220px;" />
          </el-form-item>
          <el-form-item label="inflowMa">
            <el-input :disabled="true" v-model="form.inflowMa" style="width: 220px;" />
          </el-form-item>

        </el-form>

        <div slot="footer" class="dialog-footer">
          <el-button type="text" @click="crud.cancelCU">取消</el-button>
          <el-button type="primary" @click="crud.cancelCU">确认</el-button>

          <!--          <el-button :loading="crud.status.cu === 2" type="primary" @click="submit(), crud.submitCU()">确认</el-button>-->
          <!--          <el-button :loading="crud.status.cu === 2" type="primary" @click="submit()">确认</el-button>-->

        </div>
      </el-dialog>
      <!--表格渲染-->
      <el-table ref="table" v-loading="crud.loading" :data="crud.data" size="small" style="width: 100%;" @selection-change="crud.selectionChangeHandler">
        <el-table-column type="selection" width="55" />
        <!--        任务ID，任务名称，运行服务器，运行核数，任务状态，开始时间，结束时间，-->
        <el-table-column prop="jobName" label="任务名称" />
        <el-table-column prop="createTime" label="创建时间" />
        <el-table-column prop="updateTime" label="结束时间" />
        <el-table-column prop="minx" label="MinX" />
        <el-table-column prop="maxx" label="MaxX" />
        <el-table-column prop="miny" label="MinY" />
        <el-table-column prop="maxy" label="MaxY" />
        <el-table-column prop="xnum" label="XNum" />
        <el-table-column prop="ynum" label="YNum" />
        <el-table-column prop="solver" label="Solver" />
        <el-table-column prop="initField" label="initField" />
        <el-table-column prop="inflowMa" label="inflowMa" />
        <el-table-column prop="cfl" label="CFL" />
        <el-table-column prop="startTime" label="startTime" />
        <el-table-column prop="endTime" label="endTime" />
        <el-table-column prop="stepEcho" label="stepEcho" />
        <el-table-column prop="coordinatesLen" label="coordinatesLen" />
        <el-table-column prop="status" label="任务状态" >
          <template slot-scope='scope' >
            <el-tag
              v-if="scope.row.status == 0"
              size="small"
              type="danger"
            >未开始
            </el-tag>
            <el-tag
              v-if="scope.row.status == 1"
              size="small"
              type="warning"
            >正在计算
            </el-tag>
            <el-tag
              v-if="scope.row.status == 2"
              size="small"
              type="success"
            >计算完成
            </el-tag>
            <el-tag
              v-if="scope.row.status == 3"
              size="small"
              type="danger"
            >计算失败
            </el-tag>
          </template>
        </el-table-column>

<!--        <el-table-column v-if="checkPer(['admin','serverDeploy:edit','serverDeploy:del'])" label="操作" width="150px" align="center">-->
<!--          <template slot-scope="scope">-->
<!--            <udOperation-->
<!--              :data="scope.row"-->
<!--              :permission="permission"-->
<!--            />-->
<!--          </template>-->
<!--        </el-table-column>-->
      </el-table>
      <!--分页组件-->
      <pagination />
    </div>
  </div>
</template>

<script>
// import crudMntServer from '@/api/mntServer'
import crudServer from '@/api/mnt/serverDeploy'
// import { add } from '@/api/mnt/serverDeploy'
import CRUD, { presenter, header, form, crud } from '@crud/crud'
import rrOperation from '@crud/RR.operation'
import crudOperation from '@crud/CRUD.operation'
import udOperation from '@crud/UD.operation'
import pagination from '@crud/Pagination'
import VueDrawingCanvas from 'vue-drawing-canvas'
import background from '@/assets/painter/background.png'

const defaultForm = { serverId: null, jobName: null, minx: 0.0, maxx: 1.0, miny: 0.0, maxy: 1.0, xnum: 100, ynum: 100,
  solver: 'VanLeer', initField: 0, inflowMa: 3.5, cfl: 0.8, startTime: 0, endTime: 100, stepEcho: 100, coordinatesLen: 0, coordinatesArr: [] }
// const defaultForm = { serverId: null, createBy: null, createTime: null, updateBy: null, updateTime: null, cfl: null, endTime: null, initField: null, maxx: null, maxy: null, minx: null, miny: null, solver: null, startTime: null, stepEcho: null, xnum: null, ynum: null, account: null, inflowMa: null, ip: null, jobName: null, name: null, password: null, port: null }
export default {
  name: 'Server',
  // defaultForm: { id: null, jobName: null, minx: 0.0, maxx: 1.0, miny: 0.0, maxy: 1.0, xnum: 100, ynum: 100,
  // solver: 'VanLeer', initField: null, inflowMa: 0, cfl: 0, startTime: 0, endTime: 100, stepEcho: 100, coordinatesLen: 0, coordinatesArr: [] },
  // eslint-disable-next-line vue/no-unused-components
  components: { pagination, crudOperation, rrOperation, udOperation, VueDrawingCanvas },
  mixins: [presenter(), header(), form(defaultForm), crud()],
  // mixins: [presenter(), header(), crud()],
  cruds() {
    return CRUD(
      { title: '任务参数', url: 'api/cfdTask', idField: 'taskId', sort: 'taskId,desc',
        crudMethod: { ... crudServer },
        optShow: {
          add: false,
          edit: false,
          del: true,
          reset: true,
          download: true
        }
        // queryOnPresenterCreated: false
      },)
  },
  data() {
    return {
      coordinatesArr: [],
      coordinatesLen: 0,
      picturenull: '',
      erase: false,
      background: background,
      permission: {
        add: ['admin', 'serverDeploy:add'],
        edit: ['admin', 'serverDeploy:edit'],
        del: ['admin', 'serverDeploy:del'],
      },
      rules: {
        jobName: [
          { required: true, message: '请输入任务名称', trigger: 'blur' }
        ],
        minx: [
          { required: true, message: '请输入MinX', trigger: 'blur' }
        ],
        maxx: [
          // Bean
          { required: true, message: '请输入MaxX', trigger: 'blur' }
        ],
        miny: [
          { required: true, message: '请输入MinY', trigger: 'blur' }
        ],
        maxy: [
          { required: true, message: '请输入MaxY', trigger: 'blur' }
        ],
        xnum: [
          { required: true, message: '请输入XNum', trigger: 'blur' }
        ],
        solver: [
          { required: true, message: '请输入Solver', trigger: 'blur' }
        ],
        initField: [
          { required: true, message: '请输入InitField', trigger: 'blur' }
        ],
        inflowMa: [
          { required: true, message: '请输入inflowMa', trigger: 'blur' }
        ],
        cfl: [
          { required: true, message: '请输入CFL', trigger: 'blur' }
        ],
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
  methods: {
    // submit() {
    //   this.$refs.form.model.coordinatesLen = this.coordinatesLen
    //   this.$refs.form.model.coordinatesArr = this.coordinatesArr
    //   console.log(this.$refs.form)
    // },

    // 钩子：在获取表格数据之前执行，false 则代表不获取数据
    [CRUD.HOOK.beforeRefresh]() {
      return true
    }
  }
}
</script>

<style scoped>

</style>
