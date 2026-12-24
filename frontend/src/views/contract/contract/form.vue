<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看合同' :(isAdd ? '新增合同' : '编辑合同')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="合同编号" prop="contractSn">
        <el-input v-model="form.contractSn" :readonly="isReadOnly" placeholder="合同编号" maxlength="20" />
      </el-form-item>
      <el-form-item label="合同名称" prop="name">
        <el-input v-model="form.name" :readonly="isReadOnly" placeholder="合同名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="合同类别" prop="type">
        <el-select v-model="form.type" placeholder="请选择" >
          <el-option
            v-for="item in dict['contract_type']"
            :key="item.label"
            :label="item.label"
            :value="parseInt(item.value)"/>
        </el-select>
      </el-form-item>
      <el-form-item label="合同总金额" prop="totalAmount">
        <el-input v-model="form.totalAmount" :readonly="isReadOnly" placeholder="合同总金额" maxlength="20" />
      </el-form-item>
      <el-form-item label="已收款金额" prop="payedAmount">
        <el-input v-model="form.payedAmount" :readonly="isReadOnly" placeholder="已收款金额" maxlength="20" />
      </el-form-item>
      <el-form-item label="负责部门id" prop="deptId">
        <el-input v-model="form.deptId" :readonly="isReadOnly" placeholder="负责部门id" maxlength="20" />
      </el-form-item>
      <el-form-item label="负责部门名称" prop="deptName">
        <el-input v-model="form.deptName" :readonly="isReadOnly" placeholder="负责部门名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="负责人id" prop="userId">
        <el-input v-model="form.userId" :readonly="isReadOnly" placeholder="负责人id" maxlength="20" />
      </el-form-item>
      <el-form-item label="合同甲方" prop="partya">
        <el-input v-model="form.partya" :readonly="isReadOnly" placeholder="合同甲方" maxlength="20" />
      </el-form-item>
      <el-form-item label="合同乙方" prop="partyb">
        <el-input v-model="form.partyb" :readonly="isReadOnly" placeholder="合同乙方" maxlength="20" />
      </el-form-item>
      <el-form-item label="甲方负责人" prop="partyaManager">
        <el-input v-model="form.partyaManager" :readonly="isReadOnly" placeholder="甲方负责人" maxlength="20" />
      </el-form-item>
      <el-form-item label="甲方联系电话" prop="partyaPhone">
        <el-input v-model="form.partyaPhone" :readonly="isReadOnly" placeholder="甲方联系电话" maxlength="20" />
      </el-form-item>
      <el-form-item label="乙方负责人" prop="partybManager">
        <el-input v-model="form.partybManager" :readonly="isReadOnly" placeholder="乙方负责人" maxlength="20" />
      </el-form-item>
      <el-form-item label="乙方联系电话" prop="partybPhome">
        <el-input v-model="form.partybPhome" :readonly="isReadOnly" placeholder="乙方联系电话" maxlength="20" />
      </el-form-item>
      <el-form-item label="收款期限" prop="receiveDeadline">
        <el-input v-model="form.receiveDeadline" :readonly="isReadOnly" placeholder="收款期限" maxlength="20" />
      </el-form-item>
      <el-form-item label="签定时间" prop="signTime">
        <el-date-picker
          v-model="form.signTime"
          :readonly="isReadOnly"
          type="date"
          placeholder="签定时间"
          format="yyyy-MM-dd"
          value-format="yyyy-MM-dd HH:mm:ss"
          style="width: 185px;"/>
      </el-form-item>
      <el-form-item label="合同内容" prop="contractContent">
        <el-input v-model="form.contractContent" :readonly="isReadOnly" placeholder="合同内容" maxlength="20" />
      </el-form-item>
      <el-form-item label="联系电话" prop="phone">
        <el-input v-model="form.phone" :readonly="isReadOnly" placeholder="联系电话" maxlength="20" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <span>
          <el-radio key="0" v-model="form.status" :readonly="isReadOnly" :label="0">草稿</el-radio>
          <el-radio key="1" v-model="form.status" :readonly="isReadOnly" :label="1">正式</el-radio>
        </span>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" size="small" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/contract/contract'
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
        contractSn: [
          { required: true, message: '请输入合同编号', trigger: 'blur' }
        ],
        name: [
          { required: true, message: '请输入合同名称', trigger: 'blur' }
        ],
        type: [
          { required: true, message: '请输入合同类别', trigger: 'blur' }
        ],
        totalAmount: [
          { required: true, message: '请输入合同总金额', trigger: 'blur' }
        ],
        userId: [
          { required: true, message: '请输入负责人id', trigger: 'blur' }
        ],
        partya: [
          { required: true, message: '请输入合同甲方', trigger: 'blur' }
        ],
        partyb: [
          { required: true, message: '请输入合同乙方', trigger: 'blur' }
        ],
        signTime: [
          { required: true, message: '请输入签定时间', trigger: 'blur' }
        ],
        status: [
          { required: true, message: '请输入状态', trigger: 'blur' }
        ]
      },

      form: {
        id: '',
        contractSn: '',
        name: '',
        type: '',
        totalAmount: '',
        payedAmount: '',
        shouldPayAmount: '',
        deptId: '',
        deptName: '',
        userId: '',
        userName: '',
        partya: '',
        partyb: '',
        partyaManager: '',
        partyaPhone: '',
        partybManager: '',
        partybPhome: '',
        receiveDeadline: '',
        signTime: '',
        contractContent: '',
        phone: '',
        status: 0,
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: '',
        deptId2: ''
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
        contractSn: '',
        name: '',
        type: '',
        totalAmount: '',
        payedAmount: '',
        shouldPayAmount: '',
        deptId: '',
        deptName: '',
        userId: '',
        userName: '',
        partya: '',
        partyb: '',
        partyaManager: '',
        partyaPhone: '',
        partybManager: '',
        partybPhome: '',
        receiveDeadline: '',
        signTime: '',
        contractContent: '',
        phone: '',
        status: 0,
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: '',
        deptId2: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
