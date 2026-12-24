<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看租金管理' :(isAdd ? '新增租金管理' : '编辑租金管理')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="合同id" prop="contractId">
        <el-input-number v-model="form.contractId" :readonly="isReadOnly" :min="1" :max="99999" label="合同id" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="合同名称" prop="contractName">
        <el-input v-model="form.contractName" :readonly="isReadOnly" placeholder="合同名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="年份" prop="year">
        <el-input-number v-model="form.year" :readonly="isReadOnly" :min="1" :max="99999" label="年份" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="月份" prop="month">
        <el-input-number v-model="form.month" :readonly="isReadOnly" :min="1" :max="99999" label="月份" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="名称" prop="name">
        <el-input v-model="form.name" :readonly="isReadOnly" placeholder="名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="租金" prop="rentAmount">
        <el-input v-model="form.rentAmount" :readonly="isReadOnly" placeholder="租金" maxlength="20" />
      </el-form-item>
      <el-form-item label="水费" prop="warterFee">
        <el-input v-model="form.warterFee" :readonly="isReadOnly" placeholder="水费" maxlength="20" />
      </el-form-item>
      <el-form-item label="电费" prop="electricityFee">
        <el-input v-model="form.electricityFee" :readonly="isReadOnly" placeholder="电费" maxlength="20" />
      </el-form-item>
      <el-form-item label="热水费" prop="hotWaterFee">
        <el-input :readonly="isReadOnly" v-model="form.hotWaterFee" placeholder="热水费" maxlength="20"/>
      </el-form-item>
      <el-form-item label="税金" prop="taxFee">
        <el-input :readonly="isReadOnly" v-model="form.taxFee" placeholder="税金" maxlength="20"/>
      </el-form-item>
      <el-form-item label="物业管理费" prop="managerFee">
        <el-input :readonly="isReadOnly" v-model="form.managerFee" placeholder="物业管理费" maxlength="20"/>
      </el-form-item>
      <el-form-item label="缴费日期" prop="payTime">
        <el-date-picker
          v-model="form.payTime"
          :readonly="isReadOnly"
          type="date"
          placeholder="缴费日期"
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
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" size="small" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import globalRules from '@/utils/rules'
import { add, edit } from '@/api/contract/contractRent'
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
        contractId: [
          { required: true, message: '请输入合同id', trigger: 'blur' }
        ],
        contractName: [
          { required: true, message: '请输入合同名称', trigger: 'blur' }
        ],
        year: [
          { required: true, message: '请输入年份', trigger: 'blur' }
        ],
        month: [
          { required: true, message: '请输入月份', trigger: 'blur' }
        ],
        name: [
          { required: true, message: '请输入名称', trigger: 'blur' }
        ],
        rentAmount: [
          { required: true, message: '请输入租金', trigger: 'blur' },
          globalRules.numPot2[0]
        ],
        warterFee: globalRules.numPot2,
        electricityFee: globalRules.numPot2,
        payTime: [
          { required: true, message: '请输入缴费日期', trigger: 'blur' }
        ]
      },

      form: {
        id: '',
        contractId: '',
        contractName: '',
        year: '',
        month: '',
        name: '',
        rentAmount: '',
        warterFee: '',
        electricityFee: '',
        taxFee: '',
        hotWaterFee: '',
        managerFee: '',
        payTime: '',
        remark: '',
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
    keyupEvent(e, input) {
      if (e.target.value !== '' && e.key === '.' && e.target.value.indexOf('.') === -1) {
        // 兼容火狐，数字输入框输入点 value 值自动隐藏‘.’，再进行正则会丢失‘.’
        return
      }
      e.target.value = e.target.value.match(/^\d*(\.?\d{0,2})/g)[0]
    },
    doSubmit() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.loading = true
          if (!this.form.id) {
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
        contractName: '',
        year: '',
        month: '',
        name: '',
        rentAmount: '',
        warterFee: '',
        electricityFee: '',
        payTime: '',
        remark: '',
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
