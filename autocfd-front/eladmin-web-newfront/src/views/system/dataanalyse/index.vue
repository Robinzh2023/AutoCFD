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
          style="width: 200px"
          class="filter-item"
          @keyup.enter.native="crud.toQuery"
        />

        <rrOperation />

        <el-main>
          <el-card class="card" style="height: 600px; overflow: scroll">
            <div style="width: 100%; margin-top: 0">
              <div class="line" />
            </div>
            <div class="gsjj_nr">
              <el-empty
                v-if="crud.data.length == 0"
                description="目前暂无数据"
              />
              <el-row
                style="margin-top: 20px"
                ref="table"
                v-loading="crud.loading"
                :data="crud.data"
                size="small"
                @selection-change="crud.selectionChangeHandler"
              >
                <el-col
                  v-for="item in crud.data"
                  :key="item.taskId"
                  :span="5"
                  style="margin-bottom: 15px"
                  :offset="1"
                >
                  <el-card :body-style="{ padding: '0px' }" shadow="hover">
                    <el-image
                      :src="item.picture == '' ? picture1 : item.picture"
                      fit="fit"
                    />

                    <div style="padding: 14px">
                      <h2
                        style="
                          font-size: 16px;
                          color: #a0a1a7;
                          font-weight: normal;
                          text-align: center;
                          margin: 0px;
                          padding: 0px;
                          display: block;
                          overflow: hidden;
                          word-break: keep-all;
                          white-space: nowrap;
                          text-overflow: ellipsis;
                        "
                      >
                        {{ item.jobName }}
                      </h2>

                      <div class="bottom clearfix">
                        <el-button
                          type="text"
                          disabled
                          style="float: left; padding-left: 3px"
                          >{{ item.createTime }}</el-button
                        >
                        <el-button
                          type="text"
                          style="float: right; padding-right: 6px"
                          @click="showDetail(item)"
                          >查看详情</el-button
                        >
                      </div>
                    </div>
                  </el-card>
                </el-col>
              </el-row>
            </div>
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
                :model="formInfo"
                :rules="rules"
                size="small"
                label-width="100px"
              >
                <el-form-item label="任务名称">
                  <el-input
                    :disabled="true"
                    v-model="formInfo.jobName"
                    style="width: 220px"
                  />
                </el-form-item>
                <el-form-item label="CFL">
                  <el-input
                    :disabled="true"
                    v-model="formInfo.cfl"
                    style="width: 220px"
                  />
                </el-form-item>
                <el-form-item label="startTime">
                  <el-input
                    :disabled="true"
                    v-model="formInfo.startTime"
                    style="width: 220px"
                  />
                </el-form-item>
                <el-form-item label="endTime">
                  <el-input
                    :disabled="true"
                    v-model="formInfo.endTime"
                    style="width: 220px"
                  />
                </el-form-item>
                <el-form-item label="initField">
                  <el-input
                    :disabled="true"
                    v-model="formInfo.initField"
                    style="width: 220px"
                  />
                </el-form-item>
                <el-form-item label="MaxX">
                  <el-input
                    :disabled="true"
                    v-model="formInfo.maxx"
                    style="width: 220px"
                  />
                </el-form-item>
                <el-form-item label="MaxY">
                  <el-input
                    :disabled="true"
                    v-model="formInfo.maxy"
                    style="width: 220px"
                  />
                </el-form-item>
                <el-form-item label="MinX">
                  <el-input
                    :disabled="true"
                    v-model="formInfo.minx"
                    style="width: 220px"
                  />
                </el-form-item>
                <el-form-item label="MinY">
                  <el-input
                    :disabled="true"
                    v-model="formInfo.miny"
                    style="width: 220px"
                  />
                </el-form-item>
                <el-form-item label="Solver">
                  <el-input
                    :disabled="true"
                    v-model="formInfo.solver"
                    style="width: 220px"
                  />
                </el-form-item>

                <el-form-item label="stepEcho">
                  <el-input
                    :disabled="true"
                    v-model="formInfo.stepEcho"
                    style="width: 220px"
                  />
                </el-form-item>
                <el-form-item label="XNum">
                  <el-input
                    :disabled="true"
                    v-model="formInfo.xnum"
                    style="width: 220px"
                  />
                </el-form-item>
                <el-form-item label="YNum">
                  <el-input
                    :disabled="true"
                    v-model="formInfo.ynum"
                    style="width: 220px"
                  />
                </el-form-item>
                <el-form-item label="inflowMa">
                  <el-input
                    :disabled="true"
                    v-model="formInfo.inflowMa"
                    style="width: 220px"
                  />
                </el-form-item>
                <el-form-item label="原始图片">
                  <el-image
                    style="width: 200px; height: 200px"
                    :src="formInfo.picture"
                    fit="fit"
                  ></el-image>
                </el-form-item>
              </el-form>

              <div slot="footer" class="dialog-footer">
                <el-button type="text" @click="crud.cancelCU">取消</el-button>
                <el-button type="primary" @click="crud.cancelCU"
                  >确认</el-button
                >

                <!--          <el-button :loading="crud.status.cu === 2" type="primary" @click="submit(), crud.submitCU()">确认</el-button>-->
                <!--          <el-button :loading="crud.status.cu === 2" type="primary" @click="submit()">确认</el-button>-->
              </div>
            </el-dialog>
          </el-card>
        </el-main>
      </div>
      <!--如果想在工具栏加入更多按钮，可以使用插槽方式， slot = 'left' or 'right'-->
      <crudOperation :permission="permission" />
      <!-- <pagination /> -->
    </div>
  </div>
</template>

<script>
import crudServer from '@/api/cfd/cfd'
// import { add } from '@/api/mnt/serverDeploy'
import CRUD, { presenter, header, form, crud } from '@crud/crud'
import rrOperation from '@crud/RR.operation'
import crudOperation from '@crud/CRUD.operation'
import udOperation from '@crud/UD.operation'
import pagination from '@crud/Pagination'

import background from '@/assets/painter/background.png'
import picture1 from '@/assets/painter/2.png'
import Pagination from '../../../components/Crud/Pagination.vue'

const defaultForm = {
  serverId: null,
  jobName: null,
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

export default {
  name: 'Dataanalyse',
  // eslint-disable-next-line vue/no-unused-components
  components: { pagination, crudOperation, rrOperation, udOperation },
  mixins: [presenter(), header(), form(defaultForm), crud()],
  // mixins: [presenter(), header(), crud()],
  cruds() {
    return CRUD({
      title: '任务参数',
      url: 'api/cfdTask',
      idField: 'taskId',
      sort: 'taskId,desc',
      crudMethod: { ...crudServer },
      optShow: {
        add: false,
        edit: false,
        del: false,
        reset: true,
        download: false
      }
      // queryOnPresenterCreated: false
    })
  },
  data() {
    return {
      picture1: picture1,
      coordinatesArr: [],
      coordinatesLen: 0,
      picturenull: '',
      erase: false,
      background: background,
      permission: {
        add: ['admin', 'serverDeploy:add'],
        edit: ['admin', 'serverDeploy:edit'],
        del: ['admin', 'serverDeploy:del']
      },
      formInfo: [],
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
  methods: {
    showDetail(item) {
      this.formInfo = item
      this.crud.status.add = CRUD.STATUS.PREPARED
    },
    [CRUD.HOOK.beforeRefresh]() {
      return true
    }
  }
}
</script>

<style scoped></style>
