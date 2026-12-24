<template>
  <el-dialog
    v-dialogDrag
    :append-to-body="true"
    :visible.sync="dialog"
    :close-on-click-modal="false"
    :title="isReadOnly ? '查看行业' :(isAdd ? '新增行业' : '编辑行业')"
    width="884px"
    @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="名称" prop="name">
        <el-input v-model="form.name" :readonly="isReadOnly" placeholder="名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="排序" prop="sortBy">
        <el-input-number v-model="form.sortBy" :readonly="isReadOnly" :min="1" :max="99999" label="排序" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="ico图片" prop="ico" style="width: 255px;">
        <SingleImageUpload
          :img.sync="form.ico"
          :style-object="{width:'110px',height:'110px'}"/>
      </el-form-item>
      <el-form-item label="备注" prop="remark" style="margin-top: -75px">
        <el-input v-model="form.remark" :readonly="isReadOnly" type="textarea" placeholder="备注" maxlength="20" style="width: 480px;"/>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/sys/industry'
import SingleImageUpload from '@/components/Upload/SingleImageUpload'
export default {
  components: { SingleImageUpload },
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
        name: [
          { required: true, message: '请输入名称', trigger: 'blur' }
        ],
        sortBy: [
          { required: true, message: '请输入排序', trigger: 'blur' }
        ]
      },

      form: {
        id: '',
        name: '',
        ico: '',
        remark: '',
        sortBy: 99,
        isDeleted: '',
        firstPinyin: '',
        fullPinyin: '',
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
        ico: '',
        remark: '',
        sortBy: 99,
        isDeleted: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: ''
      }
    }
  }
}
</script>

<style scoped>
  .el-form-item /deep/ .el-upload--picture-card {
    width:110px;
    height: 110px;
  }
  .el-form-item /deep/ .el-upload {
    width: 110px;
    height: 110px;
    line-height: 110px;
  }
  .el-form-item /deep/ .avatar {
    width: 110px;
    height: 110px;
    display: block;
  }
</style>
