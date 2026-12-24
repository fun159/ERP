<template>
  <div class="app-container">
    <div class="head-container">
      <!-- 搜索 -->
      <el-input v-model="query.name" clearable placeholder="输入名称" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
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
      </div>
    </div>
    <!--表格渲染-->
    <el-table v-loading="loading" ref="multipleTable" :data="data" size="small" border style="width: 100%;" @cell-click="clickCell">
      <el-table-column type="selection" align="center" />
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column prop="name" label="表单名称"/>
      <el-table-column prop="description" label="表单描述"/>
      <el-table-column prop="createDate" label="创建时间">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createDate) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200px" align="center">
        <template slot-scope="scope">
          <el-button v-permission="['ADMIN','SALESORDER_EDIT']" size="mini" type="primary" style="margin-left: 0;" @click="edit(scope.row)" >编辑</el-button>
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
import { mapGetters } from 'vuex'
import checkPermission from '@/utils/permission'
import initData from '@/mixins/initData'
import { parseTime } from '@/utils/index'
import initDict from '@/mixins/initDict'
export default {
  name: 'SalesOrder',
  mixins: [initData, initDict],
  data() {
    return {
      delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false
    }
  },
  computed: {
    ...mapGetters([
      'sidebar'
    ])
  },
  created() {
    this.$nextTick(() => {
      this.init()
    })
  },
  methods: {
    parseTime,
    checkPermission,
    beforeInit() {
      this.url = 'adminapi/formDef/formDefList'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort }
      if (query.name) { this.params['name'] = query.name }
      return true
    },
    add() {
      this.$router.push(`/wf/formDefInfo`)
      this.sidebar.opened = false
    },
    detail(data) {
      this.$router.push(`/wf/formDefInfo?id=${data.id}`)
    },
    edit(data) {
      this.$router.push(`/wf/formDefInfo?id=${data.id}`)
      this.sidebar.opened = false
    },
    clickCell(row, column, cell, event) {
      if (column.label === '操作') {
        return
      }
      if (checkPermission(['ADMIN', 'SALESORDER_EDIT'])) {
        this.edit(row)
      } else {
        this.detail(row)
      }
    }
  }
}
</script>

<style scoped>

</style>
