<template>
  <div class="app-container">
    <div class="head-container">
      <!-- 搜索 -->
      <el-input v-model="query.orderSn" clearable placeholder="输入生产单号" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <el-input v-model="query.producer" clearable placeholder="输入生产员姓名" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <el-select v-model="status" clearable placeholder="状态" class="filter-item" style="width: 90px" @change="toQuery">
        <el-option
          v-for="item in dict['productPlan_status']"
          :key="item.label"
          :label="item.label"
          :value="parseInt(item.value)"/>
      </el-select>
      <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      <!-- 新增 -->
      <div style="display: inline-block;margin: 0px 2px; float:right">
        <el-button
          v-if="checkPermission(['ADMIN', 'PRODUCTPLAN_ADD'])"
          class="filter-item"
          size="mini"
          type="primary"
          icon="el-icon-plus"
          @click="add">新增</el-button>
          <!--        <el-button-->
          <!--          v-if="checkPermission(['ADMIN', 'PRODUCTPLAN_DELETE'])"-->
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
      <el-table-column prop="orderSn" label="生产单号"/>
      <el-table-column prop="producer" label="生产员"/>
      <el-table-column prop="planTime" label="计划时间">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.planTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="totalAmount" label="总金额"/>
      <el-table-column prop="status" label="状态">
        <template slot-scope="scope">
          <div v-for="item in dict.productPlan_status" :key="item.id">
            <el-tag v-if="scope.row.status.toString() === item.value" :type="scope.row.status ? '' : 'info'">{{ item.label }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="outboundStatus" label="出库状态">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.outboundStatus===1" >已出库</el-tag>
          <el-tag v-else >未出库</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="sortBy" sortable="custom" label="排序"/>
      <el-table-column prop="createTime" sortable="custom" label="创建时间">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="100px" align="center">
        <template slot-scope="scope">
          <el-button v-if="checkPermission(['ADMIN', 'PRODUCTPLAN_SELECT'])" size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row, planReadOnly)" >查看</el-button>
          <el-button v-if="checkPermission(['ADMIN','PRODUCTPLAN_EDIT']) && scope.row.status === 0" size="mini" type="primary" style="margin:5px 0 5px 0;" @click="edit(scope.row)" >编辑</el-button>
          <el-popover
            v-if="checkPermission(['ADMIN', 'PRODUCTPLAN_DELETE']) && scope.row.status === 0"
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
import { del, batchDelete } from '@/api/wms/productPlan'
import { parseTime } from '@/utils/index'
import initDict from '@/mixins/initDict'
import eForm from './form'
export default {
  name: 'ProductPlan',
  components: { eForm },
  mixins: [initData, initDict],
  data() {
    return {
      delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false, planReadOnly: true,
      status: null
    }
  },
  created() {
    this.$nextTick(() => {
      this.init()
      this.getDict('YES_NO')
      this.getDict('productPlan_status')
    })
  },
  methods: {
    parseTime,
    checkPermission,
    beforeInit() {
      this.url = 'adminapi/productPlan/productPlanList'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort, status: this.status }
      if (query.orderSn) { this.params['orderSn'] = query.orderSn }
      if (query.producer) { this.params['producer'] = query.producer }
      // if (query.status) { this.params['status'] = query.status }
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
      this.$router.push(`/productPlan/addProductPlan`)
    },
    detail(data, planReadOnly) {
      // this.readOnly = true
      // this.showEditForm(data)
      this.$router.push(`/productPlan/addProductPlan?id=${data.id}&isReadOnly=${planReadOnly}`)
    },
    edit(data) {
      // this.readOnly = false
      // this.showEditForm(data)
      this.$router.push(`/productPlan/addProductPlan?id=${data.id}`)
    },
    clickCell(row, column, cell, event) {
      if (column.label === '操作') {
        return
      }
      if (checkPermission(['ADMIN', 'PRODUCTPLAN_EDIT'])) {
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
        producerId: data.producerId,
        producer: data.producer,
        planTime: data.planTime,
        status: data.status,
        remark: data.remark,
        sortBy: data.sortBy,
        firstPinyin: data.firstPinyin,
        fullPinyin: data.fullPinyin,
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
