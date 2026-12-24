<template>
  <div class="container">
    <!--顶部搜索-->
    <div class="searchTop">
      <el-input v-model="orderSn" placeholder="请输入订单编号" size="mini" style="width: 250px;" clearable @keyup.native.enter="toQuery" @clear="toQuery"/>
      <el-button size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      <el-button size="mini" type="info" style="float: right" @click="goBack">返回</el-button>
    </div>
    <!--表格渲染-->
    <el-table v-loading="loading" ref="receivableTable" :data="receivableDetails" size="small" border style="width: 100%;">
      <el-table-column type="index" label="序号" align="center"/>
      <el-table-column prop="customerName" label="客户名称" align="center"/>
      <el-table-column prop="salesUserName" label="业务员" align="center"/>
      <el-table-column prop="contactPhone" label="联系方式" align="center"/>
      <el-table-column prop="orderSn" label="订单编号" align="center"/>
      <el-table-column prop="receivableDateTime" label="应收日期" align="center"/>
      <el-table-column prop="perioDays" label="数期(天)" align="center"/>
      <el-table-column prop="salesAmount" label="本期销货" align="center"/>
      <el-table-column prop="adjustAccount" label="调账" align="center">
        <template slot-scope="scope">
          <!--          <el-input v-model="scope.row.adjustAccount" size="mini" @blur="postAdjust(scope.row.adjustAccount, scope.row.id)"/>-->
          <span>{{ scope.row.adjustAccount }}</span>
          <el-button size="mini" style="background-color: #CD0066; color:#FFFFFF;float: right" @click="changeAccount(scope.row.adjustAccount, scope.row.id)">调账</el-button>
        </template>
      </el-table-column>
      <el-table-column prop="currentReceive" label="本期收款" align="center"/>
      <el-table-column prop="overPeriodDays" label="超欠款期(天)" align="center"/>
    </el-table>
    <div style="text-align: center">
      <el-pagination
        :total="total"
        :current-page="page"
        style="margin-top: 8px;"
        layout="total, prev, pager, next, sizes"
        @size-change="sizeChange"
        @current-change="pageChange"/>
    </div>
    <!--调账弹框-->
    <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" title="调账" width="300px">
      <span>调账金额</span>
      <el-input v-model="adjustAmount" style="width: 150px;"/>
      <div class="footer" style="text-align: center;margin-top: 10px;">
        <el-button size="mini" type="primary" @click="postAdjust(adjustAmount, accountId)">保存</el-button>
        <el-button size="mini" @click="dialog = false">返回</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { info, adjust } from '@/api/wms/accountReceivable'
export default {
  name: 'Index',
  data() {
    return {
      receivableDetails: [], value: '', loading: false, page: 1, size: 10, total: 0, id: '', accountPeriod: '', orderSn: '',
      dialog: false, adjustAmount: 0, accountId: ''
    }
  },
  created() {
    this.id = this.$route.query.id
    this.accountPeriod = this.$route.query.accountPeriod
    console.log(this.accountPeriod)
    this.getInfo()
  },
  methods: {
    getInfo() {
      this.loading = true
      info({ page: this.page, size: this.size, customerId: this.id, accountPeriod: this.accountPeriod, orderSn: this.orderSn }).then(res => {
        this.receivableDetails = res.list
        this.total = res.total
        this.size = res.pageSize
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    toQuery() {
      this.getInfo()
    },
    // 返回上一层
    goBack() {
      this.$myUtils.closeCurrentTabAndGoTo(this)
    },
    changeAccount(accountNum, id) {
      this.dialog = true
      this.accountId = id
      this.adjustAmount = accountNum
    },
    // 保存调账
    postAdjust(adjustAmount, id) {
      adjust({ adjustAmount: adjustAmount, id: id }).then(res => {
        this.$mySuccessNotify('调账成功')
        this.dialog = false
        this.getInfo()
      }).catch(err => {
        this.$myErrorNotify('调账失败')
      })
    },
    pageChange(e) {
      this.page = e
      this.getInfo()
    },
    sizeChange(e) {
      this.page = 1
      this.size = e
      this.getInfo()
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
