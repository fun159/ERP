<template>
  <div class="app-container">
    <div class="head-container">
      <!-- 搜索 -->
      <el-input v-model="query.searchText" clearable placeholder="输入单号/销售员姓名/客户名称" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <el-select v-model="query.status" clearable placeholder="状态" class="filter-item" style="width: 90px" @change="toQuery">
        <el-option
          v-for="item in dict['salesOrder_status']"
          :key="item.label"
          :label="item.label"
          :value="parseInt(item.value)"/>
      </el-select>
      <el-select v-model="query.outboundStatus" clearable placeholder="出库状态" class="filter-item" style="width: 90px" @change="toQuery">
        <el-option
          v-for="item in dict['outbound_status']"
          :key="item.label"
          :label="item.label"
          :value="parseInt(item.value)"/>
      </el-select>
      <el-select v-model="query.paymentStatus" clearable placeholder="收款状态" class="filter-item" style="width: 90px" @change="toQuery">
        <el-option
          v-for="item in dict['payment_status']"
          :key="item.label"
          :label="item.label"
          :value="parseInt(item.value)"/>
      </el-select>
      <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      <!-- 新增 -->
      <div style="display: inline-block;margin: 0px 2px; float:right">
        <el-button
          v-if="checkPermission(['ADMIN', 'SALESORDER_ADD'])"
          class="filter-item"
          size="mini"
          type="primary"
          icon="el-icon-plus"
          @click="add">新增</el-button>
          <!--        <el-button-->
          <!--          v-if="checkPermission(['ADMIN', 'SALESORDER_DELETE'])"-->
          <!--          class="filter-item"-->
          <!--          size="mini"-->
          <!--          type="info"-->
          <!--          icon="el-icon-delete"-->
          <!--          @click="batchDelete"-->
          <!--        >批量删除</el-button>-->
      </div>
    </div>
    <!--表格渲染-->
    <el-table v-loading="loading" ref="multipleTable" :data="data" size="small" border style="width: 100%;" @cell-click="clickCell" @sort-change="sortChange">
      <el-table-column type="selection" align="center" />
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column prop="orderSn" label="销售单号"/>
      <el-table-column prop="customerName" label="客户名称"/>
      <el-table-column prop="userName" label="销售员"/>
      <el-table-column prop="occurTime" label="销售时间">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.occurTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="totalAmountStr" label="销售总金额(元)"/>
      <el-table-column prop="status" label="状态">
        <template slot-scope="scope">
          <div v-for="item in dict.salesOrder_status" :key="item.id">
            <el-tag v-if="scope.row.status.toString() === item.value" :type="scope.row.status ? '' : 'info'">{{ item.label }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="outboundStatus" label="出库状态">
        <template slot-scope="scope">
          <div v-for="item in dict.outbound_status" :key="item.id">
            <el-tag v-if="scope.row.outboundStatus.toString() === item.value" :type="scope.row.outboundStatus ? '' : 'info'">{{ item.label }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="paymentStatus" label="收款状态">
        <template slot-scope="scope">
          <div v-for="item in dict.payment_status" :key="item.id">
            <el-tag v-if="scope.row.paymentStatus.toString() === item.value" :type="scope.row.paymentStatus ? '' : 'info'">{{ item.label }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="100px" align="center">
        <template slot-scope="scope">
          <el-button v-if="checkPermission(['ADMIN', 'SALESORDER_SELECT'])" size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row)" >查看</el-button>
          <el-button v-if="checkPermission(['ADMIN','SALESORDER_EDIT']) && scope.row.status === 0" size="mini" type="primary" style="margin:5px 0 5px 0;" @click="edit(scope.row)" >编辑</el-button>
          <el-popover
            v-if="checkPermission(['ADMIN', 'SALESORDER_DELETE']) && scope.row.status === 0 "
            :ref="scope.row.id"
            placement="top"
            width="180">
            <p>确定删除本条数据吗？</p>
            <div style="text-align: right; margin: 0">
              <el-button size="mini" type="text" @click="$refs[scope.row.id].doClose()">取消</el-button>
              <el-button :loading="delLoading" type="primary" size="mini" @click="subDelete(scope.row.id)">确定</el-button>
            </div>
            <el-button slot="reference" type="info" size="mini" >删除</el-button>
          </el-popover>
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
  </div>
</template>

<script>
import checkPermission from '@/utils/permission'
import initData from '@/mixins/initData'
import { del, batchDelete } from '@/api/wms/salesOrder'
import { parseTime } from '@/utils/index'
import initDict from '@/mixins/initDict'
export default {
  name: 'SalesOrder',
  mixins: [initData, initDict],
  data() {
    return {
      refreshOnReturn: false, delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false,
      occurTimeBegin: '', occurTimeEnd: '', isValidateStatus: 0
    }
  },
  created() {
    this.occurTimeBegin = this.$route.query.beginDate
    this.occurTimeEnd = this.$route.query.endDate
    this.isValidateStatus = this.$route.query.isValidateStatus
    console.log(this.occurTimeBegin, this.occurTimeEnd)
    this.$nextTick(() => {
      this.init()
      this.getDict('salesOrder_status')
      this.getDict('outbound_status')
      this.getDict('payment_status')
    })
  },
  deactivated() {
    this.refreshOnReturn = true
  },
  activated() {
    if (this.refreshOnReturn) {
      this.refreshOnReturn = false
      this.init().catch(() => {})
    }
  },
  methods: {
    parseTime,
    checkPermission,
    beforeInit() {
      this.url = 'adminapi/salesOrder/salesOrderList'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, occurTimeBegin: this.occurTimeBegin, isValidateStatus: this.isValidateStatus, occurTimeEnd: this.occurTimeEnd, sort }
      if (query.orderSn) { this.params['orderSn'] = query.orderSn }
      if (query.userName) { this.params['userName'] = query.userName }
      if (query.customerName) { this.params['customerName'] = query.customerName }
      if (query.status) { this.params['status'] = query.status }
      if (query.outboundStatus) { this.params['outboundStatus'] = query.outboundStatus }
      if (query.paymentStatus) { this.params['paymentStatus'] = query.paymentStatus }
      if (query.searchText) { this.params['searchText'] = query.searchText }
      return true
    },
    batchDelete() {
      const selections = this.$refs.multipleTable.selection
      if (!selections || !selections.length) {
        this.$myWarningNotify('请先选择要删除的行')
        return
      }

      const ids = selections.map(item => item.id)

      this.$confirm('您确定批量删除吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.batchDeleteLoading = true
        batchDelete(ids).then(res => {
          this.batchDeleteLoading = false
          this.init()
          this.$mySuccessNotify('批量删除成功')
        }).catch(err => {
          this.batchDeleteLoading = false
        })
      })
    },
    subDelete(id) {
      this.delLoading = true
      del(id).then(res => {
        this.delLoading = false
        this.$refs[id].doClose()
        this.init()
        this.$mySuccessNotify('删除成功')
      }).catch(err => {
        this.delLoading = false
        this.$refs[id].doClose()
      })
    },
    add() {
      this.$router.push(`/salesOrderSelf/salesOrderInfo`)
    },
    detail(data) {
      this.$router.push(`/salesOrderSelf/salesOrderInfo?id=${data.id}&isReadOnly=true`)
    },
    edit(data) {
      this.$router.push(`/salesOrderSelf/salesOrderInfo?id=${data.id}`)
    },
    clickCell(row, column, cell, event) {
      if (column.label === '操作') {
        return
      }
      if (!checkPermission(['ADMIN', 'SALESORDER_EDIT'])) {
        this.detail(row)
      } else {
        this.detail(row)
      }
    },
    showEditForm(data) {
      this.isAdd = false
      const _this = this.$refs.form
      _this.form = {
        id: data.id,
        orderSn: data.orderSn,
        userId: data.userId,
        userName: data.userName,
        occurTime: data.occurTime,
        relateContractId: data.relateContractId,
        relateContractName: data.relateContractName,
        customerId: data.customerId,
        customerName: data.customerName,
        isMiddleman: data.isMiddleman,
        middlemanId: data.middlemanId,
        isForeignTradeCop: data.isForeignTradeCop,
        foreignTradeCopName: data.foreignTradeCopName,
        middlemanName: data.middlemanName,
        foreignTradeCopId: data.foreignTradeCopId,
        status: data.status,
        outboundStatus: data.outboundStatus,
        paymentStatus: data.paymentStatus,
        remark: data.remark,
        sortBy: data.sortBy,
        updateTime: data.updateTime,
        createUserName: data.createUserName,
        updateUserName: data.updateUserName,
        tenantId: data.tenantId,
        deptId: data.deptId,
        companyId: data.companyId,
        payDay: data.payDay,
        packNumber: data.packNumber,
        companyDto: data.companyDto || {}
      }
      _this.dialog = true
    },
    sortChange({ column, prop, order }) {
      if (order && order === 'ascending') {
        this.query.sort = `t.${prop} asc`
      }
      if (order && order === 'descending') {
        this.query.sort = `t.${prop} desc`
      }
      if (!order) {
        this.query.sort = `t.id desc`
      }

      this.page = 1
      this.init()
    }
  }
}
</script>

<style scoped>

</style>
