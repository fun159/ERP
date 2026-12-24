<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看调拨' :(isAdd ? '新增调拨' : '编辑调拨')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="移出仓库id" prop="outStorehouseId">
        <el-input-number v-model="form.outStorehouseId" :readonly="isReadOnly" :min="1" :max="99999" label="移出仓库id" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="移出仓库名称" prop="outStorehouseName">
        <el-input v-model="form.outStorehouseName" :readonly="isReadOnly" placeholder="移出仓库名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="移入仓库id" prop="inStorehouseId">
        <el-input-number v-model="form.inStorehouseId" :readonly="isReadOnly" :min="1" :max="99999" label="移入仓库id" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="移入仓库名称" prop="inStorehouseName">
        <el-input v-model="form.inStorehouseName" :readonly="isReadOnly" placeholder="移入仓库名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="调拨数量" prop="allocation">
        <el-input v-model="form.allocation" :readonly="isReadOnly" placeholder="调拨数量" maxlength="20" />
      </el-form-item>
      <el-form-item label="调拨原因" prop="allocationReason">
        <el-input v-model="form.allocationReason" :readonly="isReadOnly" placeholder="调拨原因" maxlength="20" />
      </el-form-item>
      <el-form-item label="调拨时间" prop="allocationTime">
        <el-date-picker
          v-model="form.allocationTime"
          :readonly="isReadOnly"
          type="date"
          placeholder="调拨时间"
          format="yyyy-MM-dd"
          value-format="yyyy-MM-dd HH:mm:ss"
          style="width: 185px;"/>
      </el-form-item>
      <el-form-item label="调拨人id" prop="allocationUserId">
        <el-input-number v-model="form.allocationUserId" :readonly="isReadOnly" :min="1" :max="99999" label="调拨人id" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="调拨人姓名" prop="allocationUserName">
        <el-input v-model="form.allocationUserName" :readonly="isReadOnly" placeholder="调拨人姓名" maxlength="20" />
      </el-form-item>
      <el-form-item label="商品id" prop="spuId">
        <el-input-number v-model="form.spuId" :readonly="isReadOnly" :min="1" :max="99999" label="商品id" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="货号" prop="goodsSn">
        <el-input v-model="form.goodsSn" :readonly="isReadOnly" placeholder="货号" maxlength="20" />
      </el-form-item>
      <el-form-item label="商品名称" prop="goodsName">
        <el-input v-model="form.goodsName" :readonly="isReadOnly" placeholder="商品名称" maxlength="20" />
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
      <el-form-item label="库存" prop="stock">
        <el-input v-model="form.stock" :readonly="isReadOnly" placeholder="库存" maxlength="20" />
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
import globalRules from '@/utils/rules'
import { add, edit } from '@/api/wms/allocation'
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
        outStorehouseId: [
          { required: true, message: '请输入移出仓库id', trigger: 'blur' }
        ],
        inStorehouseId: [
          { required: true, message: '请输入移入仓库id', trigger: 'blur' }
        ],
        allocation: [
          { required: true, message: '请输入调拨数量', trigger: 'blur' },
          globalRules.numPot2[0]
        ],
        specification: [
          { required: true, message: '请输入规格', trigger: 'blur' }
        ],
        stock: globalRules.numPot2
      },

      form: {
        id: '',
        outStorehouseId: '',
        outStorehouseName: '',
        inStorehouseId: '',
        inStorehouseName: '',
        allocation: '',
        allocationReason: '',
        allocationTime: '',
        allocationUserId: '',
        allocationUserName: '',
        spuId: '',
        goodsSn: '',
        goodsName: '',
        goodsUnit: '',
        skuSn: '',
        barcode: '',
        specification: '',
        stock: '',
        remark: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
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
        outStorehouseId: '',
        outStorehouseName: '',
        inStorehouseId: '',
        inStorehouseName: '',
        allocation: '',
        allocationReason: '',
        allocationTime: '',
        allocationUserId: '',
        allocationUserName: '',
        spuId: '',
        goodsSn: '',
        goodsName: '',
        goodsUnit: '',
        skuSn: '',
        barcode: '',
        specification: '',
        stock: '',
        remark: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
