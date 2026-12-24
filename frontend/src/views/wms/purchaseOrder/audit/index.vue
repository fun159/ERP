<template>
  <el-dialog :append-to-body="true" :visible.sync="auditDialog" :close-on-click-modal="false" title="审核" width="600px">
    <el-form ref="auditRefForm" :inline="true" :model="auditForm" label-width="120px">
      <el-form-item label="意见类型" prop="isAgreed">
        <el-radio v-model="auditForm.isAgreed" label="1" >通过</el-radio>
        <el-radio v-if="!purchaseApproval" v-model="auditForm.isAgreed" label="0" >不通过</el-radio>
      </el-form-item>
      <el-form-item label="审核意见" prop="approvalComment">
        <el-input v-model="auditForm.approvalComment" maxlength="200" type="textarea" style="width: 400px"/>
      </el-form-item>
    </el-form>
    <div slot="footer">
      <el-button :loading="submitting" type="primary" @click="goAudit">提交</el-button>
      <el-button type="info" @click="auditDialog = false">取消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { audit, approvePurchaseOrder } from '@/api/wms/purchaseOrder'
export default {
  name: 'Index',
  props: {
    purchaseApproval: {
      type: Boolean,
      default: false
    },
    sup_this: {
      type: Object,
      default: null
    }
  },
  data() {
    return {
      auditDialog: false, radio1: '1', submitting: false,
      auditForm: {
        id: '',
        isAgreed: '1',
        approvalComment: '',
        taskInstanceId: ''
      }
    }
  },
  methods: {
    goAudit() {
      if (this.submitting) return
      if (this.purchaseApproval && !this.auditForm.approvalComment.trim()) {
        this.$myErrorNotify('请输入审核意见')
        return
      }
      this.auditForm.taskInstanceId = this.sup_this.taskInstanceId
      this.submitting = true
      const request = this.purchaseApproval ? approvePurchaseOrder : audit
      request(this.auditForm).then(() => {
        this.auditDialog = false
        this.$mySuccessNotify('审核成功')
        this.sup_this.getInfo()
      }).catch(error => {
        this.$myErrorNotify(error.message || '审核失败')
      }).finally(() => {
        this.submitting = false
      })
    }
  }
}
</script>

<style scoped>

</style>
