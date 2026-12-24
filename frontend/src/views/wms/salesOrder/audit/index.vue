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
      <el-button type="primary" @click="submit">提交</el-button>
      <el-button type="info" @click="dialog = false">取消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { audit } from '@/api/wms/salesOrder'
import { salesManagerAudit } from '@/api/wms/salesOrder'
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
      dialog: false, radio1: '1',
      auditForm: {
        id: '',
        isAgreed: '1',
        approvalComment: ''
      }
    }
  },
  methods: {
    goAudit() {
      audit(this.auditForm).then(res => {
        this.$mySuccessNotify('审核成功')
        this.spu_this.getInfo()
        this.dialog = false
      }).catch(err => {
        this.$myErrorNotify('审核失败')
      })
    },
    goManagerAudit() {
      salesManagerAudit(this.auditForm).then(res => {
        this.$mySuccessNotify('审核成功')
        this.spu_this.getInfo()
        this.dialog = false
      }).catch(err => {
        this.$myErrorNotify('审核失败')
      })
    },
    submit() {
      if (this.spu_this.form.status === 10) {
        this.goManagerAudit()
      } else if (this.spu_this.form.status === 11) {
        this.goAudit()
      }
    }
  }
}
</script>

<style scoped>

</style>
