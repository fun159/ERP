<template>
  <div class="container">
    <!--顶部搜索-->
    <div class="searchTop">
      <el-select v-model="customerName" placeholder="请选择客户" size="mini" clearable @change="toQuery">
        <el-option v-for="item in receivableData" :key="item.customerName" :label="item.customerName" :value="item.customerName"/>
      </el-select>
      <el-date-picker v-model="month" :clearable="false" type="month" placeholder="选择月份" size="mini" format="yyyy 年 MM 月" value-format="yyyy-MM-dd HH:mm:ss" @change="toQuery"/>
      <el-button size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
    </div>

    <!--表格渲染-->
    <el-table v-loading="loading" ref="receivableTable" :data="receivableData" size="small" border style="width: 100%;" >
      <el-table-column type="index" label="序号" align="center"/>
      <el-table-column prop="customerName" label="客户名称" align="center"/>
      <el-table-column prop="contactUserName" label="负责人" align="center"/>
      <el-table-column prop="contactPhone" label="联系方式" align="center"/>
      <el-table-column prop="perioDays" label="期数(天)" align="center"/>
      <el-table-column prop="openBalance" label="月初欠款" align="center"/>
      <el-table-column prop="salesAmount" label="本期销货" align="center"/>
      <el-table-column prop="currentReceive" label="本期收款" align="center"/>
      <el-table-column prop="closeBalance" label="月终欠款" align="center"/>
      <el-table-column prop="remainAmount" label="剩余额度" align="center"/>
      <el-table-column prop="overPeriodDays" label="超欠款期(天)" align="center"/>
      <el-table-column prop="date" label="操作" align="center">
        <template slot-scope="scope">
          <el-button type="success" size="mini" @click="goDetails(scope.row, month)">查看详情</el-button>
        </template>
      </el-table-column>
    </el-table>
    <!--分页组件-->
    <el-pagination
      :total="total"
      :current-page="page"
      style="margin-top: 8px;"
      layout="total, prev, pager, next, sizes"
      @size-change="sizeChange"
      @current-change="pageChange"/>
      <!--    <el-button size="mini" type="primary" icon="el-icon-search" @click="goDetails">进入详情</el-button>-->
  </div>
</template>

<script>
import { list } from '@/api/wms/accountReceivable'
export default {
  name: 'Index',
  data() {
    return {
      customerName: '', loading: false, receivableData: [], month: this.nowCreated(), page: 1, size: 10, total: 0
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      list({ page: this.page, size: this.size, total: this.total, customerName: this.customerName, accountPeriod: this.month }).then(res => {
        this.receivableData = res.list
        this.total = res.total
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    goDetails(data, month) {
      this.$router.push(`/receivable/details?id=${data.customerId}&accountPeriod=${month}`)
      console.log(month)
    },
    nowCreated() {
      var aData = new Date()
      const nowDate = aData.getFullYear() + '-' + (aData.getMonth() + 1) + '-' + aData.getDate() + ' ' + (aData.getHours() + 1) + ':' + (aData.getMinutes() + 1) + ':' + (aData.getSeconds() + 1)
      return nowDate
    },
    sizeChange(e) {
      this.page = 1
      this.size = e
      this.getList()
    },
    pageChange(e) {
      this.page = e
      this.getList()
    },
    toQuery() {
      this.getList()
    }
  }
}
</script>

<style scoped lang="scss">
  .container {
    padding: 20px 10px 0 20px;

    .searchTop {
      margin-bottom: 10px;
    }
  }
</style>
