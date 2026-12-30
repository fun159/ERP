<template>
  <el-dialog :append-to-body="true" :visible.sync="testingDialog" :close-on-click-modal="false" title="检测原料" width="600px">
    <el-form ref="auditRefForm" :inline="true" :model="auditForm" label-width="120px">
      <el-form-item label="意见类型" prop="isAgreed">
        <el-radio v-model="auditForm.isAgreed" label="1" >通过</el-radio>
        <el-radio v-model="auditForm.isAgreed" label="0" >不通过</el-radio>
      </el-form-item>
      <el-form-item label="审核意见" prop="approvalComment">
        <el-input v-model="auditForm.approvalComment" maxlength="200" type="textarea" style="width: 400px"/>
      </el-form-item>
    </el-form>
    <div slot="footer">
      <el-button type="primary" @click="goTesting">提交</el-button>
      <el-button type="info" @click="testingDialog = false">取消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { checkMaterial } from '@/api/wms/purchaseOrder'
export default {
  name: 'Index',
  props: {
    sup_this: {
      type: Object,
      default: null
    }
  },
  data() {
    return {
      testingDialog: false, radio1: '1',
      auditForm: {
        id: '',
        isAgreed: '1',
        approvalComment: '',
        taskInstanceId: ''
      }
    }
  },
  methods: {
    goTesting() {
      const _that = this
      this.auditForm.taskInstanceId = this.sup_this.taskInstanceId
      checkMaterial(this.auditForm).then((res) => {
        this.testingDialog = false
        this.$mySuccessNotify('已检测')
        _that.sup_this.getInfo()
      }).catch(err => {
        console.log(err)
      })
    }
  }
}
</script>

<style scoped>

</style>
