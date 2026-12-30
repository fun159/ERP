<template>
  <div class="app-container">
    <div class="head-container">
      <!-- 搜索 -->
      <el-input v-model="query.orderSn" clearable placeholder="输入单号" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <el-select v-model="status" clearable placeholder="状态" class="filter-item" style="width: 90px" @change="toQuery">
        <el-option
          v-for="item in dict['PURCHASEORDER_STATUS']"
          :key="item.label"
          :label="item.label"
          :value="parseInt(item.value)"/>
      </el-select>
      <el-select v-model="inboundStatus" clearable placeholder="入库状态" class="filter-item" style="width: 90px" @change="toQuery">
        <el-option
          v-for="item in dict['inbound_status']"
          :key="item.label"
          :label="item.label"
          :value="parseInt(item.value)"/>
      </el-select>
      <el-select v-model="paymentStatus" clearable placeholder="付款状态" class="filter-item" style="width: 90px" @change="toQuery">
        <el-option
          v-for="item in dict['collection_status']"
          :key="item.label"
          :label="item.label"
          :value="parseInt(item.value)"/>
      </el-select>
      <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      <!-- 新增 -->
      <div style="display: inline-block;margin: 0px 2px; float:right">
        <el-button
          v-if="checkPermission(['ADMIN', 'PURCHASEORDER_ADD'])"
          class="filter-item"
          size="mini"
          type="primary"
          icon="el-icon-plus"
          @click="add">新增</el-button>
          <!--        <el-button-->
          <!--          v-if="checkPermission(['ADMIN', 'PURCHASEORDER_DELETE'])"-->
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
      <el-table-column prop="orderSn" label="采购单号" width="150"/>
      <el-table-column prop="supplierName" label="供应商名称" />
      <el-table-column prop="userName" label="采购员" />
      <el-table-column prop="occurTime" label="采购时间" width="150">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.occurTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="inboundStatus" label="是否入库">
        <template slot-scope="scope">
          <span v-if="scope.row.inboundStatus === 1">已入库</span>
          <span v-else>未入库</span>
        </template>
      </el-table-column>
      <el-table-column prop="paymentStatus" label="是否付款">
        <template slot-scope="scope">
          <span v-if="scope.row.paymentStatus === 1">已付款</span>
          <span v-else>未付款</span>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态">
        <template slot-scope="scope">
          <div v-for="item in dict.PURCHASEORDER_STATUS" :key="item.id">
            <el-tag v-if="scope.row.status.toString() === item.value" :type="scope.row.status ? '' : 'info'">{{ item.label }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="100px" align="center">
        <template slot-scope="scope">
          <el-button v-if="checkPermission(['ADMIN', 'PURCHASEORDER_SELECT'])" size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row)" >查看</el-button>
          <el-button v-if="checkPermission(['ADMIN','PURCHASEORDER_EDIT']) && scope.row.status === 0" size="mini" type="primary" style="margin:5px 0 5px 0;" @click="edit(scope.row)" >编辑</el-button>
          <el-popover
            v-if="checkPermission(['ADMIN', 'PURCHASEORDER_DELETE']) && scope.row.status === 0 "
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
import initDict from '@/mixins/initDict'
import { del, batchDelete } from '@/api/wms/purchaseOrder'
import { parseTime } from '@/utils/index'
export default {
  name: 'PurchaseOrder',
  mixins: [initData, initDict],
  data() {
    return {
      refreshOnReturn: false, delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false, status: null,
      inboundStatus: null, paymentStatus: null
    }
  },
  created() {
    this.$nextTick(() => {
      this.init()
      // 加载数据字典
      this.getDict('order_status')
      this.getDict('enable_status')
      this.getDict('inbound_status')
      this.getDict('collection_status')
      this.getDict('PURCHASEORDER_STATUS')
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
      this.url = 'adminapi/purchaseOrder/purchaseOrderList'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort, status: this.status, inboundStatus: this.inboundStatus, paymentStatus: this.paymentStatus }
      if (query.orderSn) { this.params['orderSn'] = query.orderSn }
      if (query.userId) { this.params['userId'] = query.userId }
      if (query.userName) { this.params['userName'] = query.userName }
      if (query.supplierId) { this.params['supplierId'] = query.supplierId }
      if (query.supplierName) { this.params['supplierName'] = query.supplierName }
      if (query.remark) { this.params['remark'] = query.remark }
      // if (query.status) { this.params['status'] = query.status }
      // if (query.inboundStatus) { this.params['inboundStatus'] = query.inboundStatus }
      // if (query.paymentStatus) { this.params['paymentStatus'] = query.paymentStatus }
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
      this.$router.push(`/purchaseOrderSelf/purchaseOrderInfo`)
    },
    detail(data) {
      this.$router.push(`/purchaseOrderSelf/purchaseOrderInfo?id=${data.id}&isReadOnly=true`)
    },
    edit(data) {
      this.$router.push(`/purchaseOrderSelf/purchaseOrderInfo?id=${data.id}`)
    },
    clickCell(row, column, cell, event) {
      if (column.label === '操作') {
        return
      }
      if (checkPermission(['ADMIN', 'PURCHASEORDER_EDIT'])) {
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
        supplierId: data.supplierId,
        supplierName: data.supplierName,
        status: data.status,
        remark: data.remark,
        sortBy: data.sortBy,
        inboundStatus: data.inboundStatus,
        paymentStatus: data.paymentStatus,
        updateTime: data.updateTime,
        createUserName: data.createUserName,
        updateUserName: data.updateUserName,
        tenantId: data.tenantId,
        deptId: data.deptId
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
