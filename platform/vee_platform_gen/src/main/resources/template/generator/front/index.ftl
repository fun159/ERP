<#--noinspection ALL-->
<template>
  <div class="app-container">
    <div class="head-container">
  <#if hasQuery>
    <!-- 搜索 -->
    <#if queryColumns??>
      <#list queryColumns as column>
        <#if column.dictName?? && column.dictName != ''>
      <el-select v-model="query.${column.changeColumnName}" clearable placeholder="<#if column.columnComment != ''>${column.columnComment}<#else>${column.changeColumnName}</#if>" class="filter-item" style="width: 90px" @change="toQuery">
        <el-option
          v-for="item in dict['${column.dictName}']"
          :key="item.label"
          :label="item.label"
          :value="<#if column.columnType == 'Integer'>parseInt(item.value)<#else>item.value</#if>"/>
      </el-select>
        <#else >
      <el-input v-model="query.${column.changeColumnName}" clearable placeholder="输入<#if column.columnComment != ''>${column.columnComment}<#else>${column.changeColumnName}</#if>" style="width: 200px;" class="filter-item" @clear="toQuery" @keyup.enter.native="toQuery"/>
        </#if>
      </#list>
    </#if>
      <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
  </#if>
      <!-- 新增 -->
      <div style="display: inline-block;margin: 0px 2px; float:right">
        <el-button
          v-if="checkPermission(['ADMIN', '${upperClassName}_ADD'])"
          class="filter-item"
          size="mini"
          type="primary"
          icon="el-icon-plus"
          @click="add">新增</el-button>
        <el-button
          v-if="checkPermission(['ADMIN', '${upperClassName}_DELETE'])"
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
<#if columns??>
  <#list columns as column>
  <#if column.columnShow = 'true'>
      <#if column.columnType == 'Timestamp'>
      <el-table-column prop="${column.changeColumnName}"<#if column.sortable == '1'> sortable="custom"</#if> label="<#if column.columnComment != ''>${column.columnComment}<#else>${column.changeColumnName}</#if>">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.${column.changeColumnName}) }}</span>
        </template>
      </el-table-column>
      <#elseif column.dictName?? && column.dictName != ''>
      <el-table-column prop="${column.changeColumnName}"<#if column.sortable == '1'> sortable="custom"</#if> label="<#if column.columnComment != ''>${column.columnComment}<#else>${column.changeColumnName}</#if>">
        <template slot-scope="scope">
          <div v-for="item in dict.${column.dictName}" :key="item.id">
            <el-tag v-if="scope.row.${column.changeColumnName}.toString() === item.value" :type="scope.row.${column.changeColumnName} ? '' : 'info'">{{ item.label }}</el-tag>
          </div>
        </template>
      </el-table-column>
      <#elseif column.formType == '6'>
      <el-table-column prop="${column.changeColumnName}"<#if column.sortable == '1'> sortable="custom"</#if> label="<#if column.columnComment != ''>${column.columnComment}<#else>${column.changeColumnName}</#if>">
        <template slot-scope="scope">
          <a v-if="scope.row.${column.changeColumnName}" :href="scope.row.${column.changeColumnName}" style="color: #42b983" target="_blank"><img :src="scope.row.${column.changeColumnName}" alt="点击打开" class="el-avatar"></a>
        </template>
      </el-table-column>
      <#else>
      <el-table-column prop="${column.changeColumnName}"<#if column.sortable == '1'> sortable="custom"</#if> label="<#if column.columnComment != ''>${column.columnComment}<#else>${column.changeColumnName}</#if>"/>
      </#if>
  </#if>
  </#list>
</#if>
      <el-table-column label="操作" width="200px" align="center">
        <template slot-scope="scope">
          <el-button size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row)" >查看</el-button>
          <el-button v-permission="['ADMIN','${upperClassName}_EDIT']" size="mini" type="primary" style="margin-left: 0;" @click="edit(scope.row)" >编辑</el-button>
          <el-popover
            v-if="checkPermission(['ADMIN', '${upperClassName}_DELETE'])"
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
    <#if dialogOrTab == 'dialog'>
    <eForm ref="form" :sup_this="this" :is-add="isAdd" :is-read-only="readOnly"<#if hasDict> :dict="dict"</#if> />
    </#if>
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
import { del, batchDelete } from '@/api/${moduleName}/${changeClassName}'
<#if hasTimestamp>
import { parseTime } from '@/utils/index'
</#if>
<#if hasDict>
import initDict from '@/mixins/initDict'
</#if>
<#if dialogOrTab == 'dialog'>
import eForm from './form'
</#if>
export default {
  name: '${className}',
  <#if dialogOrTab == 'dialog'>
  components: { eForm },
  </#if>
  mixins: [initData<#if hasDict>, initDict</#if>],
  data() {
    return {
      delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false
    }
  },
  created() {
    this.$nextTick(() => {
      this.init()
    <#if hasDict>
    <#list dictColumns as column>
      this.getDict('${column.dictName}')
    </#list>
    </#if>
    })
  },
  methods: {
  <#if hasTimestamp>
    parseTime,
  </#if>
    checkPermission,
    beforeInit() {
      this.url = 'adminapi/${changeClassName}/${changeClassName}List'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort }
  <#if hasQuery>
   <#if queryColumns??>
      <#list queryColumns as column>
      if (query.${column.changeColumnName}) { this.params['${column.changeColumnName}'] = query.${column.changeColumnName} }
      </#list>
   </#if>
  </#if>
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
  <#if dialogOrTab == 'dialog'>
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
  <#else>
    add() {
      this.$router.push(`/${changeClassName}Self/${changeClassName}Info`)
    },
    detail(data) {
      this.$router.push(`/${changeClassName}Self/${changeClassName}Info?id=<#noparse>${data.id}</#noparse>&isReadOnly=1`)
    },
    edit(data) {
      this.$router.push(`/${changeClassName}Self/${changeClassName}Info?id=<#noparse>${data.id}</#noparse>&isReadOnly=0`)
    },
  </#if>
    clickCell(row, column, cell, event) {
      if (column.label === '操作') {
        return
      }
      if (checkPermission(['ADMIN', '${upperClassName}_EDIT'])) {
        this.edit(row)
      } else {
        this.detail(row)
      }
    },
    showEditForm(data) {
      this.isAdd = false
      const _this = this.$refs.form
      _this.form = {
<#if columns??>
  <#list columns as column>
      <#if column.changeColumnName != 'createTime'>
        ${column.changeColumnName}: data.${column.changeColumnName}<#if column_has_next>,</#if>
      </#if>
  </#list>
</#if>
      }
      _this.dialog = true
    },
    sortChange({ column, prop, order }) {
      if (order && order === 'ascending') {
        this.query.sort = `<#noparse>t.${</#noparse>prop<#noparse>}</#noparse> asc`
      }
      if (order && order === 'descending') {
        this.query.sort = `<#noparse>t.${</#noparse>prop<#noparse>}</#noparse> desc`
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
