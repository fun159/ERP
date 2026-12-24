<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看资金变更日志' :(isAdd ? '新增资金变更日志' : '编辑资金变更日志')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="账户id" prop="accountId">
        <el-input v-model="form.accountId" :readonly="isReadOnly" placeholder="账户id" maxlength="20" />
      </el-form-item>
      <el-form-item label="账户名称" prop="accountName">
        <el-input v-model="form.accountName" :readonly="isReadOnly" placeholder="账户名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="账户类型" prop="accountType">
        <el-select v-model="form.accountType" placeholder="请选择" >
          <el-option
            v-for="item in dict['capital_account_type']"
            :key="item.label"
            :label="item.label"
            :value="parseInt(item.value)"/>
        </el-select>
      </el-form-item>
      <el-form-item label="变更金额" prop="changeAmount">
        <el-input v-model="form.changeAmount" :readonly="isReadOnly" placeholder="变更金额" maxlength="20" />
      </el-form-item>
      <el-form-item label="变更后余额" prop="balance">
        <el-input v-model="form.balance" :readonly="isReadOnly" placeholder="变更后余额" maxlength="20" />
      </el-form-item>
      <el-form-item label="增加_减少" prop="operateType">
        <el-select v-model="form.operateType" placeholder="请选择" >
          <el-option
            v-for="item in dict['add_sub']"
            :key="item.label"
            :label="item.label"
            :value="parseInt(item.value)"/>
        </el-select>
      </el-form-item>
      <el-form-item label="操作时间" prop="operateTime">
        <el-date-picker
          v-model="form.operateTime"
          :readonly="isReadOnly"
          type="date"
          placeholder="操作时间"
          format="yyyy-MM-dd"
          value-format="yyyy-MM-dd HH:mm:ss"
          style="width: 185px;"/>
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="form.remark" :readonly="isReadOnly" placeholder="备注" maxlength="20" />
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/maindata/capitalAccountLog'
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
    },
    dict: {
      type: Object,
      required: true
    }
  },

  data() {
    return {
      loading: false, dialog: false,
      rules: {
      },

      form: {
        id: '',
        accountId: '',
        accountName: '',
        accountType: '',
        changeAmount: '',
        balance: '',
        operateType: '',
        operateTime: '',
        relateId: '',
        remark: '',
        tenantId: '',
        deptId: ''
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
        accountId: '',
        accountName: '',
        accountType: '',
        changeAmount: '',
        balance: '',
        operateType: '',
        operateTime: '',
        relateId: '',
        remark: '',
        tenantId: '',
        deptId: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
