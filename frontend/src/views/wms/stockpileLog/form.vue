<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看库存变更日志' :(isAdd ? '新增库存变更日志' : '编辑库存变更日志')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="仓库名称" prop="storehouseName">
        <el-input v-model="form.storehouseName" :readonly="isReadOnly" placeholder="仓库名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="货号" prop="goodsSn">
        <el-input v-model="form.goodsSn" :readonly="isReadOnly" placeholder="货号" maxlength="20" />
      </el-form-item>
      <el-form-item label="商品名称" prop="goodsName">
        <el-input v-model="form.goodsName" :readonly="isReadOnly" placeholder="商品名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="批次号" prop="batchSn">
        <el-input v-model="form.batchSn" :readonly="isReadOnly" placeholder="批次号" maxlength="20" />
      </el-form-item>
      <el-form-item label="单位" prop="goodsUnit">
        <el-input v-model="form.goodsUnit" :readonly="isReadOnly" placeholder="单位" maxlength="20" />
      </el-form-item>
      <el-form-item label="sku_sn" prop="skuSn">
        <el-input v-model="form.skuSn" :readonly="isReadOnly" placeholder="sku_sn" maxlength="20" />
      </el-form-item>
      <el-form-item label="条码" prop="barcode">
        <el-input v-model="form.barcode" :readonly="isReadOnly" placeholder="条码" maxlength="20" />
      </el-form-item>
      <el-form-item label="规格" prop="specification">
        <el-input v-model="form.specification" :readonly="isReadOnly" placeholder="规格" maxlength="20" />
      </el-form-item>
      <el-form-item label="变更库存" prop="changeStock">
        <el-input v-model="form.changeStock" :readonly="isReadOnly" placeholder="变更库存" maxlength="20" />
      </el-form-item>
      <el-form-item label="变更后库存" prop="stock">
        <el-input v-model="form.stock" :readonly="isReadOnly" placeholder="变更后库存" maxlength="20" />
      </el-form-item>
      <el-form-item label="增加_减少" prop="operateType">
        <el-select v-model="form.operateType" placeholder="请选择" style="width: 185px">
          <el-option
            v-for="item in dict['add_sub']"
            :key="item.label"
            :label="item.label"
            :value="parseInt(item.value)"/>
        </el-select>
      </el-form-item>
      <el-form-item label="变更时间" prop="operateTime">
        <el-date-picker
          v-model="form.operateTime"
          :readonly="isReadOnly"
          type="date"
          placeholder="变更时间"
          format="yyyy-MM-dd"
          value-format="yyyy-MM-dd HH:mm:ss"
          style="width: 185px;"/>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" size="small" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/wms/stockpileLog'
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
        stockpileId: '',
        storehouseId: '',
        storehouseName: '',
        spuId: '',
        goodsSn: '',
        goodsName: '',
        batchSn: '',
        goodsUnit: '',
        skuSn: '',
        barcode: '',
        specification: '',
        changeStock: '',
        stock: '',
        operateType: '',
        operateTime: '',
        relateId: '',
        remark: '',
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
        stockpileId: '',
        storehouseId: '',
        storehouseName: '',
        spuId: '',
        goodsSn: '',
        goodsName: '',
        batchSn: '',
        goodsUnit: '',
        skuSn: '',
        barcode: '',
        specification: '',
        changeStock: '',
        stock: '',
        operateType: '',
        operateTime: '',
        relateId: '',
        remark: '',
        tenantId: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
