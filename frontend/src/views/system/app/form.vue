<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看应用' :(isAdd ? '新增应用' : '编辑应用')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="应用名称" prop="name">
        <el-input v-model="form.name" :readonly="isReadOnly" placeholder="应用名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="应用编码" prop="appCode">
        <el-input v-model="form.appCode" :readonly="isReadOnly" placeholder="应用编码" maxlength="20" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="form.status" placeholder="请选择" >
          <el-option
            v-for="item in dict['enable_status']"
            :key="item.label"
            :label="item.label"
            :value="parseInt(item.value)"/>
        </el-select>
      </el-form-item>
      <el-form-item label="私钥" prop="secret">
        <el-input v-model="form.secret" :readonly="isReadOnly" style="width: 400px;" placeholder="私钥" maxlength="255" />
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="form.remark" :readonly="isReadOnly" type="textarea" style="width: 400px;" placeholder="备注" maxlength="50" show-word-limit />
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" size="small" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/sys/app'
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
          { required: true, message: '请输入应用名称', trigger: 'blur' }
        ],
        appCode: [
          { required: true, message: '请输入应用编码', trigger: 'blur' }
        ],
        secret: [
          { required: true, message: '请输入私钥', trigger: 'blur' }
        ]
      },

      form: {
        id: '',
        name: '',
        appCode: '',
        secret: '',
        status: 0,
        remark: '',
        updateTime: '',
        createUserName: '',
        updateUserName: ''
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
        appCode: '',
        secret: '',
        status: 0,
        remark: '',
        updateTime: '',
        createUserName: '',
        updateUserName: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
