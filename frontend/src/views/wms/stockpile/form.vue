<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看库存' :(isAdd ? '新增库存' : '编辑库存')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="仓库名称" prop="storehouseName">
        <el-select v-model="form.storehouseId" placeholder="请选择" style="width: 184px" @change="selectStoreName">
          <el-option v-for="item in storeHouse" :key="item.id" :label="item.name" :value="item.id"/>
        </el-select>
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
      <el-form-item label="库存" prop="stock">
        <el-input v-model="form.stock" :readonly="isReadOnly" placeholder="库存" maxlength="20" />
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" size="small" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/wms/stockpile'
import { list } from '@/api/maindata/storehouse'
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
      loading: false, dialog: false, storeHouse: [],
      rules: {
      },

      form: {
        id: '',
        storehouseId: '',
        storehouseName: '',
        spuId: '',
        goodsSn: '',
        goodsName: '',
        batchSn: '',
        batchTime: '',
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
  created() {
    this.getStoreHouseList()
  },
  methods: {
    cancel() {
      this.resetForm()
    },
    getStoreHouseList() {
      list({ page: 1, size: 100 }).then(res => {
        this.storeHouse = res.list
      }).catch(err => {
        console.log(err)
      })
    },
    selectStoreName() {
      if (this.storeHouse) {
        this.storeHouse.forEach(item => {
          if (this.form.storehouseId === item.id) {
            this.form.storehouseName = item.name
          }
        })
      }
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
        storehouseId: '',
        storehouseName: '',
        spuId: '',
        goodsSn: '',
        goodsName: '',
        batchSn: '',
        batchTime: '',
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
