<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看供应商' :(isAdd ? '新增供应商' : '编辑供应商')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="公司名称" prop="name">
        <el-input v-model="form.name" :readonly="isReadOnly" placeholder="名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="联络人" prop="contactPeople">
        <el-input v-model="form.contactPeople" :readonly="isReadOnly" placeholder="联络者" maxlength="20" />
      </el-form-item>
      <el-form-item label="电话" prop="phone">
        <el-input v-model="form.phone" :readonly="isReadOnly" placeholder="电话" maxlength="20" />
      </el-form-item>
      <el-form-item label="微信" prop="weixin">
        <el-input v-model="form.weixin" :readonly="isReadOnly" placeholder="微信" maxlength="20" />
      </el-form-item>
      <el-form-item label="邮箱" prop="email">
        <el-input v-model="form.email" :readonly="isReadOnly" placeholder="邮箱" maxlength="20" />
      </el-form-item>
      <el-form-item label="排序" prop="sortBy">
        <el-input-number v-model="form.sortBy" :readonly="isReadOnly" :min="1" :max="99999" label="排序" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <!--      <el-form-item label="是否启用" prop="sortBy">-->
      <!--        <el-switch v-model="form.status" :active-value="1" :inactive-value="0" active-color="#13ce66" inactive-color="#ff4949"/>-->
      <!--      </el-form-item>-->
      <el-form-item label="数期(日)" prop="periodMonths">
        <el-input v-model="form.periodMonths" :readonly="isReadOnly" placeholder="数期" maxlength="20" />
      </el-form-item>
      <br>
      <el-form-item v-if="isReadOnly" label="创建者" prop="createUserName">
        <el-input v-model="form.createUserName" :readonly="isReadOnly" placeholder="创建人" maxlength="20" />
      </el-form-item>
      <el-form-item v-if="isReadOnly" label="创建时间" prop="createTime">
        <el-input v-model="form.createTime" :readonly="isReadOnly" placeholder="创建时间" maxlength="20" />
      </el-form-item>
      <el-form-item v-if="isReadOnly" label="更新者" prop="updateUserName">
        <el-input v-model="form.updateUserName" :readonly="isReadOnly" placeholder="更新人" maxlength="20" />
      </el-form-item>
      <el-form-item v-if="isReadOnly" label="更新时间" prop="updateTime">
        <el-input v-model="form.updateTime" :readonly="isReadOnly" placeholder="更新时间" maxlength="20" />
      </el-form-item>
      <el-form-item label="网址" prop="website">
        <el-input v-model="form.website" :readonly="isReadOnly" type="textarea" placeholder="网址" maxlength="120" style="width: 470px"/>
      </el-form-item>
      <el-form-item label="地址" prop="address" >
        <el-input v-model="form.address" :readonly="isReadOnly" type="textarea" placeholder="地址" maxlength="120" style="width: 470px"/>
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="form.remark" :readonly="isReadOnly" type="textarea" placeholder="备注" maxlength="120" style="width: 470px"/>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/maindata/supplier'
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
          { required: true, message: '请输入公司名称', trigger: 'blur' }
        ],
        contactPeople: [
          { required: true, message: '请输入联系人', trigger: 'blur' }
        ],
        phone: [
          { required: true, message: '请输入电话', trigger: 'blur' }
        ]
      },

      form: {
        id: '',
        name: '',
        contactPeople: '',
        phone: '',
        weixin: '',
        email: '',
        website: '',
        address: '',
        status: 1,
        remark: '',
        sortBy: 99,
        isDeleted: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: '',
        deptId: '',
        periodMonths: ''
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
        contactPeople: '',
        phone: '',
        weixin: '',
        email: '',
        website: '',
        address: '',
        status: 0,
        remark: '',
        sortBy: 99,
        isDeleted: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: '',
        deptId: '',
        periodMonths: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
