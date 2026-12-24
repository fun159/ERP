<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看盘点明细' :(isAdd ? '新增盘点明细' : '编辑盘点明细')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="盘点号" prop="inventorySn">
        <el-input v-model="form.inventorySn" :readonly="isReadOnly" placeholder="盘点号" maxlength="20" />
      </el-form-item>
      <el-form-item label="盘点id" prop="inventoryId">
        <el-input-number v-model="form.inventoryId" :readonly="isReadOnly" :min="1" :max="99999" label="盘点id" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="所在仓库" prop="storehouseId">
        <el-input-number v-model="form.storehouseId" :readonly="isReadOnly" :min="1" :max="99999" label="所在仓库" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="仓库名称" prop="storehouseName">
        <el-input v-model="form.storehouseName" :readonly="isReadOnly" placeholder="仓库名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="spu_id" prop="spuId">
        <el-input-number v-model="form.spuId" :readonly="isReadOnly" :min="1" :max="99999" label="spu_id" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="货号" prop="goodsSn">
        <el-input v-model="form.goodsSn" :readonly="isReadOnly" placeholder="货号" maxlength="20" />
      </el-form-item>
      <el-form-item label="商品名称" prop="goodsName">
        <el-input v-model="form.goodsName" :readonly="isReadOnly" placeholder="商品名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="条码" prop="barcode">
        <el-input v-model="form.barcode" :readonly="isReadOnly" placeholder="条码" maxlength="20" />
      </el-form-item>
      <el-form-item label="规格" prop="specification">
        <el-input v-model="form.specification" :readonly="isReadOnly" placeholder="规格" maxlength="20" />
      </el-form-item>
      <el-form-item label="盘点数量1" prop="quantity1">
        <el-input v-model="form.quantity1" :readonly="isReadOnly" placeholder="盘点数量1" maxlength="20" />
      </el-form-item>
      <el-form-item label="单位1" prop="unit1">
        <el-input v-model="form.unit1" :readonly="isReadOnly" placeholder="单位1" maxlength="20" />
      </el-form-item>
      <el-form-item label="盘点数量2" prop="quantity2">
        <el-input v-model="form.quantity2" :readonly="isReadOnly" placeholder="盘点数量2" maxlength="20" />
      </el-form-item>
      <el-form-item label="单位2" prop="unit2">
        <el-input v-model="form.unit2" :readonly="isReadOnly" placeholder="单位2" maxlength="20" />
      </el-form-item>
      <el-form-item label="原库存" prop="originQuantity">
        <el-input v-model="form.originQuantity" :readonly="isReadOnly" placeholder="原库存" maxlength="20" />
      </el-form-item>
      <el-form-item label="盘盈/盘亏数量" prop="different">
        <el-input v-model="form.different" :readonly="isReadOnly" placeholder="盘盈/盘亏数量" maxlength="20" />
      </el-form-item>
      <el-form-item label="销售盘盈/亏金额" prop="salesDiff">
        <el-input v-model="form.salesDiff" :readonly="isReadOnly" placeholder="销售盘盈/亏金额" maxlength="20" />
      </el-form-item>
      <el-form-item label="成本盘盈/亏金额" prop="costDiff">
        <el-input v-model="form.costDiff" :readonly="isReadOnly" placeholder="成本盘盈/亏金额" maxlength="20" />
      </el-form-item>
      <el-form-item label="是否盘盈" prop="type">
        <span>
          <el-radio v-for="item in dict['YES_NO']" :key="item.value" v-model="form.type" :readonly="isReadOnly" :label="parseInt(item.value)">{{ item.label }}</el-radio>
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
import globalRules from '@/utils/rules'
import { add, edit } from '@/api/wms/inventoryDetail'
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
        quantity1: globalRules.numPot2,
        quantity2: globalRules.numPot2,
        originQuantity: globalRules.numPot2,
        different: globalRules.numPot2,
        salesDiff: globalRules.numPot2,
        costDiff: globalRules.numPot2
      },

      form: {
        id: '',
        inventorySn: '',
        inventoryId: '',
        storehouseId: '',
        storehouseName: '',
        spuId: '',
        goodsSn: '',
        goodsName: '',
        barcode: '',
        specification: '',
        quantity1: '',
        unit1: '',
        quantity2: '',
        unit2: '',
        originQuantity: '',
        different: '',
        salesDiff: '',
        costDiff: '',
        type: '',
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
        inventoryId: '',
        storehouseId: '',
        storehouseName: '',
        spuId: '',
        goodsSn: '',
        goodsName: '',
        barcode: '',
        specification: '',
        quantity1: '',
        unit1: '',
        quantity2: '',
        unit2: '',
        originQuantity: '',
        different: '',
        salesDiff: '',
        costDiff: '',
        type: '',
        tenantId: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
