<template>
  <div class="content">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-row>
        <el-col :span="8">
          <el-form-item label="调出仓库" prop="outStorehouseName">
            <el-input :readonly="readOnly" v-model="form.outStorehouseName" placeholder="请选择仓库" maxlength="20" style="width: 200px" @focus="openStockPileDIalog"/>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="商品名称">
            {{ form.goodsName }}
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="商品型号">
            {{ form.specification }}
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="8">
          <el-form-item label="调入仓库" prop="inStorehouseName">
            <el-select :readonly="readOnly" v-model="form.inStorehouseName" placeholder="请选择" @change="chooseStockHouseId">
              <el-option
                v-for="item in storehouse"
                :key="item.id"
                :label="item.name"
                :value="item.name"/>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="调拨数量" prop="allocation">
            <el-input-number :disabled="readOnly" v-model="form.allocation" :min="0"/>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="库存数量" prop="allocation">
            {{ form.stock }}
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="8">
          <el-form-item label="调拨时间" prop="allocationTime">
            <el-date-picker
              :disabled="readOnly"
              v-model="form.allocationTime"
              style="width: 200px;"
              type="date"
              format="yyyy-MM-dd"
              value-format="yyyy-MM-dd HH:mm:ss"
              placeholder="选择日期"/>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="调拨人" prop="allocationUserName">
            <el-input :readonly="readOnly" v-model="form.allocationUserName" placeholder="请选择" maxlength="20" style="width: 200px" @focus="openUserDialog"/>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="调拨原因" prop="allocationReason">
            <el-input :readonly="readOnly" v-model="form.allocationReason" type="textarea" placeholder="请选择" maxlength="20" style="width: 200px"/>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <div class="foot_btn">
      <el-button type="primary" size="mini" @click="onsubmit">提交</el-button>
      <el-button type="info" size="mini" @click="goBack">返回</el-button>
    </div>
    <!--库存列表弹框-->
    <stockPileDialog ref="stockPileDialog" @chooseStockPile="chooseStockPile"/>

    <!--人员弹框列表-->
    <userDialog ref="userDialog" @chooseUser="chooseUser"/>
  </div>
</template>

<script>
import stockPileDialog from '@/components/stockListDialog'
import userDialog from '@/components/userDialog'

import { list } from '@/api/maindata/storehouse/'
import { add, edit, info } from '@/api/wms/allocation'
export default {
  name: 'Info',
  components: {
    stockPileDialog,
    userDialog
  },
  data() {
    return {
      readOnly: false,
      storehouse: [],
      form: {
        allocation: 0,
        allocationReason: '',
        allocationTime: '',
        allocationUserId: null,
        allocationUserName: '',
        barcode: '',
        goodsName: '',
        goodsSn: '',
        goodsUnit: '',
        inStorehouseId: null,
        inStorehouseName: '',
        outStorehouseId: null,
        outStorehouseName: '',
        remark: '',
        skuSn: '',
        specification: '',
        spuId: null,
        stock: 0
      },
      rules: {
        outStorehouseName: [
          { required: true, message: '请选择调出仓库', trigger: 'change' }
        ],
        inStorehouseName: [
          { required: true, message: '请选择调入仓库', trigger: 'change' }
        ],
        allocation: [
          { required: true, message: '请输入调拨数量', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    this.form.id = this.$route.query.id
    this.readOnly = Boolean(this.$route.query.readOnly)
    if (this.form.id) {
      this.getAllocationInfo()
    }
  },
  mounted() {
    this.getStockHourseList()
  },
  methods: {
    getAllocationInfo() {
      info(this.form.id).then(res => {
        this.form = res
      })
    },
    // 选择仓库
    chooseStockPile(data) {
      this.form.outStorehouseId = data.storehouseId
      this.form.outStorehouseName = data.storehouseName
      this.form.spuId = data.spuId
      this.form.goodsUnit = data.goodsUnit
      this.form.goodsSn = data.goodsSn
      this.form.goodsName = data.goodsName
      this.form.barcode = data.barcode
      this.form.stock = data.stock
      this.form.specification = data.specification
      this.form.skuSn = data.skuSn
      console.log(data)
    },
    // 打开仓库弹框
    openStockPileDIalog() {
      this.$refs['stockPileDialog'].dialog = true
    },
    // 获取仓库列表
    getStockHourseList() {
      list({ page: 1, size: 999 }).then(res => {
        this.storehouse = res.list
      })
    },
    // 选择调入仓库Id
    chooseStockHouseId(val) {
      const stockItem = this.storehouse.find(item => item.name === val)
      if (stockItem) {
        this.form.inStorehouseId = stockItem.id
      }
    },
    // 打开人员弹框
    openUserDialog() {
      this.$refs['userDialog'].dialog = true
    },
    // 选择人员
    chooseUser(data) {
      this.form.allocationUserId = data.id
      this.form.allocationUserName = data.realName
    },
    doAdd() {
      add(this.form).then(res => {
        this.$mySuccessNotify('提交成功')
        this.goBack()
      })
    },
    doEdit() {
      edit(this.form).then(res => {
        this.$mySuccessNotify('编辑成功')
      })
    },
    onsubmit() {
      if (this.form.outStorehouseId === this.form.inStorehouseId) {
        this.$myWarningNotify('不能同一个仓库进行调拨')
        return
      }
      this.$refs['form'].validate((valid) => {
        if (valid && this.form.stock > 0) {
          if (this.form.id) {
            this.doEdit()
          } else {
            this.doAdd()
          }
        } else {
          this.$myWarningNotify('请填写完整信息并且库存小于0不能移库')
        }
      })
    },
    goBack() {
      this.$myUtils.closeCurrentTabAndGoTo(this)
    }
  }
}
</script>

<style lang="scss" scoped>
  .content {
    padding: 20px;
  }
  .foot_btn {
    margin-top: 20px;
    text-align: center;
  }
</style>
