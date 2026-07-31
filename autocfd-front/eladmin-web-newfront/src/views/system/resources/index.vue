<template>
  <div class="app-container">
    <!--工具栏-->
    <div class="head-container">
      <!--如果想在工具栏加入更多按钮，可以使用插槽方式， slot = 'left' or 'right'-->
      <crudOperation :permission="permission" />
      <!--表单组件-->
      <el-dialog :close-on-click-modal="false" :before-close="crud.cancelCU" :visible.sync="crud.status.cu > 0" :title="crud.status.title" width="500px">
        <el-form ref="form" :model="form" :rules="rules" size="small" label-width="80px">
          <el-form-item label="服务器">
            <el-input v-model="form.cfdName" style="width: 370px;" />
          </el-form-item>
          <el-form-item label="计算资源目录">
            <el-input v-model="form.cfdResourcePath" style="width: 370px;" />
          </el-form-item>
          <el-form-item label="最大并发任务数">
            <el-input v-model="form.maxTaskNum" style="width: 370px;" />
          </el-form-item>
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button type="text" @click="crud.cancelCU">取消</el-button>
          <el-button :loading="crud.status.cu === 2" type="primary" @click="crud.submitCU">确认</el-button>
        </div>
      </el-dialog>
      <!--表格渲染-->
      <el-table ref="table" v-loading="crud.loading" :data="crud.data" size="small" style="width: 100%;" @selection-change="crud.selectionChangeHandler">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="cfdName" label="服务器" />
        <el-table-column prop="cfdResourcePath" label="计算资源目录" />
        <el-table-column prop="createBy" label="创建人" />
        <el-table-column prop="createTime" label="创建时间" />
        <el-table-column prop="updateBy" label="更新人" />
        <el-table-column prop="updateTime" label="更新时间" />
        <el-table-column prop="maxTaskNum" label="最大并发任务数" />
        <el-table-column v-if="checkPer(['admin','cfdResource:edit','cfdResource:del'])" label="操作" width="150px" align="center">
          <template slot-scope="scope">
            <udOperation
              :data="scope.row"
              :permission="permission"
            />
          </template>
        </el-table-column>
      </el-table>
      <!--分页组件-->
      <pagination />
    </div>
  </div>
</template>

<script>
import crudCfdResource from '@/api/system/cfdResource'
import CRUD, { presenter, header, form, crud } from '@crud/crud'
import rrOperation from '@crud/RR.operation'
import crudOperation from '@crud/CRUD.operation'
import udOperation from '@crud/UD.operation'
import pagination from '@crud/Pagination'

const defaultForm = { id: null, cfdName: null, runningTaskId: null, status: null, createBy: null, createTime: null, updateBy: null, updateTime: null, cfdResourcePath: null, cfdResourceId: null, maxTaskNum: null }
export default {
  name: 'CfdResource',
  components: { pagination, crudOperation, rrOperation, udOperation },
  mixins: [presenter(), header(), form(defaultForm), crud()],
  dicts: ['resource_status'],
  cruds() {
    return CRUD({ title: 'cfd计算资源', url: 'api/cfdResource', idField: 'id', sort: 'id,desc', crudMethod: { ...crudCfdResource }})
  },
  data() {
    return {
      permission: {
        add: ['admin', 'cfdResource:add'],
        edit: ['admin', 'cfdResource:edit'],
        del: ['admin', 'cfdResource:del']
      },
      rules: {
      }    }
  },
  methods: {


    // 钩子：在获取表格数据之前执行，false 则代表不获取数据
    [CRUD.HOOK.beforeRefresh]() {
      return true
  
    }
  }
}
</script>

<style scoped>

</style>
