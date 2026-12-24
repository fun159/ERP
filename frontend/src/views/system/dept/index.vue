<template>
  <div class="app-container">
    <div class="head-container">
      <!-- 搜索 -->
      <el-input v-model="query.name" size="small" clearable placeholder="输入名称" style="width: 200px;" class="filter-item" @keyup.enter.native="toQuery"/>
      <el-date-picker
        v-model="query.createTime"
        :default-time="['00:00:00','23:59:59']"
        type="daterange"
        range-separator="至"
        size="small"
        class="filter-item"
        value-format="yyyy-MM-dd HH:mm:ss"
        start-placeholder="开始日期"
        end-placeholder="结束日期"
      />
      <el-input v-model="query.remark" size="small" clearable placeholder="输入备注" style="width: 200px;" class="filter-item" @keyup.enter.native="toQuery"/>
      <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      <!-- 新增 -->
      <div style="display: inline-block;margin: 0px 2px; float:right">
        <el-button
          v-if="checkPermission(['ADMIN', 'DEPT_ADD'])"
          class="filter-item"
          size="mini"
          type="primary"
          icon="el-icon-plus"
          @click="add">新增</el-button>
      </div>
    </div>
    <!--表格渲染-->
    <el-table
      v-loading="loading"
      ref="multipleTable"
      :data="data"
      :tree-props="{children: 'children', hasChildren: 'hasChildren'}"
      default-expand-all
      row-key="id"
      size="small"
      border
      style="width: 100%;"
      @cell-click="clickCell"
      @sort-change="sortChange">
      <el-table-column type="selection" align="center" />
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column prop="name" label="名称"/>
      <!--      <el-table-column prop="level"  label="层级"/>-->
      <el-table-column prop="remark" label="备注"/>
      <el-table-column prop="createTime" label="创建时间">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200px" align="center">
        <template slot-scope="scope">
          <el-button size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row)" >查看</el-button>
          <el-button v-permission="['ADMIN','DEPT_EDIT']" size="mini" type="primary" style="margin-left: 0;" @click="edit(scope.row)" >编辑</el-button>
          <el-popover
            v-if="checkPermission(['ADMIN', 'DEPT_DELETE'])"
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
    <eForm ref="form" :sup_this="this" :is-add="isAdd" :is-read-only="readOnly" />
  </div>
</template>

<script>
import checkPermission from '@/utils/permission'
import initData from '@/mixins/initData'
import { del, batchDelete } from '@/api/sys/dept'
import { parseTime } from '@/utils/index'
import eForm from './form'
export default {
  components: { eForm },
  mixins: [initData],
  data() {
    return {
      delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false
    }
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
      this.url = 'adminapi/dept/tree'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort }
      if (query.name) { this.params['name'] = query.name }
      if (query.level) { this.params['level'] = query.level }
      if (query.remark) { this.params['remark'] = query.remark }
      if (query.createTime) {
        this.params['startTime'] = query.createTime[0]
        this.params['endTime'] = query.createTime[1]
      }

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
      this.$refs.form.getDepts()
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
      if (checkPermission(['ADMIN', 'DEPT_EDIT'])) {
        this.edit(row)
      } else {
        this.detail(row)
      }
    },
    showEditForm(data) {
      this.isAdd = false
      this.$refs.form.getDepts()
      const _this = this.$refs.form
      _this.form = {
        id: data.id,
        code: data.code,
        pid: data.pid,
        name: data.name,
        level: data.level,
        sortBy: data.sortBy,
        remark: data.remark,
        isDeleted: data.isDeleted,
        firstPinyin: data.firstPinyin,
        fullPinyin: data.fullPinyin,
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
