<template>
  <div class="app-container">
    <div class="head-container">
      <!-- 搜索 -->
      <el-input v-model="query.goodsName" clearable placeholder="输入商品名称" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      <!-- 新增 -->
      <div style="display: inline-block;margin: 0px 2px; float:right">
        <el-button
          v-if="checkPermission(['ADMIN', 'INVENTORYDETAIL_ADD'])"
          class="filter-item"
          size="mini"
          type="primary"
          icon="el-icon-plus"
          @click="add">新增</el-button>
        <el-button
          v-if="checkPermission(['ADMIN', 'INVENTORYDETAIL_DELETE'])"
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
      <el-table-column prop="inventorySn" label="盘点号"/>
      <el-table-column prop="inventoryId" label="盘点id"/>
      <el-table-column prop="storehouseId" label="所在仓库"/>
      <el-table-column prop="storehouseName" label="仓库名称"/>
      <el-table-column prop="spuId" label="spu_id"/>
      <el-table-column prop="goodsSn" label="货号"/>
      <el-table-column prop="goodsName" sortable="custom" label="商品名称"/>
      <el-table-column prop="barcode" label="条码"/>
      <el-table-column prop="specification" label="规格"/>
      <el-table-column prop="quantity1" label="盘点数量1"/>
      <el-table-column prop="unit1" label="单位1"/>
      <el-table-column prop="quantity2" label="盘点数量2"/>
      <el-table-column prop="unit2" label="单位2"/>
      <el-table-column prop="originQuantity" label="原库存"/>
      <el-table-column prop="different" label="盘盈/盘亏数量"/>
      <el-table-column prop="salesDiff" label="销售盘盈/亏金额"/>
      <el-table-column prop="costDiff" label="成本盘盈/亏金额"/>
      <el-table-column prop="type" sortable="custom" label="是否盘盈">
        <template slot-scope="scope">
          <div v-for="item in dict.YES_NO" :key="item.id">
            <el-tag v-if="scope.row.type.toString() === item.value" :type="scope.row.type ? '' : 'info'">{{ item.label }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200px" align="center">
        <template slot-scope="scope">
          <el-button size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row)" >查看</el-button>
          <el-button v-permission="['ADMIN','INVENTORYDETAIL_EDIT']" size="mini" type="primary" style="margin-left: 0;" @click="edit(scope.row)" >编辑</el-button>
          <el-popover
            v-if="checkPermission(['ADMIN', 'INVENTORYDETAIL_DELETE'])"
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
import { del, batchDelete } from '@/api/wms/inventoryDetail'
import initDict from '@/mixins/initDict'
import eForm from './form'
export default {
  name: 'InventoryDetail',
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
      this.getDict('YES_NO')
    })
  },
  methods: {
    checkPermission,
    beforeInit() {
      this.url = 'adminapi/inventoryDetail/inventoryDetailList'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort }
      if (query.goodsName) { this.params['goodsName'] = query.goodsName }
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
      if (checkPermission(['ADMIN', 'INVENTORYDETAIL_EDIT'])) {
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
        inventorySn: data.inventorySn,
        inventoryId: data.inventoryId,
        storehouseId: data.storehouseId,
        storehouseName: data.storehouseName,
        spuId: data.spuId,
        goodsSn: data.goodsSn,
        goodsName: data.goodsName,
        barcode: data.barcode,
        specification: data.specification,
        quantity1: data.quantity1,
        unit1: data.unit1,
        quantity2: data.quantity2,
        unit2: data.unit2,
        originQuantity: data.originQuantity,
        different: data.different,
        salesDiff: data.salesDiff,
        costDiff: data.costDiff,
        type: data.type,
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
