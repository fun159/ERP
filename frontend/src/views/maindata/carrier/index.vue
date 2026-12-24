<template>
  <div class="app-container">
    <el-alert v-if="!canView" :closable="false" title="您没有查看承运商档案的权限" type="warning" show-icon/>
    <template v-else>
      <div class="head-container toolbar">
        <form class="filters" @submit.prevent="search">
          <el-input v-model.trim="query.name" clearable size="small" placeholder="承运商名称" @clear="search"/>
          <el-input v-model.trim="query.contactPeople" clearable size="small" placeholder="联系人" @clear="search"/>
          <el-input v-model.trim="query.phone" clearable size="small" placeholder="完整电话号码" @clear="search"/>
          <el-select v-model="query.status" clearable size="small" placeholder="全部状态" @change="search">
            <el-option :value="1" label="启用"/>
            <el-option :value="0" label="禁用"/>
          </el-select>
          <el-button size="mini" type="primary" icon="el-icon-search" native-type="submit">搜索</el-button>
          <el-button size="mini" @click="reset">重置</el-button>
        </form>
        <div class="actions">
          <el-button v-if="canAdd" size="mini" type="primary" icon="el-icon-plus" @click="$refs.form.open('add')">新增</el-button>
          <el-button v-if="canDelete" :disabled="!selectedIds.length || loading || deleting" size="mini" type="danger" plain icon="el-icon-delete" @click="remove()">
            批量删除{{ selectedIds.length ? ' (' + selectedIds.length + ')' : '' }}
          </el-button>
        </div>
      </div>

      <el-table v-loading="loading" :data="rows" :empty-text="emptyText" row-key="id" size="small" border stripe @selection-change="selectRows">
        <el-table-column v-if="canDelete" type="selection" width="44" align="center"/>
        <el-table-column :index="rowNumber" type="index" label="序号" width="54" align="center"/>
        <el-table-column prop="name" label="承运商名称" min-width="160" show-overflow-tooltip/>
        <el-table-column prop="contactPeople" label="联系人" min-width="98" show-overflow-tooltip/>
        <el-table-column prop="phone" label="电话" min-width="136" show-overflow-tooltip/>
        <el-table-column prop="address" label="地址" min-width="170" show-overflow-tooltip/>
        <el-table-column prop="status" label="状态" width="78" align="center">
          <template slot-scope="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'info'" size="mini">{{ row.status === 1 ? '启用' : '禁用' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="sortBy" label="排序" width="62" align="center"/>
        <el-table-column prop="createTime" label="创建时间" width="162"/>
        <el-table-column :width="canEdit && canDelete ? 156 : 110" :fixed="rows.length ? 'right' : false" label="操作" align="center">
          <template slot-scope="{ row }">
            <el-button type="text" size="small" @click="$refs.form.open('view', row.id)">查看</el-button>
            <el-button v-if="canEdit" type="text" size="small" @click="$refs.form.open('edit', row.id)">编辑</el-button>
            <el-button v-if="canDelete" :disabled="deleting" class="delete" type="text" size="small" @click="remove(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
        :total="total"
        :current-page="page"
        :page-size="size"
        :page-sizes="[10, 20, 50, 100]"
        layout="total, prev, pager, next, sizes"
        @size-change="changeSize"
        @current-change="load"/>
      <carrier-form ref="form" @saved="onSaved"/>
    </template>
  </div>
</template>

<script>
import checkPermission from '@/utils/permission'
import { list, del, batchDelete } from '@/api/maindata/carrier'
import CarrierForm from './form'

const emptyQuery = () => ({ name: '', contactPeople: '', phone: '', status: '' })

export default {
  name: 'Carrier',
  components: { CarrierForm },
  data() {
    return {
      query: emptyQuery(),
      filters: {},
      rows: [],
      selectedIds: [],
      page: 1,
      size: 10,
      total: 0,
      loading: false,
      deleting: false,
      failed: false,
      requestId: 0
    }
  },
  computed: {
    canView: () => checkPermission(['ADMIN', 'CARRIER_SELECT']),
    canAdd: () => checkPermission(['ADMIN', 'CARRIER_ADD']),
    canEdit: () => checkPermission(['ADMIN', 'CARRIER_EDIT']),
    canDelete: () => checkPermission(['ADMIN', 'CARRIER_DELETE']),
    emptyText() {
      if (this.failed) return '加载失败，请重新搜索'
      return Object.keys(this.filters).length ? '没有符合条件的承运商，请更换条件或重置' : '暂无承运商档案'
    }
  },
  created() {
    if (this.canView) this.load(1)
  },
  methods: {
    rowNumber(index) {
      return (this.page - 1) * this.size + index + 1
    },
    selectRows(rows) {
      this.selectedIds = rows.map(row => row.id)
    },
    reset() {
      this.query = emptyQuery()
      this.search()
    },
    search() {
      // 翻页沿用已提交的条件，禁用状态 0 也要传给后端。
      this.filters = {}
      Object.keys(this.query).forEach(key => {
        if (this.query[key] !== '') this.filters[key] = this.query[key]
      })
      this.load(1)
    },
    changeSize(size) {
      this.size = size
      this.load(1)
    },
    async load(page) {
      const requestId = ++this.requestId
      this.loading = true
      this.failed = false
      try {
        const result = await list({ ...this.filters, page, size: this.size, sort: 't.id desc' })
        // 快速切换查询条件时，只显示最后一次查询的结果。
        if (requestId !== this.requestId) return
        const lastPage = Math.max(1, Math.ceil(result.total / this.size))
        if (page > lastPage) return this.load(lastPage)
        this.page = page
        this.rows = result.list || []
        this.total = result.total
      } catch (error) {
        if (requestId !== this.requestId) return
        this.failed = true
        this.rows = []
        this.total = 0
        this.page = 1
      } finally {
        if (requestId === this.requestId) this.loading = false
      }
    },
    onSaved(mode) {
      if (mode === 'add') this.reset()
      else this.load(this.page)
    },
    async remove(row) {
      if (!this.canDelete || this.deleting || this.loading) return
      const ids = row ? [row.id] : this.selectedIds.slice()
      if (!ids.length) return
      const target = row ? '“' + row.name + '”' : '选中的 ' + ids.length + ' 家承运商'
      this.deleting = true
      try {
        await this.$confirm('确定删除' + target + '吗？删除后将不再显示在列表中。', '删除承运商', {
          confirmButtonText: '确定删除', cancelButtonText: '取消', type: 'warning'
        })
        if (row) await del(row.id)
        else await batchDelete(ids)
        this.$mySuccessNotify(row ? '删除成功' : '批量删除成功')
        await this.load(this.page)
      } catch (error) {
        // 取消确认时保留选择，请求错误由统一拦截器提示。
      } finally {
        this.deleting = false
      }
    }
  }
}
</script>

<style scoped>
.toolbar, .filters, .actions {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 8px;
}
.toolbar { justify-content: space-between; }
.toolbar .el-button + .el-button { margin-left: 0; }
.filters .el-input { width: 148px; }
.filters .el-input:first-child { width: 180px; }
.filters .el-select { width: 112px; }
.delete { color: #cf3c3c; }
/* 空表提示按可视区域居中，避免跟着整张表横向滚动。 */
.el-table >>> .el-table__empty-block {
  position: sticky;
  left: 0;
  max-width: 100%;
}
.el-table >>> .el-table__empty-text {
  width: 100%;
  padding: 10px;
  line-height: 1.6;
}
.el-pagination { margin-top: 12px; overflow-x: auto; }
</style>
