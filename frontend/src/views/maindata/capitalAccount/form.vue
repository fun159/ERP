<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看资金账户' :(isAdd ? '新增资金账户' : '编辑资金账户')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="账户名称" prop="name">
        <el-input v-model="form.name" :readonly="isReadOnly" placeholder="名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="账户余额" prop="balance">
        <el-input v-model="form.balance" :readonly="isReadOnly" placeholder="余额" maxlength="20" />
      </el-form-item>
      <el-form-item label="账户类型" prop="type" style="width: 280px;">
        <el-select v-model="form.type" placeholder="请选择" style="width: 185px">
          <el-option
            v-for="item in dict['capital_account_type']"
            :key="item.label"
            :label="item.label"
            :value="parseInt(item.value)"/>
        </el-select>
      </el-form-item>
      <el-form-item label="期初余额" prop="initalBalance">
        <el-input v-model="form.initalBalance" :readonly="isReadOnly" placeholder="期初余额" maxlength="20" />
      </el-form-item>
      <el-form-item label="银行卡号" prop="cardNo">
        <el-input v-model="form.cardNo" :readonly="isReadOnly" placeholder="银行卡号" maxlength="20" />
      </el-form-item>
      <el-form-item label="开户名称" prop="cardName">
        <el-input v-model="form.cardName" :readonly="isReadOnly" placeholder="开户名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="开户行" prop="cardBank">
        <el-input v-model="form.cardBank" :readonly="isReadOnly" placeholder="开户行" maxlength="20" />
      </el-form-item>
      <el-form-item label="币种" prop="currencyTypeId" style="width: 280px;">
        <el-select v-model="form.currencyTypeId" placeholder="请选择" style="width: 185px">
          <el-option
            v-for="item in currencyTypeList"
            :key="item.id"
            :label="item.name"
            :value="parseInt(item.id)"/>
        </el-select>
      </el-form-item>
      <el-form-item label="排序" prop="sortBy">
        <el-input-number v-model="form.sortBy" :readonly="isReadOnly" :min="1" :max="99999" label="排序" controls-position="right" style="width: 185px;" />
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/maindata/capitalAccount'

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
    },
    currencyTypeList: {
      type: Array,
      required: true
    }
  },

  data() {
    return {
      loading: false, dialog: false,
      rules: {
        name: [
          { required: true, message: '请输入账户名称', trigger: 'blur' }
        ],
        balance: [
          { required: true, message: '请输入账户余额', trigger: 'blur' }
        ],
        type: [
          { required: true, message: '请选择账户类型', trigger: 'change' }
        ]
      },

      form: {
        id: '',
        name: '',
        balance: '',
        type: '',
        initalBalance: '',
        cardNo: '',
        cardName: '',
        cardBank: '',
        sortBy: 99,
        isDeleted: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        currencyTypeId: '',
        createUserName: '',
        updateUserName: '',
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
        name: '',
        balance: '',
        type: '',
        initalBalance: '',
        cardNo: '',
        cardName: '',
        cardBank: '',
        sortBy: 99,
        isDeleted: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        currencyTypeId: '',
        tenantId: '',
        deptId: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
