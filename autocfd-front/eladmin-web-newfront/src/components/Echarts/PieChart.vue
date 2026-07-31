<template>
  <div :class="className" :style="{height:height,width:width}" :data  = "piedata" />
</template>

<script>
import echarts from 'echarts'
require('echarts/theme/macarons') // echarts theme
import { debounce } from '@/utils'

export default {
  props: {
    className: {
      type: String,
      default: 'chart'
    },
    width: {
      type: String,
      default: '100%'
    },
    height: {
      type: String,
      default: '400px'
    },
    piedata: {
      type: Array,
      required: true
    }
  },
  watch: {
    piedata: {
      deep: true,
      handler(val) {
        this.initChart(val)
      }
    }
  },

  data() {
    return {
      chart: null
    }
  },
  mounted() {
    this.initChart(this.piedata)
    this.__resizeHandler = debounce(() => {
      if (this.chart) {
        this.chart.resize()
      }
    }, 100)
    window.addEventListener('resize', this.__resizeHandler)
  },
  beforeDestroy() {
    if (!this.chart) {
      return
    }
    window.removeEventListener('resize', this.__resizeHandler)
    this.chart.dispose()
    this.chart = null
  },
  methods: {



    initChart(piedata) {
      this.chart = echarts.init(this.$el, 'macarons')

      this.chart.setOption({
        title: {
          text: '服务器任务分布',
      
          textStyle: {
            fontWeight: 'normal',
            fontSize: 14,
            color: 'black'
          }
        },
        tooltip: {
          trigger: 'item',
          formatter: '任务总数为{c}'
        },
        
        legend: {
          orient: 'vertical',
          bottom: 'bottom',
          data: piedata.map(item => item.name)
        },
        
        calculable: true,
        series: [
          {
            name: '计算任务总数',
            type: 'pie',
            center: ['50%', '50%'],
            data: piedata,
            label: {
          show: false
        },
          }
        ]
      })
    }
  }
}
</script>
