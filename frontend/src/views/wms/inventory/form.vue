<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看盘点' :(isAdd ? '新增盘点' : '编辑盘点')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="盘点号" prop="inventorySn">
        <el-input v-model="form.inventorySn" :readonly="isReadOnly" placeholder="盘点号" maxlength="20" />
      </el-form-item>
      <el-form-item label="所在仓库" prop="storehouseId">
        <el-input-number v-model="form.storehouseId" :readonly="isReadOnly" :min="1" :max="99999" label="所在仓库" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="仓库名称" prop="storehouseName">
        <el-input v-model="form.storehouseName" :readonly="isReadOnly" placeholder="仓库名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="盘点状态" prop="status">
        <el-select v-model="form.status" placeholder="请选择" >
          <el-option
            v-for="item in dict['inventory_status']"
            :key="item.label"
            :label="item.label"
            :value="parseInt(item.value)"/>
        </el-select>
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="form.remark" :readonly="isReadOnly" placeholder="备注" maxlength="20" />
      </el-form-item>
      <el-form-item label="创建者" prop="createby">
        <el-input v-model="form.createby" :readonly="isReadOnly" placeholder="创建者" maxlength="20" />
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" size="small" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/wms/inventory'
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
      },

      form: {
        id: '',
        inventorySn: '',
        storehouseId: '',
        storehouseName: '',
        status: 0,
        remark: '',
        createby: '',
        createdate: '',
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
        inventorySn: '',
        storehouseId: '',
        storehouseName: '',
        status: 0,
        remark: '',
        createby: '',
        createdate: '',
        tenantId: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
