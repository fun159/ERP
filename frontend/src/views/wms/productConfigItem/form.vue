<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看产品配方明细' :(isAdd ? '新增产品配方明细' : '编辑产品配方明细')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="配置id" prop="configId">
        <el-input v-model="form.configId" :readonly="isReadOnly" placeholder="配置id" maxlength="20" />
      </el-form-item>
      <el-form-item label="原材料id" prop="spuId">
        <el-input v-model="form.spuId" :readonly="isReadOnly" placeholder="原材料id" maxlength="20" />
      </el-form-item>
      <el-form-item label="sku_sn" prop="skuSn">
        <el-input v-model="form.skuSn" :readonly="isReadOnly" placeholder="sku_sn" maxlength="20" />
      </el-form-item>
      <el-form-item label="规格" prop="specification">
        <el-input v-model="form.specification" :readonly="isReadOnly" placeholder="规格" maxlength="20" />
      </el-form-item>
      <el-form-item label="单位" prop="goodsUnit">
        <el-input v-model="form.goodsUnit" :readonly="isReadOnly" placeholder="单位" maxlength="20" />
      </el-form-item>
      <el-form-item label="数量" prop="quantity">
        <el-input v-model="form.quantity" :readonly="isReadOnly" placeholder="数量" maxlength="20" />
      </el-form-item>
      <el-form-item label="工艺" prop="technology">
        <el-input v-model="form.technology" :readonly="isReadOnly" placeholder="工艺" maxlength="20" />
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" size="small" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/wms/productConfigItem'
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
      },

      form: {
        id: '',
        configId: '',
        spuId: '',
        skuSn: '',
        specification: '',
        goodsUnit: '',
        quantity: '',
        technology: '',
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
        configId: '',
        spuId: '',
        skuSn: '',
        specification: '',
        goodsUnit: '',
        quantity: '',
        technology: '',
        tenantId: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
