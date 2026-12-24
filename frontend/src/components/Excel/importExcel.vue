<template lang="html">
  <div>
    <el-dialog v-dialogDrag :visible.sync="dialogVisible" :close-on-click-modal="false" :before-close="handleClose" title="导入项目" width="500px" append-to-body>
      <div>
        <el-row :gutter="6">
          <el-col :span="2"><div class="grid-content bg-purple"><i class="el-icon-download"/></div></el-col>
          <el-col :span="22"><div class="grid-content bg-purple-light"><span style="font-weight:bold;">下载模板</span></div></el-col>
        </el-row>
        <el-row :gutter="6">
          <el-col :span="2"><div class="grid-content bg-purple"/></el-col>
          <el-col :span="22"><div class="grid-content bg-purple-light"><span class="el-upload__tip">为提高导入的成功率，请下载并使用系统提供的模板</span></div></el-col>
        </el-row>
        <el-row :gutter="6">
          <el-col :span="2"><div class="grid-content bg-purple"/></el-col>
          <el-col :span="22"><div class="grid-content bg-purple-light">
            <el-button size="mini" @click="downloadTemplate">下载模板</el-button>
          </div></el-col>
        </el-row>
        <el-row :gutter="6">
          <el-col :span="2"><div class="grid-content bg-purple"><i class="el-icon-upload"/></div></el-col>
          <el-col :span="22"><div class="grid-content bg-purple-light"><span style="font-weight:bold;">上传文件</span></div></el-col>
        </el-row>
        <el-row :gutter="6">
          <el-col :span="2"><div class="grid-content bg-purple"/></el-col>
          <el-col :span="22"><div class="grid-content bg-purple-light"><span class="el-upload__tip">只仅支持xlsx,xls,csv,doc,docx文件</span></div></el-col>
        </el-row>
        <el-row :gutter="6">
          <el-col :span="2"><div class="grid-content bg-purple"/></el-col>
          <el-col :span="22"><div class="grid-content bg-purple-light"><span class="el-upload__tip">文件大小≤4M</span></div></el-col>
        </el-row>
        <el-row :gutter="6">
          <el-col :span="2"><div class="grid-content bg-purple"/></el-col>
          <el-col :span="22"><div class="grid-content bg-purple-light">
            <el-upload
              ref="upload"
              :on-preview="handlePreview"
              :on-remove="handleRemove"
              :before-remove="beforeRemove"
              :before-upload="beforeupload"
              :limit="1"
              :on-error="onerror"
              :on-success="onsuccess"
              :auto-upload="false"
              :headers="headers"
              :on-exceed="handleExceed"
              :on-progress="onprogress"
              :file-list="fileList"
              :on-change="onchange"
              :action="importUrl"
              accept=".xls,.xlsx"
              class="upload-demo"
              multiple>
              <el-button size="mini">点击上传</el-button>
            </el-upload>
          </div></el-col>
        </el-row>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button :loading="loading" type="primary" @click="startImport">开始导入</el-button>
      </span>
    </el-dialog>
    <el-dialog v-dialogDrag :visible.sync="dialogVisibleOk" :close-on-click-modal="false" :before-close="handleClose" title="导入项目" width="500px" append-to-body>
      <div>
        <el-row :gutter="0" type="flex" justify="center">
          <el-col :span="4">
            <el-progress :percentage="100" :width="50" type="circle" status="success"/>
          </el-col>
        </el-row>
        <el-row :gutter="0" type="flex" justify="center">
          <el-col :span="4">
            <span>导入完成</span>
          </el-col>
        </el-row>
        <el-row :gutter="6" type="flex" justify="space-around">
          <el-col :span="4"><div class="grid-content bg-purple"/></el-col>
          <el-col :span="15"><div class="grid-content bg-purple-light"><span style="font-weight:bold;">成功导入数据{{ successList.length }}条，导入失败数据{{ errorList.length }}条。</span></div></el-col>
          <el-col :span="4"><div class="grid-content bg-purple"/></el-col>
        </el-row>
        <el-row :gutter="6" type="flex" justify="space-around">
          <el-col :span="4"><div class="grid-content bg-purple"/></el-col>
          <el-col :span="416"><div class="grid-content bg-purple-light"><el-link type="warning" @click="downloadError"><span style="font-weight:bold;">下载导入失败的数据</span></el-link></div></el-col>
          <el-col :span="4"><div class="grid-content bg-purple"/></el-col>
        </el-row>
        <el-row :gutter="6">
          <div class="grid-content bg-purple" style="margin: 0 auto; text-align: center;"><el-button size="mini" @click="continueImport">继续导入</el-button></div>
        </el-row>
      </div>
    </el-dialog>
  </div>
</template>
<script>
import { getToken } from '@/utils/auth'
import { downFile } from '@/api/manage'
const baseUrl = process.env.BASE_API
export default {
  components: {},
  props: {},
  data() {
    return {
      headers: {
        'token': getToken()
      },
      successList: [], // 导入成功返回结果
      errorList: [], // 导入失败返回结果
      importXlsUrl: '',
      dialogVisible: false,
      dialogVisibleOk: false,
      fileList: [], // { name: 'food.jpeg', url: 'https://fuss10.elemecdn.com/3/63/4e7f3a15429bfda99bce42a18cdd1jpeg.jpeg?imageMogr2/thumbnail/360x360/format/webp/quality/100' }
      loading: false,
      templateName: '' // 下载文件名
    }
  },
  computed: {
    importUrl() {
      return baseUrl + this.importXlsUrl
    }
  },
  watch: {},
  created() {},
  mounted() {},
  methods: {
    handleClose(done) {
      if (this.$parent && this.$parent) {
        this.$parent.init()
      }
      done()
    },
    startImport() {
      console.log(this.fileList)
      this.loading = true
      this.$refs.upload.submit()
    },
    continueImport() {
      this.fileList = []
      this.dialogVisible = true
      this.dialogVisibleOk = false
    },

    /**
     * 文件上传前的钩子
     */
    beforeupload(file) {
      const isLt4M = file.size / 1024 / 1024 < 4
      if (!isLt4M) {
        this.$message.error('导入文件大小不能超过 4MB!')
        return false
      }
      console.log(file)
      return isLt4M
    },
    /**
     * 上传时的钩子
     */
    onprogress(event, file, fileList) {
      console.log(event, file, fileList)
    },
    /**
     *  文件状态改变时的钩子
     */
    onchange(file, fileList) {
      this.fileList = []
      this.fileList.push(file)
    },
    /**
     * 上传成功的钩子
     */
    onsuccess(response, file, fileList) {
      console.log(response, file, fileList)
      this.loading = false
      if (response.code === 200) {
        this.$message.success('上传成功')
        this.successList = response.data.success
        this.errorList = response.data.error
        this.dialogVisible = false
        this.dialogVisibleOk = true
      } else {
        this.$message.error(response.msg)
      }
    },
    onerror(err, file, fileList) {
      console.log(err, file, fileList)
      this.$message.error(err.msg)
      this.fileList = []
    },
    beforeRemove() {

    },
    handlePreview() {

    },
    handleRemove() {

    },
    /**
     * 超过最大限制时的钩子
     */
    handleExceed(files, fileList) {
      console.log(files, fileList)
      this.$message.error('超过最大导入限制个数')
    },

    downloadTemplate() {
      // const templateName = '人员导入模板.xlsx'
      downFile('/adminapi/common/downloadTemplate', { 'templateName': this.templateName }).then(res => {
        if (typeof window.navigator.msSaveBlob !== 'undefined') {
          window.navigator.msSaveBlob(new Blob([res.data]), this.templateName)
        } else {
          const url = window.URL.createObjectURL(new Blob([res.data]))
          const link = document.createElement('a')
          link.style.display = 'none'
          link.href = url
          link.setAttribute('download', this.templateName)
          document.body.appendChild(link)
          link.click()
          document.body.removeChild(link) // 下载完成移除元素
          window.URL.revokeObjectURL(url) // 释放掉blob对象
        }
        this.$notify({
          title: '导出成功',
          type: 'success',
          duration: 2500
        })
      })
    },

    // 导出失败
    downloadError() {
      import('@/vendor/Export2Excel').then(excel => {
        const tHeader = ['姓名', '年龄', '性别', '地区', '差点', '电话', '身份证号', '失败原因']
        const filterVal = ['name', 'age', 'gender', 'region', 'handicap', 'phone', 'idCard', 'errorMsg']
        const data = this.formatJson(filterVal, this.errorList)
        excel.export_json_to_excel({
          header: tHeader,
          data,
          filename: '失败数据'
        })
        this.downloadLoading = false
      })
    },
    // 数据转换
    formatJson(filterVal, jsonData) {
      return jsonData.map(v => filterVal.map(j => {
        return v[j]
      }))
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
</style>
