<template>
  <div class="app-container">
    <div class="head-container">
      <!-- 搜索 -->
      <el-input v-model="query.contractSn" clearable placeholder="输入合同编号" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <el-input v-model="query.name" clearable placeholder="输入合同名称" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <el-select v-model="query.type" clearable placeholder="合同类别" class="filter-item" style="width: 140px" @change="toQuery">
        <el-option
          v-for="item in dict['contract_type']"
          :key="item.label"
          :label="item.label"
          :value="parseInt(item.value)"/>
      </el-select>
      <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      <!-- 新增 -->
      <div style="display: inline-block;margin: 0px 2px; float:right">
        <el-button
          v-if="checkPermission(['ADMIN', 'CONTRACT_ADD'])"
          class="filter-item"
          size="mini"
          type="primary"
          icon="el-icon-plus"
          @click="add">新增</el-button>
        <el-button
          v-if="checkPermission(['ADMIN', 'CONTRACT_DELETE'])"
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
      <el-table-column prop="name" label="合同名称"/>
      <el-table-column prop="contractSn" label="合同编号"/>
      <el-table-column prop="type" label="合同类别">
        <template slot-scope="scope">
          <div v-for="item in dict.contract_type" :key="item.id">
            <el-tag v-if="scope.row.type.toString() === item.value" :type="scope.row.type ? '' : 'info'">{{ item.label }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="userName" label="负责人"/>
      <el-table-column prop="status" label="状态">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status.toString() === '1'" >已发布</el-tag>
          <el-tag v-else type="danger" >草稿</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200px" align="center">
        <template slot-scope="scope">
          <el-button size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row, constractReadOnly)" >查看</el-button>
          <el-button v-permission="['ADMIN','CONTRACT_EDIT']" size="mini" type="primary" style="margin-left: 0;" @click="edit(scope.row)" >编辑</el-button>
          <el-popover
            v-if="checkPermission(['ADMIN', 'CONTRACT_DELETE'])"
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
import { del, batchDelete } from '@/api/contract/contract'
import { parseTime } from '@/utils/index'
import initDict from '@/mixins/initDict'
import eForm from './form'
export default {
  name: 'Contract',
  components: { eForm },
  mixins: [initData, initDict],
  data() {
    return {
      delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false, constractReadOnly: true
    }
  },
  created() {
    this.$nextTick(() => {
      this.init()
      this.getDict('contract_type')
    })
  },
  methods: {
    parseTime,
    checkPermission,
    beforeInit() {
      this.url = 'adminapi/contract/contractList'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort }
      if (query.contractSn) { this.params['contractSn'] = query.contractSn }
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
      // this.isAdd = true
      // this.readOnly = false
      // this.$refs.form.dialog = true
      this.$router.push(`/contract/addContract`)
    },
    detail(data, constractReadOnly) {
      // this.readOnly = true
      // this.showEditForm(data)
      this.$router.push(`/contract/addContract?id=${data.id}&constractReadOnly=${constractReadOnly}`)
    },
    edit(data) {
      // this.readOnly = false
      // this.showEditForm(data)
      this.$router.push(`/contract/addContract?id=${data.id}`)
    },
    clickCell(row, column, cell, event) {
      if (column.label === '操作') {
        return
      }
      if (checkPermission(['ADMIN', 'CONTRACT_EDIT'])) {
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
        contractSn: data.contractSn,
        name: data.name,
        type: data.type,
        totalAmount: data.totalAmount,
        payedAmount: data.payedAmount,
        shouldPayAmount: data.shouldPayAmount,
        deptId: data.deptId,
        deptName: data.deptName,
        userId: data.userId,
        userName: data.userName,
        partya: data.partya,
        partyb: data.partyb,
        partyaManager: data.partyaManager,
        partyaPhone: data.partyaPhone,
        partybManager: data.partybManager,
        partybPhome: data.partybPhome,
        receiveDeadline: data.receiveDeadline,
        signTime: data.signTime,
        contractContent: data.contractContent,
        phone: data.phone,
        status: data.status,
        firstPinyin: data.firstPinyin,
        fullPinyin: data.fullPinyin,
        updateTime: data.updateTime,
        createUserName: data.createUserName,
        updateUserName: data.updateUserName,
        tenantId: data.tenantId,
        deptId2: data.deptId2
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
