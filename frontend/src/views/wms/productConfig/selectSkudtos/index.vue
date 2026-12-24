<template>
  <el-dialog :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" center title="选择原材料" width="942px">
    <div class="head-container" >
      <!-- 搜索 -->
      <div style="text-align: left">
        <el-input v-model="name" clearable placeholder="输入原材料名称" style="width: 420px" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
        <el-button class="filter-item filter-btn" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      </div>
    </div>
    <div class="app-container">
      <!--表格渲染-->
      <el-table v-loading="loading" :data="skudtosData" size="small" border style="width: 100%;" @cell-click="clickCell">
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
      skudtosData: [], dialog: false, name: '', page: 1, size: 10, total: 0, loading: false, index: ''
    }
  },
  created() {
    this.getStoreList()
  },
  methods: {
    getStoreList() {
      this.loading = true
      list({ page: this.page, size: this.size, name: this.name }).then(res => {
        this.skudtosData = res.list
        this.total = res.total
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    clickCell(row, column, cell, event) {
      this.sup_this.form.productConfigItemEditDtoList[this.index].goodsName = row.name
      this.sup_this.form.productConfigItemEditDtoList[this.index].spuId = row.id
      this.sup_this.form.productConfigItemEditDtoList[this.index].goodsUnit = row.goodsUnit
      this.sup_this.rawSpecsData = row.skudtos
      this.dialog = false
    },
    pageChange(e) {
      this.page = e
      this.getStoreList()
    },
    sizeChange(e) {
      this.page = 1
      this.size = e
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
