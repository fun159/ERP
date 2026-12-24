<template>
  <div class="app-container">
    <div class="head-container">
      <!-- 搜索 -->
      <el-select v-model="query.storehouseId" placeholder="查询仓库" class="filter-item" clearable @clear="toQuery" @change="toQuery">
        <el-option v-for="item in storehouseListData" :key="item.id" :label="item.name" :value="item.id"/>
      </el-select>
      <!--      <el-input v-model="query.storehouseName" clearable placeholder="输入仓库名称" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>-->
      <el-input v-model="query.goodsSn" clearable placeholder="输入货号" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <el-input v-model="query.goodsName" clearable placeholder="输入商品名称" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <!--      <el-input v-model="query.batchSn" clearable placeholder="输入批次号" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>-->
      <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      <el-button class="filter-item" size="mini" type="success" @click="downloadTemplate">导出</el-button>

    </div>
    <!--表格渲染-->
    <el-table v-loading="loading" ref="multipleTable" :data="data" size="small" border style="width: 100%;" @cell-click="clickCell" @sort-change="sortChange">
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column prop="storehouseName" label="仓库名称"/>
      <el-table-column prop="goodsSn" label="货号"/>
      <el-table-column prop="goodsName" label="商品名称"/>
      <el-table-column prop="barcode" label="条码"/>
      <el-table-column prop="specification" label="规格"/>
      <el-table-column prop="stock" label="总库存">
        <template slot-scope="scope">
          <div v-if="scope.row.alertStockThreshold">
            <span v-if="scope.row.stock < scope.row.alertStockThreshold" :style="{color:'red',fontWeight:'800'}">
              {{ scope.row.stock }}
              <el-tooltip :content="'设置的预警值为:' + `${scope.row.alertStockThreshold}`" class="item" effect="dark" placement="top">
                <i class="el-icon-s-opportunity" style="font-size: 16px;"/>
              </el-tooltip>
            </span>
            <span v-if="scope.row.stock > scope.row.alertStockThreshold && scope.row.stock !== 0" :style="{color:'#00FF00',fontWeight:'800'}">
              {{ scope.row.stock }}
            </span>
          </div>
          <span v-else>{{ scope.row.stock }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="250px" align="center">
        <template slot-scope="scope">
          <el-button v-if="checkPermission(['ADMIN','STOCKPILE_EDIT'])" size="mini" type="success" style="margin-left: 0;" @click.stop="showEditStockForm(scope.row)">修改库存</el-button>
          <el-button size="mini" type="success" style="margin-left: 0;" @click.stop="goChangeRecord(scope.row)">变更记录</el-button>
          <el-button size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row)" >查看</el-button>
        </template>
      </el-table-column>
    </el-table>
    <eForm ref="form" :sup_this="this" :is-add="isAdd" :is-read-only="readOnly" />
    <editStock ref="editStockform" :sup_this="this" />

    <!--分页组件-->
    <el-pagination
      :total="total"
      :current-page="page"
      style="margin-top: 8px;"
      layout="total, prev, pager, next, sizes"
      @size-change="sizeChange"
      @current-change="pageChange"/>
    <div style="display:flex;float: right;justify-content: center;align-items: center">
      <span>状态：</span>
      <div style="width: 10px;height: 10px;background: #00FF00;display: inline-block;margin-right: 5px;"/>
      <span style="margin-right: 5px;">足够</span>
      <!--      <div style="width: 10px;height: 10px;background: red;display: inline-block;margin-right: 5px;"></div>-->
      <i class="el-icon-s-opportunity" style="font-size: 16px;color: red"/>
      <span style="margin-right: 5px;">不足</span>
      <div style="width: 10px;height: 10px;background: black;display: inline-block;margin-right: 5px;"/>
      <span style="margin-right: 5px;">未设置预警值</span>
    </div>
  </div>
</template>

<script>
import checkPermission from '@/utils/permission'
import { list as storehouseList } from '@/api/maindata/storehouse'
import initData from '@/mixins/initData'
import { del, batchDelete } from '@/api/wms/stockpile'
import { parseTime } from '@/utils/index'
import eForm from './form'
import editStock from './editStock'
import { downFile } from '@/api/manage'
export default {
  name: 'Stockpile',
  components: { eForm, editStock },
  mixins: [initData],
  data() {
    return {
      delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false, storehouseListData: []
    }
  },
  created() {
    this.getStorehouseList()
    this.$nextTick(() => {
      this.init()
    })
  },
  methods: {
    parseTime,
    checkPermission,
    beforeInit() {
      this.url = 'adminapi/stockpile/stockpileList'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort }
      if (query.storehouseId) { this.params['storehouseId'] = query.storehouseId }
      if (query.goodsSn) { this.params['goodsSn'] = query.goodsSn }
      if (query.goodsName) { this.params['goodsName'] = query.goodsName }
      if (query.batchSn) { this.params['batchSn'] = query.batchSn }
      if (query.specification) { this.params['specification'] = query.specification }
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
    getStorehouseList() {
      storehouseList({ page: 1, size: 1000 }).then(res => {
        this.storehouseListData = res.list
      }).catch(err => {
        console.log(err)
        console.log('请求仓库失败')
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
    detail(data) {
      this.readOnly = true
      this.showEditForm(data)
    },
    clickCell(row, column, cell, event) {
      this.detail(row)
    },
    showEditForm(data) {
      this.isAdd = false
      const _this = this.$refs.form
      _this.form = {
        id: data.id,
        storehouseId: data.storehouseId,
        storehouseName: data.storehouseName,
        spuId: data.spuId,
        goodsSn: data.goodsSn,
        goodsName: data.goodsName,
        batchSn: data.batchSn,
        batchTime: data.batchTime,
        goodsUnit: data.goodsUnit,
        skuSn: data.skuSn,
        barcode: data.barcode,
        specification: data.specification,
        stock: data.stock,
        remark: data.remark,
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
    },
    goChangeRecord(data) {
      this.$router.push(`/stockpileLog/index?id=${data.spuId}`)
    },
    showEditStockForm(data) {
      const _this = this.$refs.editStockform
      _this.form = {
        id: data.id,
        stock: data.stock
      }
      _this.dialog = true
    },
    downloadTemplate() {
      const templateName = '商品库存.xlsx'
      downFile('/adminapi/stockpile/export', {}).then(res => {
        if (typeof window.navigator.msSaveBlob !== 'undefined') {
          window.navigator.msSaveBlob(new Blob([res.data]), templateName)
        } else {
          const url = window.URL.createObjectURL(new Blob([res.data]))
          const link = document.createElement('a')
          link.style.display = 'none'
          link.href = url
          link.setAttribute('download', templateName)
          document.body.appendChild(link)
          link.click()
          document.body.removeChild(link) // 下载完成移除元素
          window.URL.revokeObjectURL(url) // 释放掉blob对象
        }
        this.$notify({
          title: '导出成功',
          type: 'success',
          duration: 2500
        })
      })
    }
  }
}
</script>

<style scoped>

</style>
