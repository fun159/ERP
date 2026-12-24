<template>
  <div class="app-container">
    <div class="head-container">
      <!-- 搜索 -->
      <el-input v-model="query.accountType" clearable placeholder="输入账户类型" style="width: 200px;" class="filter-item" @keyup.enter.native="toQuery"/>
      <!--      <el-input v-model="query.operateTime" clearable placeholder="输入操作时间" style="width: 200px;" class="filter-item" @keyup.enter.native="toQuery"/>-->
      <el-date-picker
        v-model="query.operateTime"
        :default-time="['00:00:00','23:59:59']"
        type="daterange"
        range-separator="至"
        size="small"
        class="filter-item"
        value-format="yyyy-MM-dd HH:mm:ss"
        start-placeholder="开始日期"
        end-placeholder="结束日期"
      />
      <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      <!-- 新增 -->
      <!--      <div style="display: inline-block;margin: 0px 2px; float:right">-->
      <!--        <el-button-->
      <!--          v-if="checkPermission(['ADMIN', 'CAPITALACCOUNTLOG_ADD'])"-->
      <!--          class="filter-item"-->
      <!--          size="mini"-->
      <!--          type="primary"-->
      <!--          icon="el-icon-plus"-->
      <!--          @click="add">新增</el-button>-->
      <!--        <el-button-->
      <!--          v-if="checkPermission(['ADMIN', 'CAPITALACCOUNTLOG_DELETE'])"-->
      <!--          class="filter-item"-->
      <!--          size="mini"-->
      <!--          type="info"-->
      <!--          icon="el-icon-delete"-->
      <!--          @click="batchDelete"-->
      <!--        >批量删除</el-button>-->
      <!--      </div>-->
    </div>
    <!--表格渲染-->
    <el-table v-loading="loading" ref="multipleTable" :data="data" size="small" border style="width: 100%;" @cell-click="clickCell" @sort-change="sortChange">
      <el-table-column type="selection" align="center" />
      <el-table-column type="index" label="序号" align="center" />
      <!--      <el-table-column prop="accountName" label="账户名称"/>-->
      <el-table-column prop="accountType" label="账户类型">
        <template slot-scope="scope">
          <div v-for="item in dict.capital_account_type" :key="item.id">
            <el-tag v-if="scope.row.accountType.toString() === item.value" :type="scope.row.accountType ? '' : 'info'">{{ item.label }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="changeAmount" label="变更金额"/>
      <el-table-column prop="balance" label="变更后余额"/>
      <el-table-column prop="operateType" label="增加_减少">
        <template slot-scope="scope">
          <div v-for="item in dict.add_sub" :key="item.id">
            <el-tag v-if="scope.row.operateType.toString() === item.value" :type="scope.row.operateType ? '' : 'info'">{{ item.label }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="operateTime" label="操作时间">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.operateTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="remark" label="备注"/>
      <!--      <el-table-column label="操作" width="200px" align="center">-->
      <!--        <template slot-scope="scope">-->
      <!--          <el-button size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row)" >查看</el-button>-->
      <!--          <el-button v-permission="['ADMIN','CAPITALACCOUNTLOG_EDIT']" size="mini" type="primary" style="margin-left: 0;" @click="edit(scope.row)" >编辑</el-button>-->
      <!--          <el-popover-->
      <!--            v-if="checkPermission(['ADMIN', 'CAPITALACCOUNTLOG_DELETE'])"-->
      <!--            :ref="scope.row.id"-->
      <!--            placement="top"-->
      <!--            width="180">-->
      <!--            <p>确定删除本条数据吗？</p>-->
      <!--            <div style="text-align: right; margin: 0">-->
      <!--              <el-button size="mini" type="text" @click="$refs[scope.row.id].doClose()">取消</el-button>-->
      <!--              <el-button :loading="delLoading" type="primary" size="mini" @click="subDelete(scope.row.id)">确定</el-button>-->
      <!--            </div>-->
      <!--            <el-button slot="reference" type="info" size="mini" >删除</el-button>-->
      <!--          </el-popover>-->
      <!--        </template>-->
      <!--      </el-table-column>-->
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
import { del, batchDelete } from '@/api/maindata/capitalAccountLog'
import { parseTime } from '@/utils/index'
import initDict from '@/mixins/initDict'
import eForm from './form'
export default {
  components: { eForm },
  mixins: [initData, initDict],
  data() {
    return {
      delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false, id: ''
    }
  },
  created() {
    this.id = this.$route.query.id
    this.$nextTick(() => {
      this.init()
      this.getDict('capital_account_type')
      this.getDict('add_sub')
    })
  },
  methods: {
    parseTime,
    checkPermission,
    beforeInit() {
      this.url = 'adminapi/capitalAccountLog/capitalAccountLogList'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort, accountId: this.id }
      if (query.accountName) { this.params['accountName'] = query.accountName }
      if (query.accountType) { this.params['accountType'] = query.accountType }
      if (query.operateType) { this.params['operateType'] = query.operateType }
      if (query.operateTime) { this.params['operateTime'] = query.operateTime }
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
      if (checkPermission(['ADMIN', 'CAPITALACCOUNTLOG_EDIT'])) {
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
        accountId: data.accountId,
        accountName: data.accountName,
        accountType: data.accountType,
        changeAmount: data.changeAmount,
        balance: data.balance,
        operateType: data.operateType,
        operateTime: data.operateTime,
        relateId: data.relateId,
        remark: data.remark,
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
