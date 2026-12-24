<template>
  <div class="app-container">
    <div class="head-container">
      <el-input v-model="query.goodsName" clearable placeholder="输入商品名称" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <el-input v-model="query.goodsSn" clearable placeholder="输入货号" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      <!--       新增-->
      <!--      <div style="display: inline-block;margin: 0px 2px; float:right">-->
      <!--        <el-button-->
      <!--          v-if="checkPermission(['ADMIN', 'STOCKPILELOG_ADD'])"-->
      <!--          class="filter-item"-->
      <!--          size="mini"-->
      <!--          type="primary"-->
      <!--          icon="el-icon-plus"-->
      <!--          @click="add">新增</el-button>-->
      <!--        <el-button-->
      <!--          v-if="checkPermission(['ADMIN', 'STOCKPILELOG_DELETE'])"-->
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
      <el-table-column prop="goodsSn" label="货号"/>
      <el-table-column prop="goodsName" label="商品名称"/>
      <el-table-column prop="batchSn" label="批次号"/>
      <el-table-column prop="goodsUnit" label="单位"/>
      <el-table-column prop="barcode" label="条码"/>
      <el-table-column prop="specification" label="规格"/>
      <el-table-column prop="changeStock" label="变更库存"/>
      <el-table-column prop="stock" label="变更后库存"/>
      <el-table-column prop="operateType" label="增加_减少">
        <template slot-scope="scope">
          <div v-for="item in dict.add_sub" :key="item.id">
            <el-tag v-if="scope.row.operateType.toString() === item.value" :type="scope.row.operateType ? '' : 'info'">{{ item.label }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <!--      <el-table-column prop="operateTime" sortable="custom" label="变更时间">-->
      <!--        <template slot-scope="scope">-->
      <!--          <span>{{ parseTime(scope.row.operateTime) }}</span>-->
      <!--        </template>-->
      <!--&lt;!&ndash;      </el-table-column>&ndash;&gt;-->
      <!--      <el-table-column prop="remark" label="备注"/>-->
      <el-table-column label="操作" width="200px" align="center">
        <template slot-scope="scope">
          <el-button size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row)" >查看</el-button>
          <el-button v-permission="['ADMIN','STOCKPILELOG_EDIT']" size="mini" type="primary" style="margin-left: 0;" @click="edit(scope.row)" >编辑</el-button>
          <el-popover
            v-if="checkPermission(['ADMIN', 'STOCKPILELOG_DELETE'])"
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
import { del, batchDelete } from '@/api/wms/stockpileLog'
import { parseTime } from '@/utils/index'
import initDict from '@/mixins/initDict'
import eForm from './form'
export default {
  name: 'StockpileLog',
  components: { eForm },
  mixins: [initData, initDict],
  data() {
    return {
      delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false, id: null
    }
  },
  created() {
    this.id = this.$route.query.id
    this.$nextTick(() => {
      this.init()
      this.getDict('add_sub')
    })
  },
  methods: {
    parseTime,
    checkPermission,
    beforeInit() {
      this.url = 'adminapi/stockpileLog/stockpileLogList'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort, spuId: this.id }
      if (query.goodsName) { this.params['goodsName'] = query.goodsName }
      if (query.goodsSn) { this.params['goodsSn'] = query.goodsSn }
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
      if (checkPermission(['ADMIN', 'STOCKPILELOG_EDIT'])) {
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
        stockpileId: data.stockpileId,
        storehouseId: data.storehouseId,
        storehouseName: data.storehouseName,
        spuId: data.spuId,
        goodsSn: data.goodsSn,
        goodsName: data.goodsName,
        batchSn: data.batchSn,
        goodsUnit: data.goodsUnit,
        skuSn: data.skuSn,
        barcode: data.barcode,
        specification: data.specification,
        changeStock: data.changeStock,
        stock: data.stock,
        operateType: data.operateType,
        operateTime: data.operateTime,
        relateId: data.relateId,
        remark: data.remark,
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
