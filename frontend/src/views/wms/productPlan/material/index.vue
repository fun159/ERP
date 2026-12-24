<template>
  <!--商品弹框-->
  <el-dialog :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" title="商品" width="900px">
    <!--    <el-input v-model="storeName" type="text" style="width: 500px" clearable @clear="toQuery">-->
    <!--      <el-button slot="append" type="info" icon="el-icon-search" @click="toQuery">搜索</el-button>-->
    <!--    </el-input>-->
    <el-table ref="multipleTable" :data="storeData" size="small" border style="width: 100%;margin-top: 10px" @cell-click="clickCell">
      <el-table-column prop="name" label="商品图片">
        <template slot-scope="scope">
          <img :src="scope.row.imgUrl" alt="" style="width: 50px;height: 50px">
        </template>
      </el-table-column>
      <el-table-column prop="name" label="商品名称"/>
      <el-table-column prop="model" label="型号"/>
      <el-table-column prop="name" label="规格">
        <template slot-scope="scope">
          <el-tag v-for="(item, index) in scope.row.skudtos" :key="index">{{ item.specification }}</el-tag>
        </template>
      </el-table-column>
    </el-table>
    <!--分页组件-->
    <!--分页组件-->
    <el-pagination
      :total="total"
      :current-page="page"
      style="margin-top: 8px;"
      background
      layout="total, prev, pager, next, sizes"
      @size-change="sizeChange"
      @current-change="pageChange"/>
  </el-dialog>
</template>

<script>
import { list } from '@/api/wms/spu'
import { getStockBySkuSn } from '@/api/wms/stockpile'
export default {
  name: 'Index',
  props: {
    sup_this: {
      type: Object,
      default: null
    }
  },
  data() {
    return {
      dialog: false, page: 1, total: 0, storeData: [], storeName: '', size: 10, index: 0, materidalIndex: 0, stock: ''
    }
  },
  created() {
    this.getStoreList()
  },
  methods: {
    // 获取商品列表
    getStoreList() {
      list({ page: this.page, size: this.size, name: this.storeName }).then(res => {
        this.storeData = res.list
        this.total = res.total
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    // 选择商品
    clickCell(row, column, cell, event) {
      const productPlanItem = this.sup_this.productPlanItemDtoList[this.index].productPlanMaterialDtoList[this.materidalIndex]
      console.log(row)
      // productPlanItem.id = row.id
      productPlanItem.goodsName = row.name
      this.sup_this.specificationData = row.skudtos
      productPlanItem.specification = row.skudtos[0].specification
      productPlanItem.skuSn = row.skudtos[0].skuSn
      productPlanItem.technology = '暂无'
      productPlanItem.standardQuantity = '0'
      productPlanItem.goodsUnit = row.goodsUnit
      this.obtainGetStockBySkuSn(row.skudtos[0].skuSn, row.goodsUnit)
      this.dialog = false
      console.log(this.sup_this.productPlanItemDtoList)
    },
    obtainGetStockBySkuSn(skuSn, unit) {
      const productPlanItem = this.sup_this.productPlanItemDtoList[this.index].productPlanMaterialDtoList[this.materidalIndex]
      getStockBySkuSn({ skuSn: skuSn, goodsUnit: unit }).then(res => {
        productPlanItem.stock = res
      }).catch(err => {
        console.log(err)
        this.$myErrorNotify('获取库存失败')
        return ''
      })
    },
    pageChange(e) {
      this.page = e
      this.getStoreList()
    },
    sizeChange(e) {
      this.page = 1
      this.size = e
      this.getStoreList()
    }
  }
}
</script>

<style scoped>

</style>
