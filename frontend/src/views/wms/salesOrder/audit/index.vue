<template>
  <el-dialog :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" title="审核" width="600px">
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
      <el-button :loading="submitting" type="primary" @click="submit">提交</el-button>
      <el-button type="info" @click="dialog = false">取消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { audit, salesManagerAudit } from '@/api/wms/salesOrder'
export default {
  name: 'Index',
  props: {
    spu_this: {
      type: Object,
      default: null
    }
  },
  data() {
    return {
      dialog: false, submitting: false,
      auditForm: {
        id: '',
        isAgreed: '1',
        approvalComment: ''
      }
    }
  },
  methods: {
    open(id) {
      this.auditForm = { id, isAgreed: '1', approvalComment: '' }
      this.dialog = true
    },
    submit() {
      const status = this.spu_this.form.status
      if (this.submitting || ![10, 11].includes(status)) return
      const submitAudit = status === 10 ? salesManagerAudit : audit
      this.submitting = true
      submitAudit(this.auditForm).then(() => {
        this.$mySuccessNotify('审核成功')
        this.spu_this.getInfo()
        this.dialog = false
      }).catch(() => {
        // 错误提示由请求拦截器处理。
      }).finally(() => {
        this.submitting = false
      })
    }
  }
}
</script>

<style scoped>

</style>
