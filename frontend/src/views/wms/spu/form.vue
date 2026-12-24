<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看spu' :(isAdd ? '新增spu' : '编辑spu')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="名称" prop="name">
        <el-input v-model="form.name" :readonly="isReadOnly" placeholder="名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="单位" prop="goodsUnit">
        <el-input v-model="form.goodsUnit" :readonly="isReadOnly" placeholder="单位" maxlength="20" />
      </el-form-item>
      <el-form-item label="类目_id" prop="categoryId">
        <el-input v-model="form.categoryId" :readonly="isReadOnly" placeholder="类目_id" maxlength="20" />
      </el-form-item>
      <el-form-item label="类目" prop="categoryName">
        <el-input v-model="form.categoryName" :readonly="isReadOnly" placeholder="类目" maxlength="20" />
      </el-form-item>
      <el-form-item label="品牌id" prop="brandId">
        <el-input v-model="form.brandId" :readonly="isReadOnly" placeholder="品牌id" maxlength="20" />
      </el-form-item>
      <el-form-item label="品牌名称" prop="brandName">
        <el-input v-model="form.brandName" :readonly="isReadOnly" placeholder="品牌名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="货号" prop="goodsSn">
        <el-input v-model="form.goodsSn" :readonly="isReadOnly" placeholder="货号" maxlength="20" />
      </el-form-item>
      <el-form-item label="型号" prop="model">
        <el-input v-model="form.model" :readonly="isReadOnly" placeholder="型号" maxlength="20" />
      </el-form-item>
      <el-form-item label="渠道" prop="channel">
        <el-input v-model="form.channel" :readonly="isReadOnly" placeholder="渠道" maxlength="20" />
      </el-form-item>
      <el-form-item label="图片" prop="imgUrl">
        <el-input v-model="form.imgUrl" :readonly="isReadOnly" placeholder="图片" maxlength="20" />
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
import { add, edit } from '@/api/wms/spu'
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
        name: [
          { required: true, message: '请输入名称', trigger: 'blur' }
        ]
      },

      form: {
        id: '',
        name: '',
        goodsUnit: '',
        categoryId: '',
        categoryName: '',
        brandId: '',
        brandName: '',
        goodsSn: '',
        model: '',
        channel: '',
        imgUrl: '',
        remark: '',
        isDeleted: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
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
        goodsUnit: '',
        categoryId: '',
        categoryName: '',
        brandId: '',
        brandName: '',
        goodsSn: '',
        model: '',
        channel: '',
        imgUrl: '',
        remark: '',
        isDeleted: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: '',
        deptId: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
