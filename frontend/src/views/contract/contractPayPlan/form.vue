<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看合同结算计划' :(isAdd ? '新增合同结算计划' : '编辑合同结算计划')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="合同id" prop="contractId">
        <el-input v-model="form.contractId" :readonly="isReadOnly" placeholder="合同id" maxlength="20" />
      </el-form-item>
      <el-form-item label="合同编号" prop="contractSn">
        <el-input v-model="form.contractSn" :readonly="isReadOnly" placeholder="合同编号" maxlength="20" />
      </el-form-item>
      <el-form-item label="计划名称" prop="name">
        <el-input v-model="form.name" :readonly="isReadOnly" placeholder="计划名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="结算比例" prop="settlementRate">
        <el-input v-model="form.settlementRate" :readonly="isReadOnly" placeholder="结算比例" maxlength="20" />
      </el-form-item>
      <el-form-item label="结算金额" prop="settlementAmount">
        <el-input v-model="form.settlementAmount" :readonly="isReadOnly" placeholder="结算金额" maxlength="20" />
      </el-form-item>
      <el-form-item label="收付方式" prop="payType">
        <el-select v-model="form.payType" placeholder="请选择" >
          <el-option
            v-for="item in dict['pay_or_receive']"
            :key="item.label"
            :label="item.label"
            :value="parseInt(item.value)"/>
        </el-select>
      </el-form-item>
      <el-form-item label="结算日期" prop="settlementTime">
        <el-date-picker
          v-model="form.settlementTime"
          :readonly="isReadOnly"
          type="date"
          placeholder="结算日期"
          format="yyyy-MM-dd"
          value-format="yyyy-MM-dd HH:mm:ss"
          style="width: 185px;"/>
      </el-form-item>
      <el-form-item label="结算方式" prop="settlementType">
        <el-select v-model="form.settlementType" placeholder="请选择" >
          <el-option
            v-for="item in dict['payment_type']"
            :key="item.label"
            :label="item.label"
            :value="parseInt(item.value)"/>
        </el-select>
      </el-form-item>
      <el-form-item label="排序" prop="sortBy">
        <el-input-number v-model="form.sortBy" :readonly="isReadOnly" :min="1" :max="99999" label="排序" controls-position="right" style="width: 185px;" />
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" size="small" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/contract/contractPayPlan'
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
        name: [
          { required: true, message: '请输入计划名称', trigger: 'blur' }
        ],
        payType: [
          { required: true, message: '请输入收付方式', trigger: 'blur' }
        ],
        sortBy: [
          { required: true, message: '请输入排序', trigger: 'blur' }
        ]
      },

      form: {
        id: '',
        contractId: '',
        contractSn: '',
        name: '',
        settlementRate: '',
        settlementAmount: '',
        payType: '',
        settlementTime: '',
        settlementType: '',
        sortBy: 99,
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
        name: '',
        settlementRate: '',
        settlementAmount: '',
        payType: '',
        settlementTime: '',
        settlementType: '',
        sortBy: 99,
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
