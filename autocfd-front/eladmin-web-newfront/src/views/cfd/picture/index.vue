<template>
  <el-main>
    <el-card class="card" style=" overflow: scroll">
      <div style="width: 100%; margin-top: 0">
        <div class="line" />
      </div>
      <div class="gsjj_nr">
        <el-select v-model="imageType" placeholder="请选择要展示的物理量">
          <el-option
            v-for="item in options"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          >
          </el-option>
        </el-select>
        <el-empty v-if="total === 0" description="目前暂无数据" />
        <el-row
          ref="table"
          style="margin-top: 20px"
          :data="picArr"
          size="small"
        >
          <el-col
            v-for="item in picArr"
            :key="item.id"
            :span="5"
            style="margin-bottom: 15px"
            :offset="1"
          >
            <el-card :body-style="{ padding: '0px' }" shadow="hover">
              <el-image style="width: 100%;" :src="item.imageUrl" fit="fill" />
              <div class="bottom clearfix">
                <el-button
                  type="text"
                  style="display:block;margin:0 auto"
                  @click="showDetail(item)"
                  >图片编号: {{ item.id }}</el-button
                >
              </div>
            </el-card>
          </el-col>
        </el-row>
      </div>
      <el-dialog
        title="查看参数"
        :visible.sync="dialogVisible"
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
              v-model="formInfo.jobName"
              :disabled="true"
              style="width: 220px"
            />
          </el-form-item>
          <el-form-item label="CFL">
            <el-input
              v-model="formInfo.cfl"
              :disabled="true"
              style="width: 220px"
            />
          </el-form-item>
          <el-form-item label="startTime">
            <el-input
              v-model="formInfo.startTime"
              :disabled="true"
              style="width: 220px"
            />
          </el-form-item>
          <el-form-item label="endTime">
            <el-input
              v-model="formInfo.endTime"
              :disabled="true"
              style="width: 220px"
            />
          </el-form-item>
          <el-form-item label="initField">
            <el-input
              v-model="formInfo.initField"
              :disabled="true"
              style="width: 220px"
            />
          </el-form-item>
          <el-form-item label="MaxX">
            <el-input
              v-model="formInfo.maxx"
              :disabled="true"
              style="width: 220px"
            />
          </el-form-item>
          <el-form-item label="MaxY">
            <el-input
              v-model="formInfo.maxy"
              :disabled="true"
              style="width: 220px"
            />
          </el-form-item>
          <el-form-item label="MinX">
            <el-input
              v-model="formInfo.minx"
              :disabled="true"
              style="width: 220px"
            />
          </el-form-item>
          <el-form-item label="MinY">
            <el-input
              v-model="formInfo.miny"
              :disabled="true"
              style="width: 220px"
            />
          </el-form-item>
          <el-form-item label="Solver">
            <el-input
              v-model="formInfo.solver"
              :disabled="true"
              style="width: 220px"
            />
          </el-form-item>

          <el-form-item label="stepEcho">
            <el-input
              v-model="formInfo.stepEcho"
              :disabled="true"
              style="width: 220px"
            />
          </el-form-item>
          <el-form-item label="XNum">
            <el-input
              v-model="formInfo.xnum"
              :disabled="true"
              style="width: 220px"
            />
          </el-form-item>
          <el-form-item label="YNum">
            <el-input
              v-model="formInfo.ynum"
              :disabled="true"
              style="width: 220px"
            />
          </el-form-item>
          <el-form-item label="inflowMa">
            <el-input
              v-model="formInfo.inflowMa"
              :disabled="true"
              style="width: 220px"
            />
          </el-form-item>
          <el-form-item label="原始图片">
            <el-image
              style="width: 200px; height: 200px"
              :src="formInfo.picture"
              fit="fit"
            />
          </el-form-item>
        </el-form>

        <div slot="footer" class="dialog-footer">
          <el-button type="text" @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="dialogVisible = false"
            >确认</el-button
          >
        </div>
      </el-dialog>
    </el-card>
    <el-pagination
      :current-page.sync="page"
      :page-size="pageSize"
      layout="total, prev, pager, next"
      :total="total"
      @current-change="handleCurrentChange"
    />
  </el-main>
</template>
<script>
import Layout from '@/layout/index'
import { getPicture, get } from '@/api/cfd/cfd'
import defaultpic from '@/assets/404_images/404.png'

export default {
  name: 'Picture',
  components: { Layout },
  // eslint-disable-next-line vue/no-unused-components
  data() {
    return {
      formInfo: [],
      taskId: null,
      pageSize: 8,
      page: 0,
      picArr: [],
      total: 0,
      errorimg: defaultpic,
      dialogVisible: false,
      imageType: '',
      options: [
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
      ]
    }
  },
  getUrl(url) {
    urltemp = url.toLowerCase()
    // 判断urltemp是否包含指定的字符串

    if (
      !urltemp.includes('jpg') &&
      !urltemp.includes('png') &&
      !urltemp.includes('jpeg')
    ) {
      console.log('@/assets/404_images/404.png')
      return '@/assets/404_images/404.png'
    } else return url
  },
  mounted() {
    this.taskId = this.$route.params.id

    this.getpicture(this.taskId, this.page, this.pageSize, 'U')
    this.initForm(this.taskId)
  },
  watch: {
    imageType(newVal) {
      // console.log(oldVal, newVal)
      this.getpicture(this.taskId, this.page, this.pageSize, newVal)
    }
  },
  methods: {
    handleCurrentChange(page) {
      this.getpicture(
        this.taskId,
        page,
        this.pageSize,
        this.imageType ? this.imageType : 'U'
      )
    },
    showDetail(item) {
      this.dialogVisible = true
    },
    async getpicture(id, page, size, imageType) {
      await getPicture(id, page - 1, size, imageType)
        .then(value => {
          this.picArr = value.content
          this.total = value.totalElements
        })
        .catch(err => {
          console.log(err)
        })
    },
    async initForm(id) {
      const data = await get({ taskId: id })
      this.formInfo = data.content[0]
    }
  }
}
</script>
<style scoped>
.demo-image-error {
}
</style>
