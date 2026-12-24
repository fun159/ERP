<template>
  <div class="container">
    <div class="headSearch">
      <el-date-picker
        v-model="timesRange"
        size="mini"
        type="daterange"
        range-separator="至"
        format="yyyy-MM-dd"
        value-format="yyyy-MM-dd"
        start-placeholder="开始日期"
        end-placeholder="结束日期"
        @change="selectTimes"
      />
      <!-- <el-input v-model="name" size="mini" style="width: 240px"/> -->
      <el-select v-model="currencyTypeId" clearable placeholder="请选择币种" size="mini" style="width: 185px" @change="toQuery">
        <el-option
          v-for="item in currencyTypeList"
          :key="item.id"
          :label="item.name"
          :value="parseInt(item.id)"/>
      </el-select>
      <el-select v-model="firstPinyin" clearable placeholder="请选择分公司" size="mini" style="width: 185px" @change="toQuery">
        <el-option
          v-for="item in deptBylevelList"
          :key="item.id"
          :label="item.name"
          :value="item.firstPinyin"/>
      </el-select>
      <el-button type="primary" size="mini" @click="toQuery">搜索</el-button>
    </div>

    <div class="main-content">
      <el-tabs v-model="activeName" type="card" @tab-click="tabChange">
        <el-tab-pane label="日报" name="first">
          <!-- <div style="margin-bottom: 20px">
            <el-date-picker
              v-model="timesRange"
              size="mini"
              type="daterange"
              range-separator="至"
              format="yyyy-MM-dd"
              value-format="yyyy-MM-dd"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
            />
            <el-select v-model="currencyTypeId" placeholder="请选择" size="mini" style="width: 185px">
              <el-option
                v-for="item in currencyTypeList"
                :key="item.id"
                :label="item.name"
                :value="parseInt(item.id)"/>
            </el-select>
            <el-button type="primary" size="mini">搜索</el-button>
          </div> -->
          <el-table v-loading="loading" ref="multipleTable" :data="salesReportList" size="small" border style="width: 100%;">
            <el-table-column prop="title" sortable label="时间"/>
            <el-table-column prop="totalCost" label="商品总成本"/>
            <el-table-column prop="salesAmountStr" label="销售额"/>
            <el-table-column prop="profitAmountStr" label="毛利"/>
            <el-table-column label="操作">
              <template slot-scope="scope">
                <el-button size="mini" type="primary" icon="el-icon-date" @click="checkHistorySalesList(scope.row)">历史单据</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="月报" name="second">
          <!-- <div style="margin-bottom: 20px">
            <el-date-picker
              v-model="timesRange"
              size="mini"
              type="daterange"
              range-separator="至"
              format="yyyy-MM-dd"
              value-format="yyyy-MM-dd"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
            />
            <el-input v-model="name" size="mini" style="width: 240px"/>
            <el-button type="primary" size="mini">搜索</el-button>
          </div> -->
          <el-table v-loading="loading" ref="multipleTable" :data="salesReportList" size="small" border style="width: 100%;">
            <el-table-column prop="title" sortable label="时间"/>
            <el-table-column prop="totalCost" label="商品总成本"/>
            <el-table-column prop="salesAmountStr" label="销售额"/>
            <el-table-column prop="profitAmountStr" label="毛利"/>
            <el-table-column label="操作">
              <template slot-scope="scope">
                <el-button size="mini" type="primary" icon="el-icon-date" @click="checkHistorySalesList(scope.row)">历史单据</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="季报" name="third">
          <!-- <div style="margin-bottom: 20px">
            <el-date-picker
              v-model="timesRange"
              size="mini"
              type="daterange"
              range-separator="至"
              format="yyyy-MM-dd"
              value-format="yyyy-MM-dd"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
            />
            <el-input v-model="name" size="mini" style="width: 240px"/>
            <el-button type="primary" size="mini">搜索</el-button>
          </div> -->
          <el-table v-loading="loading" ref="multipleTable" :data="salesReportList" size="small" border style="width: 100%;">
            <el-table-column prop="title" sortable label="时间"/>
            <el-table-column prop="totalCost" label="商品总成本"/>
            <el-table-column prop="salesAmountStr" label="销售额"/>
            <el-table-column prop="profitAmountStr" label="毛利"/>
            <el-table-column label="操作">
              <template slot-scope="scope">
                <el-button size="mini" type="primary" icon="el-icon-date" @click="checkHistorySalesList(scope.row)">历史单据</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>
</template>

<script>
import { salesReport } from '@/api/report/report'
import { list as currencyTypeList } from '@/api/maindata/currencyType'
import { deptBylevelList } from '@/api/sys/dept'
export default {
  name: 'Index',
  data() {
    return {
      reportUnit: 'DAILY', name: '', activeName: 'first', salesReportList: [], loading: false, timesRange: [], currencyTypeList: [], currencyTypeId: '',
      totalDay: 0, totalMonth: 0, totalQuart: 0, pageDay: 10, deptBylevelList: [], firstPinyin: ''
    }
  },
  created() {
    this.getSalesReport()
    this.getCurrencyTypeList()
    this.getDeptBylevelList()
  },
  methods: {
    // 选择时间请求数据
    selectTimes() {
      // this.businessDateBegin = this.timesRange[0]
      // this.businessDateEnd = this.timesRange[1]
      this.getSalesReport()
    },
    getSalesReport() {
      this.loading = true
      let beginDate = ''
      let endDate = ''
      if (this.timesRange) {
        beginDate = this.timesRange[0]
        endDate = this.timesRange[1]
      }
      salesReport({ reportUnit: this.reportUnit, currencyTypeId: this.currencyTypeId, beginDate, endDate, firstPinyin: this.firstPinyin }).then(res => {
        this.salesReportList = res
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    tabChange(event) {
      if (event.name === 'first') {
        this.reportUnit = 'DAILY'
        this.getSalesReport()
      } else if (event.name === 'second') {
        this.reportUnit = 'MONTHLY'
        this.getSalesReport()
      } else if (event.name === 'third') {
        this.reportUnit = 'QUARTER'
        this.getSalesReport()
      }
    },
    pageChange(e) {
      this.page = e
      this.getSalesReport()
    },
    sizeChange(e) {
      this.page = 1
      this.size = e
      this.getSalesReport()
    },
    checkHistorySalesList(row) {
      this.$router.push(`/salesMan/salesOrder?beginDate=${row.beginDate}&endDate=${row.endDate}&isValidateStatus=1`)
    },
    toQuery() {
      this.getSalesReport()
    },
    getCurrencyTypeList() {
      currencyTypeList({ sort: 't.id desc' }).then(res => {
        this.currencyTypeList = res.list
      })
    },
    getDeptBylevelList() {
      deptBylevelList().then(res => {
        // console.log(res)
        this.deptBylevelList = res
      })
    }
  }
}
</script>

<style lang="scss" scoped>
 .headSearch {
   margin: 20px 10px 0 10px;
   padding: 25px 20px 25px 20px;
   border-radius: 20px;
   background-color: #fff;
   box-shadow:0 15px 35px rgba(0,0,0,0.1);
 }
  .main-content {
    margin: 10px 10px 0 10px;
    padding: 30px 20px 30px 20px;
    border-radius: 10px;
    background-color: #fff;
    box-shadow:0 15px 35px rgba(0,0,0,0.1);
  }
  /deep/ .el-tabs__item.is-active {
    color: white;
    background: #1f7af9;
  }
 /deep/ .el-tabs__item.is-active:hover {
   color: white;
 }
  /deep/ .el-tabs__item:hover {
    color: #303133;
  }
</style>
