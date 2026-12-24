<template>
  <div class="app-container">
    <div class="head-container">
      <!-- 搜索 -->
      <el-input v-model="query.name" clearable placeholder="输入账户名称" style="width: 200px;" class="filter-item" @keyup.enter.native="toQuery" @clear="toQuery"/>
      <el-select v-model="query.type" placeholder="请选择" class="filter-item" clearable @change="toQuery" @clear="toQuery">
        <el-option v-for="item in options" :key="item.label" :label="item.label" :value="item.value" />
      </el-select>
      <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      <!-- 新增 -->
      <div style="display: inline-block;margin: 0px 2px; float:right">
        <el-button
          v-if="checkPermission(['ADMIN', 'CAPITALACCOUNT_ADD'])"
          class="filter-item"
          size="mini"
          type="primary"
          icon="el-icon-plus"
          @click="add">新增</el-button>
        <el-button
          v-if="checkPermission(['ADMIN', 'CAPITALACCOUNT_DELETE'])"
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
      <el-table-column prop="name" label="账户名称"/>
      <el-table-column prop="balance" label="余额"/>
      <el-table-column prop="type" label="类型">
        <template slot-scope="scope">
          <div v-for="item in dict.capital_account_type" :key="item.id">
            <el-tag v-if="scope.row.type.toString() === item.value" :type="scope.row.type ? '' : 'info'">{{ item.label }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="initalBalance" label="期初余额"/>
      <el-table-column prop="cardNo" label="银行卡号"/>
      <el-table-column prop="cardName" label="开户名称"/>
      <el-table-column prop="cardBank" label="开户行"/>
      <el-table-column prop="currencyTypeId" label="币种">
        <template slot-scope="scope">
          {{ currencyTypeIdFilter(scope.row.currencyTypeId) }}
        </template>
      </el-table-column>
      <el-table-column prop="sortBy" label="排序"/>
      <el-table-column prop="createTime" label="创建时间">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="290px" align="center">
        <template slot-scope="scope">
          <el-button size="mini" type="success" @click="goChangeRecord(scope.row)">变更记录</el-button>
          <el-button size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row)" >查看</el-button>
          <el-button v-permission="['ADMIN','CAPITALACCOUNT_EDIT']" size="mini" type="primary" style="margin-left: 0;" @click="edit(scope.row)" >编辑</el-button>
          <el-popover
            v-if="checkPermission(['ADMIN', 'CAPITALACCOUNT_DELETE'])"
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
    <eForm ref="form" :sup_this="this" :currency-type-list="currencyTypeList" :is-add="isAdd" :is-read-only="readOnly" :dict="dict" />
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
import { del, batchDelete } from '@/api/maindata/capitalAccount'
import { parseTime } from '@/utils/index'
import { list as currencyTypeList } from '@/api/maindata/currencyType'

import initDict from '@/mixins/initDict'
import eForm from './form'
export default {
  name: 'CapitalAccount',
  components: { eForm },
  mixins: [initData, initDict],
  data() {
    return {
      delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false, currencyTypeList: [],
      options: [{
        value: '1',
        label: '微信'
      }, {
        value: '2',
        label: '支付宝'
      }, {
        value: '3',
        label: '银行卡'
      }, {
        value: '4',
        label: '现金'
      }]
    }
  },
  created() {
    this.getCurrencyTypeList()
    this.$nextTick(() => {
      this.init()
      this.getDict('capital_account_type')
    })
  },
  methods: {
    parseTime,
    checkPermission,
    beforeInit() {
      this.url = 'adminapi/capitalAccount/capitalAccountList'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort }
      if (query.name) { this.params['name'] = query.name }
      if (query.type) { this.params['type'] = query.type }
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
      if (checkPermission(['ADMIN', 'CAPITALACCOUNT_EDIT'])) {
        this.edit(row)
      } else {
        this.detail(row)
      }
    },
    getCurrencyTypeList() {
      currencyTypeList({ sort: 't.id desc' }).then(res => {
        // this.currencyTypeList = res.list
        this.currencyTypeList = res.list.map(item => ({
          id: item.id,
          name: item.name
        }))
      })
    },
    currencyTypeIdFilter(val) {
      if (!val) {
        return
      }
      return this.currencyTypeList.find(item => {
        return item.id === val
      }).name
    },
    showEditForm(data) {
      this.isAdd = false
      const _this = this.$refs.form
      _this.form = {
        id: data.id,
        name: data.name,
        balance: data.balance,
        type: data.type,
        initalBalance: data.initalBalance,
        cardNo: data.cardNo,
        cardName: data.cardName,
        cardBank: data.cardBank,
        sortBy: data.sortBy,
        isDeleted: data.isDeleted,
        firstPinyin: data.firstPinyin,
        fullPinyin: data.fullPinyin,
        updateTime: data.updateTime,
        currencyTypeId: data.currencyTypeId,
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
    },
    goChangeRecord(data) {
      console.log(123)
      this.$router.push(`/capitalAccountLog/index?id=${data.id}`)
    }
  }
}
</script>

<style scoped>

</style>
