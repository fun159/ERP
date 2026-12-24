<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="'修改库存数量'" center width="400px" @close="cancel">
    <el-form ref="editStockform" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="库存数量" prop="stock">
        <el-input v-model="form.stock" placeholder="库存数量" maxlength="20" controls-position="right" style="width: 185px;"/>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { editStock } from '@/api/wms/stockpile'
import { checkNumPot2 } from '@/utils/rules.js'
export default {
  props: {
    isReadOnly: {
      type: Boolean,
      default: false
    },
    sup_this: {
      type: Object,
      default: null
    }},

  data() {
    return {
      loading: false, dialog: false,
      rules: {
        stock: [
          { required: true, message: '请输入库存数量', trigger: 'blur' },
          { required: true, validator: checkNumPot2, trigger: 'change' }
        ]
      },

      form: {
        id: '',
        stock: ''
      }
    }
  },
  methods: {
    cancel() {
      this.resetForm()
    },
    doSubmit() {
      this.$refs['editStockform'].validate((valid) => {
        if (valid) {
          this.loading = true
          this.doEdit()
        } else {
          return false
        }
      })
    },
    doEdit() {
      editStock(this.form).then(res => {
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
      this.$refs['editStockform'].resetFields()
      this.form = {
        id: '',
        stock: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
