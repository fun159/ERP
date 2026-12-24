<template>
  <div class="app-container">
    <div class="head-container">
      <!-- 搜索 -->
      <el-input v-model="query.name" clearable placeholder="输入计划名称" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <el-input v-model="query.payType" clearable placeholder="输入收付方式" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <el-input v-model="query.settlementType" clearable placeholder="输入结算方式" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      <!-- 新增 -->
      <div style="display: inline-block;margin: 0px 2px; float:right">
        <el-button
          v-if="checkPermission(['ADMIN', 'CONTRACTPAYPLAN_ADD'])"
          class="filter-item"
          size="mini"
          type="primary"
          icon="el-icon-plus"
          @click="add">新增</el-button>
        <el-button
          v-if="checkPermission(['ADMIN', 'CONTRACTPAYPLAN_DELETE'])"
          class="filter-item"
          size="mini"
          type="info"
          icon="el-icon-delete"
          @click="batchDelete"
        >批量删除</el-button>
      </div>
    </div>
    <!--表格渲染-->
    <el-table v-loading="loading" ref="multipleTable" :data="data" size="small" border style="width: 100%;" @cell-click="clickCell" @sort-change="sortChange">
      <el-table-column type="selection" align="center" />
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column prop="contractId" label="合同id"/>
      <el-table-column prop="name" sortable="custom" label="计划名称"/>
      <el-table-column prop="settlementRate" label="结算比例"/>
      <el-table-column prop="settlementAmount" label="结算金额"/>
      <el-table-column prop="payType" sortable="custom" label="收付方式">
        <template slot-scope="scope">
          <div v-for="item in dict.pay_or_receive" :key="item.id">
            <el-tag v-if="scope.row.payType.toString() === item.value" :type="scope.row.payType ? '' : 'info'">{{ item.label }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="settlementTime" sortable="custom" label="结算日期">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.settlementTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="settlementType" sortable="custom" label="结算方式">
        <template slot-scope="scope">
          <div v-for="item in dict.payment_type" :key="item.id">
            <el-tag v-if="scope.row.settlementType.toString() === item.value" :type="scope.row.settlementType ? '' : 'info'">{{ item.label }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="sortBy" label="排序"/>
      <el-table-column prop="createTime" sortable="custom" label="创建时间">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200px" align="center">
        <template slot-scope="scope">
          <el-button size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row)" >查看</el-button>
          <el-button v-permission="['ADMIN','CONTRACTPAYPLAN_EDIT']" size="mini" type="primary" style="margin-left: 0;" @click="edit(scope.row)" >编辑</el-button>
          <el-popover
            v-if="checkPermission(['ADMIN', 'CONTRACTPAYPLAN_DELETE'])"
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
    <eForm ref="form" :sup_this="this" :is-add="isAdd" :is-read-only="readOnly" :dict="dict" />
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
import { del, batchDelete } from '@/api/contract/contractPayPlan'
import { parseTime } from '@/utils/index'
import initDict from '@/mixins/initDict'
import eForm from './form'
export default {
  name: 'ContractPayPlan',
  components: { eForm },
  mixins: [initData, initDict],
  data() {
    return {
      delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false
    }
  },
  created() {
    this.$nextTick(() => {
      this.init()
      this.getDict('pay_or_receive')
      this.getDict('payment_type')
    })
  },
  methods: {
    parseTime,
    checkPermission,
    beforeInit() {
      this.url = 'adminapi/contractPayPlan/contractPayPlanList'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort }
      if (query.name) { this.params['name'] = query.name }
      if (query.payType) { this.params['payType'] = query.payType }
      if (query.settlementType) { this.params['settlementType'] = query.settlementType }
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
      this.isAdd = true
      this.readOnly = false
      this.$refs.form.dialog = true
    },
    detail(data) {
      this.readOnly = true
      this.showEditForm(data)
    },
    edit(data) {
      this.readOnly = false
      this.showEditForm(data)
    },
    clickCell(row, column, cell, event) {
      if (column.label === '操作') {
        return
      }
      if (checkPermission(['ADMIN', 'CONTRACTPAYPLAN_EDIT'])) {
        this.edit(row)
      } else {
        this.detail(row)
      }
    },
    showEditForm(data) {
      this.isAdd = false
      const _this = this.$refs.form
      _this.form = {
        id: data.id,
        contractId: data.contractId,
        contractSn: data.contractSn,
        name: data.name,
        settlementRate: data.settlementRate,
        settlementAmount: data.settlementAmount,
        payType: data.payType,
        settlementTime: data.settlementTime,
        settlementType: data.settlementType,
        sortBy: data.sortBy,
        updateTime: data.updateTime,
        createUserName: data.createUserName,
        updateUserName: data.updateUserName,
        tenantId: data.tenantId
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
