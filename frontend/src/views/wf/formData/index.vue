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
    <el-table v-loading="loading" ref="multipleTable" :data="viewData" size="small" border style="width: 100%;" @cell-click="clickCell">
      <!--      <el-table-column type="selection" align="center" />-->
      <el-table-column type="index" label="序号" align="center" />
      <el-table-column v-for="(item, index) in formMetaList" :key="index" :prop="item.key" :label="item.title"/>
      <el-table-column label="操作" width="200px" align="center">
        <template slot-scope="scope">
          <el-button size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row)" >查看</el-button>
          <el-button v-permission="['ADMIN','BRAND_EDIT']" size="mini" type="primary" style="margin-left: 0;" @click="edit(scope.row)" >编辑</el-button>
          <el-popover
            v-if="checkPermission(['ADMIN', 'BRAND_DELETE'])"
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
    <!---->
    <el-pagination
      :total="total"
      :current-page="page"
      style="margin-top: 8px;"
      layout="total, prev, pager, next, sizes"
      @size-change="sizeChange"
      @current-change="pageChange"/>
      <!--    <el-dialog :visible.sync="dialogFormVisible" title="表单预览" append-to-body custom-class="form-design-main">-->
      <!--      <el-form-->
      <!--        ref=""-->
      <!--        :model="previewFormData"-->
      <!--        label-position="right"-->
      <!--        size="small"-->
      <!--      >-->
      <!--        <template v-for="(item, i) in formDesign.itemList">-->
      <!--          <custom-form :key="i" :item="item" :form-value="previewFormData" />-->
      <!--        </template>-->
      <!--        <el-form-item>-->
      <!--          <el-button type="primary" @click="submitForm('')">模拟提交表单</el-button>-->
      <!--        </el-form-item>-->
      <!--      </el-form>-->

      <!--      <div slot="footer" class="dialog-footer">-->
      <!--        <el-button @click="dialogFormVisible = false">取 消</el-button>-->
      <!--        <el-button type="primary" @click="dialogFormVisible = false">确 定</el-button>-->
      <!--      </div>-->
      <!--    </el-dialog>-->

  </div>

</template>

<script>
import checkPermission from '@/utils/permission'
import initData from '@/mixins/initData'
import { parseTime } from '@/utils/index'
import initDict from '@/mixins/initDict'
import { formMetaList, getFormDef } from '@/api/wf/formDef'
import { del, batchDelete, formData } from '@/api/wf/formData'
import eForm from './form'

export default {
  name: 'SalesOrder',
  components: { eForm },
  mixins: [initData, initDict],
  data() {
    return {
      delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false,
      formDefId: null, formMetaList: [], formDesign: {}

    }
  },
  computed: {
    viewData() {
      const rs = this.data.map(row => {
        const dataItem = {}
        for (const key in row) {
          const val = row[key]
          if (val instanceof Array) {
            // 如果是数级，映射成字符串
            dataItem[key] = val.map(valItem => (valItem.label)).join(',')
          } else {
            dataItem[key] = val
          }
        }
        return dataItem
      })
      return rs
    }
  },
  created() {
    this.$nextTick(() => {
      this.formDefId = this.$route.params.formDefId
      this.initFormDef()

      this.init()
    })
  },
  methods: {
    parseTime,
    checkPermission,
    beforeInit() {
      this.url = 'adminapi/formData/formDataList'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort, formDefId: this.$route.params.formDefId }
      if (query.name) { this.params['name'] = query.name }

      // 把表单表头显示出来
      this.getFormMetaList()

      return true
    },
    getFormMetaList() {
      formMetaList(this.$route.params.formDefId).then(res => {
        this.formMetaList = res
      })
    },

    initFormDef() {
      getFormDef(this.formDefId).then(res => {
        res.itemList = JSON.parse(res.metadata)
        this.formDesign = res
      })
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
      // 获取表单定义数据
      const _this = this.$refs.form
      _this.formDesign = this.formDesign
      _this.formDefId = this.formDefId
      _this.showPreview()
      _this.dialog = true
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
      if (checkPermission(['ADMIN', 'BRAND_EDIT'])) {
        this.edit(row)
      } else {
        this.detail(row)
      }
    },
    showEditForm(data) {
      this.isAdd = false
      const _this = this.$refs.form
      _this.formDesign = this.formDesign
      _this.formDefId = this.formDefId

      // 获取表单数据
      formData(data.id).then(res => {
        // res.formData = JSON.parse(res.formData)
        _this.formData = JSON.parse(res.formData)
        _this.showPreview()
        _this.id = data.id
        _this.dialog = true
      })
    }
  }
}
</script>

<style scoped>

</style>
