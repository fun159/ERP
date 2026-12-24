<template lang="html">
  <div>
    <el-dialog v-dialogDrag :visible.sync="dialogVisible" :close-on-click-modal="false" :before-close="handleClose" title="导出项目" width="650px" append-to-body>
      <div>

        <!--<el-row :gutter="6">
          <el-col :span="12"><div class="grid-content bg-purple-light"><span style="font-weight:bold;">导出哪些数据</span></div></el-col>
        </el-row>
        <el-row :gutter="6">
          <el-col :span="2"><div class="grid-content bg-purple-light"/></el-col>
          <el-col :span="22"><div class="grid-content bg-purple-light">
            <el-radio-group v-model="radio">
              <el-radio :label="false">当前筛选的数据({{ data.length }}条)</el-radio>
              <el-radio :label="true">全部数据({{ total }}条)</el-radio>
            </el-radio-group>
          </div></el-col>
        </el-row>-->
        <el-row :gutter="6">
          <el-col :span="12"><div class="grid-content bg-purple-light"><span style="font-weight:bold;">导出哪些字段</span></div></el-col>
        </el-row>
        <el-row :gutter="0">
          <el-col :span="24">
            <div class="cusbox">
              <el-tag v-for="(item,index) in outwordList" :key="index" style="margin: 5px 5px">{{ item.key }}</el-tag>
            </div>
          </el-col>
        </el-row>
        <el-row :gutter="6">
          <el-col :span="12"><div class="grid-content bg-purple-light"><span style="font-weight:bold;">可选字段
            <el-checkbox :indeterminate="isIndeterminate" v-model="checkAll" @change="handleCheckAllChange">全选</el-checkbox>
          </span></div></el-col>
        </el-row>
        <el-row :gutter="0">
          <el-col :span="24">
            <div class="cusbox">
              <el-checkbox
                v-for="(item,index) in wordList"
                v-model="checkList"
                :key="index"
                :label="item"
                border
                size="small"
                @change="handleCheckedChange">{{ item.key }}</el-checkbox>
            </div>
          </el-col>
        </el-row>

      </div>
      <span slot="footer" class="dialog-footer">
        <el-button :loading="loading" type="primary" @click="startout" >开始导出</el-button>
      </span>
    </el-dialog>
  </div>
</template>
<script>
import { downFile } from '@/api/manage'
export default {
  components: {},
  props: {},
  data() {
    return {
      radio: false,
      fileName: '', // 导出文件名
      checkList: [], // 复选框绑定值(待选择)
      dialogVisible: false,
      data: [], // 列表页面的数据
      total: 0, // 总记录数
      entity: {}, // 列表字段
      wordList: [], // 可选字段
      outwordList: [], // 导出字段(标签显示列表-用于提交导出字段列表)
      checkAll: true, // 全选状态
      isIndeterminate: false, // 用以表示 checkbox 的不确定状态，一般用于实现全选的效果
      params: {}, // 查询条件
      exportXlsUrl: '', // 请求地址
      loading: false
    }
  },
  computed: {},
  watch: {
    dialogVisible() {
      var that = this
      var data = this.entity
      that.wordList = []
      Object.keys(data).forEach(function(key) {
        that.wordList.push({ key: data[key], value: key })
      })

      this.outwordList = this.checkList = that.wordList
      this.checkAll = true
    }
  },
  created() {

  },
  mounted() {},
  methods: {
    handleClose(done) {
      done()
    },
    /**
     * 可选择多选框监听
     */
    handleCheckedChange() {
      this.outwordList = this.checkList
      if (this.checkList.length !== this.wordList.length) {
        this.isIndeterminate = this.checkAll = false
      } else {
        this.checkAll = true
      }
    },
    /**
     * 导出按钮事件
     */
    startout() {
      console.log('选择(0-当前记录,1-总记录)：' + this.radio)
      console.log('导出字段：', this.outwordList)
      console.log('查询条件：', this.params)
      console.log('请求url:', this.exportXlsUrl)
      // var exportfield = []
      // this.outwordList.forEach(element => {
      //   Object.keys(element).forEach(function(key,index){
      //     if(index === 1){
      //       exportfield.push(element[key])
      //     }
      //   });
      // });
      var data = { exportfield: this.outwordList, params: this.params, isall: this.radio }
      console.log(data)
      this.loading = true
      downFile(this.exportXlsUrl, data).then(res => {
        if (typeof window.navigator.msSaveBlob !== 'undefined') {
          window.navigator.msSaveBlob(new Blob([res.data]), this.fileName + '.xls')
        } else {
          const url = window.URL.createObjectURL(new Blob([res.data]))
          const link = document.createElement('a')
          link.style.display = 'none'
          link.href = url
          link.setAttribute('download', this.fileName + '.xls')
          document.body.appendChild(link)
          link.click()
          document.body.removeChild(link) // 下载完成移除元素
          window.URL.revokeObjectURL(url) // 释放掉blob对象
        }
        this.loading = false
        this.$notify({
          title: '导出成功',
          type: 'success',
          duration: 2500
        })
      })
    },
    handleCheckAllChange(val) {
      this.outwordList = this.checkList = val ? this.wordList : []
      this.isIndeterminate = false
    }
  }
}
</script>
<style scoped>
.el-row {
  margin-bottom: 5px;
  &:last-child {
    margin-bottom: 0;
  }
}
.el-col {
  border-radius: 5px;
}
.bg-purple-dark {
  /* background: #99a9bf; */
}
.bg-purple {
  /* background: #d3dce6; */
}
.bg-purple-light {
  /* background: #e5e9f2; */
}
.grid-content {
  border-radius: 5px;
  min-height: 28px;
}
.row-bg {
  padding: 0px 0px;
  /* background-color: #f9fafc; */
}
i {
  font-size: 18px;
  /* float: right; */
}
.el-upload__tip {
  font-size: 12px;
  color: #606266;
  /* margin-top: 7px; */
}
.cusbox {
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.12), 0 0 6px rgba(0, 0, 0, 0.04);
    height: 125px;
    overflow-x: hidden;
}
.el-checkbox {
  margin-left: 10px;
  margin-right: 8px;
  margin-bottom: 5px;
  margin-top: 5px;
}
</style>
