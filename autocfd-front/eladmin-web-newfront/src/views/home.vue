<template>
  <div class="dashboard-container">
    <div class="dashboard-editor-container">
      <el-row class="top-banner">
        <el-col :span="6" class="banner-item">
          <el-alert
            style="height: 70px"
            :title="bannerdata.servernum"
            type="info"
            description="系统服务器数"
            show-icon
            effect = "dark"
            :closable=false

          >
          </el-alert>
        </el-col>
        <el-col :span="6" class="banner-item">
          <el-alert
            style="height: 70px"
            :title="bannerdata.runningtasknum"
            type="warning"
            show-icon
            description="正在运行的任务数"
            effect = "dark"
            :closable=false

          >
          </el-alert>
        </el-col>
        <el-col :span="6" class="banner-item">
          <el-alert
            style="height: 70px"
            :title="bannerdata.successtasknum"
            type="success"
            description="计算成功的任务数"
            :closable=false
            effect = "dark"
            show-icon>
          </el-alert>
        </el-col>

        <el-col :span="6" class="banner-item">
          <el-alert
            style="height: 70px"
            :title="bannerdata.failtasknum"
            type="error"
            description="计算失败的任务数"
            :closable=false
            effect = "dark"
            show-icon>
          </el-alert>
        </el-col>
      </el-row>
      
      <el-row style="margin-top: 20px;">
        <el-col :span="6"  class="banner-item">
          <el-card>
          <pie-chart :piedata="piedata" />
          </el-card>
        </el-col>
      
        <el-col :span="18"  class="banner-item">
          <el-card>
            <line-chart :chart-data="lineChartData" />
          </el-card>
          
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
import GithubCorner from '@/components/GithubCorner'
import PanelGroup from './dashboard/PanelGroup'
import LineChart from './dashboard/LineChart'
import RadarChart from '@/components/Echarts/RadarChart'
import PieChart from '@/components/Echarts/PieChart'
import BarChart from '@/components/Echarts/BarChart'
import { getTaskInfo } from '@/api/cfd/cfd'
import { getServerNum } from '../api/cfd/cfd'

const lineChartData = {
  taskNum: {
    date: ['2023-09-10','2023-09-10','2023-09-10','2023-09-10','2023-09-10','2023-09-10','2023-09-10'],
    expectedData: [100, 120, 161, 134, 105, 160, 165],
    // actualData: [120, 82, 91, 154, 162, 140, 145]
  },
}

export default {
  name: 'Dashboard',
  components: {
    GithubCorner,
    PanelGroup,
    LineChart,
    RadarChart,
    PieChart,
    BarChart
  },
  data() {

    return {
      lineChartData: lineChartData.taskNum,
      piedata: [],
      bannerdata:{
        servernum:'0',
        successtasknum:'0',
        failtasknum:'0',
        runningtasknum:'0'
      }
    }
  },
  mounted() {
    this.getTaskStaticData()
    this.getServerStaticData()
  },
  methods: {
    async getServerStaticData() {
      var data = (await getServerNum())
      this.bannerdata.servernum = data.toString()
   
    },
    
   getPastSevenDays() {
      let result = [];
      for(let i=0; i<7; i++) {
        let d = new Date();
        d.setDate(d.getDate() - i);
        let month = '' + (d.getMonth() + 1);
        let day = '' + d.getDate();
        let year = d.getFullYear();

        if (month.length < 2) 
            month = '0' + month;
        if (day.length < 2) 
            day = '0' + day;

        result.push([year, month, day].join('-'));
      }
      return result;
   },
    async getTaskStaticData() {
      var data = (await getTaskInfo())
      this.bannerdata.runningtasknum = data.runningTaskNum.toString()
      this.bannerdata.successtasknum = data.successTaskNum.toString()
      this.bannerdata.failtasknum = data.failTaskNum.toString()
    

      var dayTaskNum = data.dayTaskNumSuccess
      var dayTaskNumFail = data.dayTaskNumFail
      // 遍历dayTaskNum，将其转换为lineChartData格式
      var date = []
      var expectedData = []
      var failData = []
      // 获得过去7天的日期year-month-day 格式
      var pastSevenDays = this.getPastSevenDays()
      // 遍历pastSevenDays，将其转换为lineChartData格式
      for (var i = pastSevenDays.length-1; i>=0 ; i--) {
        date.push(pastSevenDays[i])
        var flag = false
          // 在dayTaskNum中找到对应的日期，将其num加入expectedData
          for(var j = 0; j < dayTaskNum.length; j++){
            if(dayTaskNum[j].day == pastSevenDays[i]){
              expectedData.push(dayTaskNum[j].num)
              flag = true
              break
            }
          }
          if (!flag) {
            expectedData.push(0)
    
          }
        
      }
           // 遍历pastSevenDays，将其转换为lineChartData格式
      for (var i = pastSevenDays.length-1; i>=0 ; i--) {
        date.push(pastSevenDays[i])
        var flag = false
          // 在dayTaskNum中找到对应的日期，将其num加入expectedData
          for(var j = 0; j < dayTaskNumFail.length; j++){
            if(dayTaskNumFail[j].day == pastSevenDays[i]){
              failData.push(dayTaskNumFail[j].num)
            
              flag = true
              break
            }
          }
          if (!flag) {
            failData.push(0)
    
          }
        
      }

     
      // this.lineChartData.date = date
      this.lineChartData.expectedData = expectedData
      this.lineChartData.failData = failData
      console.log(this.lineChartData)

    
      var serverTaskNum = data.serverTaskNum
      for(var i = 0; i < serverTaskNum.length; i++){
        if(serverTaskNum[i].server != null || serverTaskNum[i].server != undefined){
         this.piedata.push({value:serverTaskNum[i].num,name:serverTaskNum[i].server})
        }
      }
      console.log(this.piedata)
      
    }


  }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
  .dashboard-editor-container {
    padding: 32px;
    background-color: rgb(255, 255, 255);
    position: relative;

    .github-corner {
      position: absolute;
      top: 0;
      border: 0;
      right: 0;
    }

    .chart-wrapper {
      background: #fff;
      padding: 16px 16px 0;
      margin-bottom: 32px;
    }
  }

  @media (max-width:1024px) {
    .chart-wrapper {
      padding: 8px;
    }
  }


  .top-banner {
    margin-bottom: 10px;
  }

  .banner-item{
   padding: 4px;
  }

</style>
