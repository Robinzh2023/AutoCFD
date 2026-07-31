<template>
  <div class="app-container">
    <!--工具栏-->
    <div class="head-container">
      <!--如果想在工具栏加入更多按钮，可以使用插槽方式， slot = 'left' or 'right'-->
      <crudOperation :permission="permission" />
      <!--表单组件-->
      <el-dialog
        :close-on-click-modal="false"
        :before-close="crud.cancelCU"
        :visible.sync="crud.status.cu > 0"
        :title="crud.status.title"
        width="800px"
      >
        <el-form ref="form" :model="form" :rules="rules" size="small" label-width="80px">
          <el-row>
            <el-col :span="12">
              <el-form-item label="jobName">
                <el-input v-model="form.jobName" style="width: 200px;" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="cfl">
                <el-input v-model="form.cfl" style="width: 200px;" /> </el-form-item
            ></el-col>
          </el-row>
          <el-row>
            <el-col :span="12"
              ><el-form-item label="inflowMa">
                <el-input v-model="form.inflowMa" style="width: 200px;" /> </el-form-item
            ></el-col>
            <el-col :span="12"
              ><el-form-item label="initField">
                <el-input v-model="form.initField" style="width: 200px;" /> </el-form-item
            ></el-col>
          </el-row>
          <el-row>
            <el-col :span="12"
              ><el-form-item label="maxX">
                <el-input v-model="form.maxx" disabled style="width: 200px;" /> </el-form-item
            ></el-col>
            <el-col :span="12"
              ><el-form-item label="maxY">
                <el-input v-model="form.maxy" disabled style="width: 200px;" /> </el-form-item
            ></el-col>
          </el-row>
          <el-row>
            <el-col :span="12"
              ><el-form-item label="minX">
                <el-input v-model="form.minx" disabled style="width: 200px;" /> </el-form-item
            ></el-col>
            <el-col :span="12"
              ><el-form-item label="minY">
                <el-input v-model="form.miny" disabled style="width: 200px;" /> </el-form-item
            ></el-col>
          </el-row>
          <el-row>
            <el-col :span="12">
              <el-form-item label="YNum">
                <el-input v-model="form.ynum" style="width: 200px;" />
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item label="XNum">
                <el-input v-model="form.xnum" style="width: 200px;" />
              </el-form-item>
            </el-col>
          </el-row>
          <!-- <el-form-item label="画板">
            <el-card class="box-card" shadow="never">
              <div slot="header" class="clearfix">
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
                  @click="changeErase('paint')"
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
                  icon="el-icon-check"
                  size="mini"
                  type="primary"
                  :loading="crud.status.cu === 2"
                  round
                  style="display:inline-block ;"
                  @click="changeErase('done')"
                  >更新</el-button
                >
              </div>

              <vue-drawing-canvas
                ref="VueCanvasDrawing"
                canvas-id="canvas"
                :line-width="3"
                width="500"
                height="500"
                :stroke-type="strokeType"
                :line-cap="lineCap"
                :line-join="lineJoin"
                :fill-shape="fillShape"
                :background-image="form.picture"
                :eraser="erase"
                :initial-image="initialImage"
                save-as="png"
              />
            </el-card>
          </el-form-item> -->
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button type="text" @click="crud.cancelCU">取消</el-button>
          <el-button :loading="crud.status.cu === 2" type="primary" @click="crud.submitCU"
            >确认</el-button
          >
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
        <el-table-column prop="jobName" label="任务名称" />
        <el-table-column prop="createTime" label="创建时间" />
        <el-table-column prop="ip" label="运行服务器" />
        <el-table-column prop="status" label="任务状态">
          <template slot-scope="scope">
            <el-tag size="small" type="danger">未开始</el-tag>
          </template>
        </el-table-column>

        <el-table-column
          v-if="checkPer(['admin', 'cfdTaskQueue:del'])"
          label="操作"
          width="150px"
          align="center"
        >
          <template slot-scope="scope">
            <udOperation :data="scope.row" :permission="permission" />
            <!-- <el-button
              style="display: inline;"
              size="mini"
              type="warning"
              v-show="scope.row.status !== 2"
              @click="tomain(scope.row.waitingTaskId, scope.row.jobName)"
              >编辑</el-button
            > -->
          </template>
        </el-table-column>
      </el-table>
      <!--分页组件-->
      <pagination />
    </div>
  </div>
</template>

<script>
import { add, edit, del } from '@/api/cfd/cfdTaskQueue';
import crudCfdTaskQueue from '@/api/cfd/cfdTaskQueue';
import CRUD, { presenter, header, form, crud } from '@crud/crud';
import rrOperation from '@crud/RR.operation';
import crudOperation from '@crud/CRUD.operation';
import udOperation from '@crud/UD.operation';
import pagination from '@crud/Pagination';
import VueDrawingCanvas from 'vue-drawing-canvas';
const defaultForm = {
  waitingTaskId: null,
  createBy: null,
  createTime: null,
  updateBy: null,
  updateTime: null,
  account: null,
  cfl: null,
  coordinatesArr: null,
  coordinatesLen: null,
  endTime: null,
  inflowMa: null,
  initField: null,
  ip: null,
  jobName: null,
  maxx: null,
  maxy: null,
  minx: null,
  miny: null,
  port: null,
  solver: null,
  startTime: null,
  stepEcho: null,
  xnum: null,
  ynum: null,
};
export default {
  name: 'CfdTaskQueue',
  components: { pagination, crudOperation, rrOperation, udOperation, VueDrawingCanvas },
  mixins: [presenter(), header(), form(defaultForm), crud()],
  cruds() {
    return CRUD({
      title: '任务等待队列',
      url: 'api/cfdTaskQueue',
      idField: 'waitingTaskId',
      sort: 'waitingTaskId,desc',
      optShow: {
        add: false,
        edit: false,
        del: true,
        reset: false,
      },
      crudMethod: { ...crudCfdTaskQueue },
    });
  },
  data() {
    return {
      permission: {
        add: ['admin', 'cfdTaskQueue:add'],
        edit: ['admin', 'cfdTaskQueue:edit'],
        del: ['admin', 'cfdTaskQueue:del'],
      },
      rules: {},
      dialogshow: false,
      coordinatesArr: [],
      background: '',
      coordinatesLen: 0,
      initialImage: [],
      strokeType: 'dash',
      lineCap: 'round',
      lineJoin: 'round',
      fillShape: true,
      // 存变化后的数组
      _coordinatesArr: [],
      erase: false,
      background: '',
    };
  },
  mounted: {},
  methods: {
    // async getjobByName(jobName) {
    //   const data = await get({ jobName: jobName })
    //     .then(res => {
    //       const temp = res.content[0];
    //       this.background = temp.picture;
    //       this.refreshDrawBoard(temp);
    //     })
    //     .catch(err => {
    //       this.$message.error('获取图片信息失败');
    //     });
    // },
    async changeErase(choose) {
      // alert(choose)
      if (choose === 'paint') this.erase = false;
      else if (choose === 'reset') {
        //清空
        this.coordinatesArr = [];
        this.coordinatesLen = 0;
        this.erase = false;
        this.background = '';
        await this.$refs.VueCanvasDrawing.redraw();
        this.$refs.VueCanvasDrawing.reset();
      } else {
        const temp = [];
        for (let i = 0; i < this.$refs.VueCanvasDrawing.getAllStrokes().length; i++) {
          for (
            let j = 0;
            j < this.$refs.VueCanvasDrawing.getAllStrokes()[i]['coordinates'].length;
            j++
          ) {
            temp.push(this.$refs.VueCanvasDrawing.getAllStrokes()[i]['coordinates'][j]);
          }
        }

        this.coordinatesArr = JSON.parse(this.coordinatesArr);
        for (let i = 0; i < temp.length; i++) {
          this.coordinatesArr.push(temp[i]);
        }
        // console.log(this.coordinatesArr);
        const minx = this.$refs.form.minx;
        const miny = this.$refs.form.miny;
        const maxx = this.$refs.form.maxx;
        const maxy = this.$refs.form.maxy;
        // this._coordinatesArr = [].concat(this.coordinatesArr);
        let _temp = _.cloneDeep(temp);
        this._coordinatesArr = _.cloneDeep(this.coordinatesArr);
        _temp.forEach(function(item) {
          item['x'] = (parseFloat(minx) + (maxx - minx) * (item['x'] / 500)).toFixed(5);
          item['y'] = (parseFloat(miny) + (maxy - miny) * ((500 - item['y']) / 500)).toFixed(5);
        });

        for (let i = 0; i < _temp.length; i++) {
          this._coordinatesArr.push(_temp[i]);
        }
        this.coordinatesArr = JSON.stringify(_.cloneDeep(this._coordinatesArr));
        this.$refs.form.model.coordinatesLen = this._coordinatesArr.length;
        this.$refs.form.model.coordinatesArr = this._coordinatesArr;

        // 获取原始图片的base64编码
        this.$refs.form.model.picture = this.$refs.VueCanvasDrawing.save();
        this.refreshArray();
        // }
      }
    },
    async refreshArray() {
      await edit(this.$refs.form.model)
        .then(res => {
          this.$message.success('更新成功！');
        })
        .catch(err => {
          this.$message.error('更新失败！');
        });
    },

    tomain(waitingTaskId, waitingjobName) {},
    // 钩子：在获取表格数据之前执行，false 则代表不获取数据
    [CRUD.HOOK.beforeRefresh]() {
      return true;
    },
  },
};
</script>

<style scoped></style>
