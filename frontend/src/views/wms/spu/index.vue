<template>
  <div class="app-container">
    <div class="head-container">
      <!-- 搜索 -->
      <el-input v-model="query.name" clearable placeholder="输入商品名称" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <el-input v-model="query.goodsSn" clearable placeholder="输入货号" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
      <!--      <el-input v-model="query.brandId" clearable placeholder="输入品牌id" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>-->
      <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
      <!-- 新增 -->
      <div style="display: inline-block;margin: 0px 2px; float:right">
        <el-button
          v-if="checkPermission(['ADMIN', 'SPU_ADD'])"
          class="filter-item"
          size="mini"
          type="primary"
          icon="el-icon-plus"
          @click="add">新增</el-button>
        <el-button
          v-if="checkPermission(['ADMIN', 'SPU_ADD'])"
          class="filter-item"
          size="mini"
          type="primary"
          icon="el-icon-upload2"
          @click="doImport">导入</el-button>
        <el-button
          v-if="checkPermission(['ADMIN', 'SPU_DELETE'])"
          class="filter-item"
          size="mini"
          type="info"
          icon="el-icon-delete"
          @click="batchDelete"
        >批量删除</el-button>
      </div>
      <importExcel ref="importExcel"/>
    </div>
    <!--表格渲染-->
    <el-table v-loading="loading" ref="multipleTable" :data="data" size="small" border style="width: 100%;" @cell-click="clickCell" @sort-change="sortChange">
      <el-table-column type="selection" align="center" />
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column prop="name" label="商品图片">
        <template slot-scope="scope">
          <img v-if="scope.row.imgUrl" :src="scope.row.imgUrl" alt="" style="width: 50px;height: 50px">
        </template>
      </el-table-column>
      <el-table-column prop="name" label="商品名称"/>
      <el-table-column prop="brandName" label="品牌"/>
      <el-table-column prop="model" label="型号"/>
      <el-table-column prop="categoryName" label="类目"/>
      <el-table-column prop="goodsSn" label="货号"/>
      <el-table-column prop="goodsUnit" label="商品单位"/>
      <el-table-column label="操作" width="200px" align="center">
        <template slot-scope="scope">
          <el-button size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row, postReadOnly)" >查看</el-button>
          <el-button v-permission="['ADMIN','SPU_EDIT']" size="mini" type="primary" style="margin-left: 0;" @click="edit(scope.row)" >编辑</el-button>
          <el-popover
            v-if="checkPermission(['ADMIN', 'SPU_DELETE'])"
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
import { del, batchDelete } from '@/api/wms/spu'
import { parseTime } from '@/utils/index'
import eForm from './form'
import importExcel from '@/components/Excel/importExcel'

export default {
  name: 'Spu',
  components: { eForm, importExcel },
  mixins: [initData],
  data() {
    return {
      delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false, postReadOnly: true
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
      this.url = 'adminapi/spu/spuList'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort }
      if (query.name) { this.params['name'] = query.name }
      if (query.categoryId) { this.params['categoryId'] = query.categoryId }
      if (query.brandId) { this.params['brandId'] = query.brandId }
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
      // this.isAdd = true
      // this.readOnly = false
      // this.$refs.form.dialog = true
      this.$router.push(`/spu/addSpu`)
    },
    detail(data, readOnly) {
      // this.readOnly = true
      // this.showEditForm(data)
      this.$router.push(`/spu/addSpu?id=${data.id}&readOnly=${readOnly}`)
    },
    edit(data) {
      // this.readOnly = false
      // this.showEditForm(data)
      this.$router.push(`/spu/addSpu?id=${data.id}`)
    },
    clickCell(row, column, cell, event) {
      if (column.label === '操作') {
        return
      }
      if (checkPermission(['ADMIN', 'SPU_EDIT'])) {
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
        name: data.name,
        goodsUnit: data.goodsUnit,
        categoryId: data.categoryId,
        categoryName: data.categoryName,
        brandId: data.brandId,
        brandName: data.brandName,
        goodsSn: data.goodsSn,
        model: data.model,
        channel: data.channel,
        imgUrl: data.imgUrl,
        remark: data.remark,
        isDeleted: data.isDeleted,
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
    },
    doImport() {
      const importExcelUrl = '/adminapi/spu/importExcel'
      const templateName = 'goods.xls'

      const _this = this.$refs.importExcel
      _this.importXlsUrl = importExcelUrl
      _this.templateName = templateName
      _this.dialogVisible = true
    }
  }
}
</script>

<style scoped>

</style>
