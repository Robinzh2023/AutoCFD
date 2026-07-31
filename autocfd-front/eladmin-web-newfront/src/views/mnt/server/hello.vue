<template>
  <div>
    111
    <!-- <el-button>jjj</el-button> -->
    <img id="img" style="width: 200px;" />
  </div>
</template>

<script>
import { getImgs } from '../../../api/cfd/cfd'
export default {
  data() {
    return {
      allimgs: []
    }
  },
  methods: {
    async getImages() {
      var data = (await getImgs()).data
      var content = data.content

      for (var item in content) {
        // console.log(content[item])
        this.allimgs.push(content[item]['imageUrl'])
      }
      // console.log(this.allimgs)
    }
  },
  mounted() {
    this.getImages().then(() => {
      const img = document.getElementById('img')
      const delay = 100
      const imgCount = this.allimgs.length
      const animation = i => {
        if (i === imgCount) {
          animation(0)
          return
        }
        // console.log(this.allimgs[i])
        img.src = this.allimgs[i]
        img.onload = () => {
          setTimeout(() => {
            animation(i + 1)
          }, delay)
        }
      }
      animation(0)
    })
  }
}
</script>
