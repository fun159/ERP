<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看合同收款' :(isAdd ? '新增合同收款' : '编辑合同收款')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="合同id" prop="contractId">
        <el-input v-model="form.contractId" :readonly="isReadOnly" placeholder="合同id" maxlength="20" />
      </el-form-item>
      <el-form-item label="合同编号" prop="contractSn">
        <el-input v-model="form.contractSn" :readonly="isReadOnly" placeholder="合同编号" maxlength="20" />
      </el-form-item>
      <el-form-item label="本次收款金额" prop="receiveAmount">
        <el-input v-model="form.receiveAmount" :readonly="isReadOnly" placeholder="本次收款金额" maxlength="20" />
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" size="small" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/contract/contractReceipt'
export default {
  props: {
    isReadOnly: {
      type: Boolean,
      default: false
    },
    isAdd: {
      type: Boolean,
      required: true
    },
    sup_this: {
      type: Object,
      default: null
    }},

  data() {
    return {
      loading: false, dialog: false,
      rules: {
        contractSn: [
          { required: true, message: '请输入合同编号', trigger: 'blur' }
        ],
        receiveAmount: [
          { required: true, message: '请输入本次收款金额', trigger: 'blur' }
        ]
      },

      form: {
        id: '',
        contractId: '',
        contractSn: '',
        receiveAmount: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: ''
      }
    }
  },
  methods: {
    cancel() {
      this.resetForm()
    },
    doSubmit() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.loading = true
          if (this.isAdd) {
            this.doAdd()
          } else this.doEdit()
        } else {
          return false
        }
      })
    },
    doAdd() {
      add(this.form).then(res => {
        this.resetForm()
        this.$mySuccessNotify('添加成功')
        this.loading = false
        this.$parent.init()
      }).catch(err => {
        this.loading = false
        this.$myErrorNotify(err.message || '添加失败')
      })
    },
    doEdit() {
      edit(this.form).then(res => {
        this.resetForm()
        this.$mySuccessNotify('修改成功')
        this.loading = false
        this.$parent.init()
      }).catch(err => {
        this.loading = false
        this.$myErrorNotify(err.message || '修改失败')
      })
    },
    resetForm() {
      this.dialog = false
      this.$refs['form'].resetFields()
      this.form = {
        id: '',
        contractId: '',
        contractSn: '',
        receiveAmount: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
