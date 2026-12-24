<template>
  <el-dialog :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" center title="选择商品" width="942px">
    <div class="head-container" >
      <!-- 搜索 -->
      <div style="text-align: left">
        <el-input v-model="name" clearable placeholder="输入商品名称" style="width: 420px" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
        <el-button class="filter-item filter-btn" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      </div>
    </div>
    <div class="app-container">
      <!--表格渲染-->
      <el-table v-loading="loading" :data="storeData" border fit size="mini" style="width: 100%;" @cell-click="clickCell">
        <el-table-column prop="imgUrl" width="215px" label="原材料图片">
          <template slot-scope="scope">
            <img :src="scope.row.imgUrl" alt="" style="width: 80px;height: 80px">
          </template>
        </el-table-column>
        <el-table-column prop="name" width="215px" label="原材料名称"/>
        <el-table-column prop="brandName" width="215px" label="原材料品牌"/>
        <el-table-column prop="categoryName" width="215px" label="原材料分类"/>
      </el-table>
      <!--分页组件-->
      <el-pagination
        :total="total"
        :current-page="page"
        style="margin-top: 8px;"
        background
        layout="total, prev, pager, next, sizes"
        @size-change="sizeChange"
        @current-change="pageChange"/>
    </div>
  </el-dialog>
</template>

<script>
import { list } from '@/api/wms/spu'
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
      storeData: [], dialog: false, name: '', page: 1, size: 10, total: 0, loading: false
    }
  },
  created() {
    this.getStoreList()
  },
  methods: {
    getStoreList() {
      this.loading = true
      list({ page: this.page, size: this.size, name: this.name }).then(res => {
        this.storeData = res.list
        this.total = res.total
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    clickCell(row, column, cell, event) {
      this.sup_this.form.spuId = row.id
      this.sup_this.form.goodsName = row.name
      this.sup_this.form.goodsUnit = row.goodsUnit
      this.sup_this.storeSpecData = row.skudtos
      this.sup_this.form.specification = row.skudtos[0].specification
      this.sup_this.form.skuSn = row.skudtos[0].skuSn
      this.dialog = false
    },
    sizeChange(e) {
      this.page = 1
      this.size = e
      this.getStoreList()
    },
    pageChange(e) {
      this.page = e
      this.getStoreList()
    },
    toQuery() {
      this.getStoreList()
    }
  }
}
</script>

<style scoped>
  .app-container /deep/ table,tbody,thead {
    width: 100% !important;
  }
  .head-container /deep/ input {
    height: 33px !important;
  }
  .app-container{
    min-height: 300px;
  }
  .head-container{
    height: 33px;
    width: 580px;
    margin-left: 20px;
    margin-top: 5px;
  }
  .filter-item{
    /*border: 1px solid red;*/
    height: 33px;
  }
  .filter-btn{
    margin-left: -5px;
  }
  .filter-add{
    background-color: #F9801F;
  }
  .goodsimg{
    border: 1px solid red;
    width: 111px;
    height: 43px;
    border: 1px solid #F4F4F4;
    border-radius:4px;
  }
  .brandcolor{
    color: black;
  }
</style>
