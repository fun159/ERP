<template>
  <div class="content">
    <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" title="库存列表" width="750px" >
      <div class="head-container">
        <!-- 搜索 -->
        <el-select v-model="query.storehouseId" placeholder="查询仓库" class="filter-item" clearable @clear="toQuery" @change="toQuery">
          <el-option v-for="item in storehouseListData" :key="item.id" :label="item.name" :value="item.id"/>
        </el-select>
        <!--      <el-input v-model="query.storehouseName" clearable placeholder="输入仓库名称" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>-->
        <el-input v-model="query.goodsSn" clearable placeholder="输入货号" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
        <el-input v-model="query.goodsName" clearable placeholder="输入商品名称" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
        <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>

      </div>
      <el-table v-loading="loading" ref="multipleTable" :data="stockPileList" size="small" border style="width: 100%;" @cell-click="clickCell" >
        <el-table-column type="index" label="序号" align="center" />
        <el-table-column prop="storehouseName" label="仓库姓名"/>
        <el-table-column prop="goodsSn" label="货号"/>
        <el-table-column prop="goodsName" label="商品名称"/>
        <el-table-column prop="barcode" label="序列号"/>
        <el-table-column prop="stock" label="库存"/>
      </el-table>
      <!--分页组件-->
      <el-pagination
        :total="total"
        :current-page="page"
        style="margin-top: 8px;"
        layout="total, prev, pager, next, sizes"
        @size-change="sizeChange"
        @current-change="pageChange"/>
    </el-dialog>
  </div>
</template>

<script>
import { list } from '@/api/wms/stockpile'
import initDict from '@/mixins/initDict'
import initData from '@/mixins/initData'
import { list as storehouseList } from '@/api/maindata/storehouse'
export default {
  name: 'Index',
  mixins: [initDict, initData],
  data() {
    return {
      dialog: false,
      stockPileList: [],
      loading: false,
      page: 1,
      size: 10,
      total: 0,
      storehouseListData: []
    }
  },
  created() {
    this.getStockPileList()
    this.getStorehouseList()
    this.getDict('customer_type')
  },
  methods: {
    getStorehouseList() {
      storehouseList({ page: 1, size: 1000 }).then(res => {
        this.storehouseListData = res.list
      }).catch(err => {
        console.log(err)
        console.log('请求仓库失败')
      })
    },
    //  获取客户列表
    getStockPileList() {
      this.loading = true
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort }
      if (query.storehouseId) { this.params['storehouseId'] = query.storehouseId }
      if (query.goodsSn) { this.params['goodsSn'] = query.goodsSn }
      if (query.goodsName) { this.params['goodsName'] = query.goodsName }
      if (query.batchSn) { this.params['batchSn'] = query.batchSn }
      if (query.specification) { this.params['specification'] = query.specification }
      // { page: this.page, size: this.size, sort: this.sort }
      list(this.params).then(res => {
        this.total = res.total
        this.stockPileList = res.list
        this.loading = false
      }).catch(err => {
        this.loading = false
      })
    },
    //  选择人员
    clickCell(row) {
      this.$emit('chooseStockPile', row)
      this.dialog = false
    },
    // 分页
    pageChange(e) {
      this.page = e
      this.getStockPileList()
    },
    sizeChange(e) {
      this.page = 1
      this.size = e
      this.getStockPileList()
    },
    toQuery() {
      this.page = 1
      this.getStockPileList()
    }
  }
}
</script>

<style scoped>

</style>
