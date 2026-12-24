<template>
  <div class="container">
    <!--顶部搜索-->
    <div class="searchTop">
      <el-select v-model="supplierName" placeholder="请选择供应商" size="mini" clearable @change="toQuery">
        <el-option v-for="item in copeWithData" :key="item.supplierName" :label="item.supplierName" :value="item.supplierName"/>
      </el-select>
      <el-date-picker v-model="month" :clearable="false" type="month" placeholder="选择月份" size="mini" format="yyyy 年 MM 月" value-format="yyyy-MM-dd HH:mm:ss" @change="toQuery"/>
      <el-button size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
    </div>

    <!--表格渲染-->
    <el-table v-loading="loading" ref="receivableTable" :data="copeWithData" size="small" border style="width: 100%;" >
      <el-table-column type="index" label="序号" align="center"/>
      <el-table-column prop="supplierName" label="供应商名称" align="center"/>
      <el-table-column prop="contactUserName" label="负责人" align="center"/>
      <el-table-column prop="contactPhone" label="联系方式" align="center"/>
      <el-table-column prop="periodMonths" label="数期(月)" align="center"/>
      <el-table-column prop="openBalance" label="月初欠款" align="center"/>
      <el-table-column prop="purchaseAmount" label="本期采购" align="center"/>
      <el-table-column prop="adjustAccount" label="调账" align="center"/>
      <el-table-column prop="currentPayable" label="本期应付" align="center"/>
      <el-table-column prop="twoMonthPayable" label="60天应付" align="center"/>
      <el-table-column prop="threeMonthPayable" label="90天应付" align="center"/>
      <el-table-column prop="overPeriodMonth" label="超期欠款(月)" align="center"/>
      <el-table-column prop="date" label="操作" align="center">
        <template slot-scope="scope">
          <el-button type="success" size="mini" @click="goDetails(scope.row, month)">查看明细</el-button>
        </template>
      </el-table-column>
    </el-table>
    <!--    <el-button size="mini" type="primary" icon="el-icon-search" @click="goDetails">进入详情</el-button>-->
  </div>
</template>

<script>
import { list } from '@/api/wms/accountPayable'
export default {
  name: 'Index',
  data() {
    return {
      supplierName: '', loading: false, copeWithData: [], month: this.nowCreated()
    }
  },
  created() {
    this.getAccountPayList()
  },
  methods: {
    getAccountPayList() {
      this.loading = true
      list({ page: 1, size: 1000, supplierName: this.supplierName, accountPeriod: this.month }).then(res => {
        this.copeWithData = res.list
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    toQuery() {
      this.getAccountPayList()
    },
    goDetails(data, month) {
      this.$router.push(`/copeWith/details?supplierId=${data.supplierId}&accountPeriod=${month}`)
    },
    nowCreated() {
      var aData = new Date()
      const nowDate = aData.getFullYear() + '-' + (aData.getMonth() + 1) + '-' + aData.getDate() + ' ' + (aData.getHours() + 1) + ':' + (aData.getMinutes() + 1) + ':' + (aData.getSeconds() + 1)
      return nowDate
    }
  }
}
</script>

<style scoped lang="scss">
  .container {
    padding: 20px 0 0 20px;

    .searchTop {
      margin-bottom: 10px;
    }
  }
</style>
