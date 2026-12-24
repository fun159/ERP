<template>
  <div class="app-container">
    <el-row :gutter="25">
      <el-col :xs="24" :sm="24" :md="24" :lg="16" :xl="16" style="background-color: #fff;">
        <div class="head-container">
          <!-- 搜索 -->
          <el-input v-model="query.name" clearable placeholder="输入名称" style="width: 200px;" class="filter-item" @keyup.enter.native="toQuery"/>
          <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
          <!-- 新增 -->
          <div style="display: inline-block;margin: 0px 2px; float:right">
            <el-button
              v-if="checkPermission(['ADMIN', 'TENANT_ADD'])"
              class="filter-item"
              size="mini"
              type="primary"
              icon="el-icon-plus"
              @click="add">新增</el-button>
            <el-button
              v-if="checkPermission(['ADMIN', 'TENANT_DELETE'])"
              class="filter-item"
              size="mini"
              type="info"
              icon="el-icon-delete"
              @click="batchDelete"
            >批量删除</el-button>
          </div>
        </div>
        <!--表格渲染-->
        <el-table v-loading="loading" ref="multipleTable" :data="data" highlight-current-row size="small" border style="width: 100%;" @cell-click="clickCell" @sort-change="sortChange" @current-change="handleCurrentChange">
          <el-table-column type="selection" align="center" />
          <el-table-column type="index" label="序号" align="center" />
          <el-table-column prop="code" label="编码"/>
          <el-table-column prop="name" label="名称"/>
          <el-table-column prop="mobile" label="手机号"/>
          <el-table-column prop="logo" label="公司logo">
            <template slot-scope="scope">
              <a v-if="scope.row.logo" :href="scope.row.logo" style="color: #42b983" target="_blank"><img :src="scope.row.logo" alt="点击打开" class="el-avatar"></a>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="200px" align="center">
            <template slot-scope="scope">
              <el-button size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row)" >查看</el-button>
              <el-button v-permission="['ADMIN','TENANT_EDIT']" size="mini" type="primary" style="margin-left: 0;" @click="edit(scope.row)" >编辑</el-button>
              <el-popover
                v-if="checkPermission(['ADMIN', 'TENANT_DELETE'])"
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
        <eForm ref="form" :sup_this="this" :is-add="isAdd" :is-read-only="readOnly" :dict="dict" @doInit="onInit"/>
        <!--分页组件-->
        <el-pagination
          :total="total"
          :current-page="page"
          style="margin-top: 8px;"
          layout="total, prev, pager, next, sizes"
          @size-change="sizeChange"
          @current-change="pageChange"/>
      </el-col>
      <el-col :xs="24" :sm="24" :md="24" :lg="8" :xl="8">
        <el-card class="box-card" shadow="never">
          <div slot="header" class="clearfix">
            <el-tooltip class="item" effect="dark" content="选择指定角色分配菜单" placement="top">
              <span class="role-span">菜单分配</span>
            </el-tooltip>
            <el-button
              v-permission="['ADMIN','ROLE_ALL','ROLE_EDIT']"
              :disabled="showBtn"
              icon="el-icon-check"
              size="mini"
              style="float: right; padding: 6px 9px"
              type="primary"
              @click="saveMenu">保存</el-button>
          </div>
          <el-tree
            ref="menu"
            :data="menus"
            :default-checked-keys="menuIds"
            :props="defaultProps"
            :show-checkbox="true"
            check-strictly
            accordion
            node-key="id"/>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import checkPermission from '@/utils/permission'
import { getMenusTree } from '@/api/menu'
import initData from '@/mixins/initData'
import { del, batchDelete, saveOrUpdateMenu } from '@/api/sys/tenant' // saveOrUpdateMenu
import { parseTime } from '@/utils/index'
import initDict from '@/mixins/initDict'
import eForm from './form'
export default {
  name: 'Tenant',
  components: { eForm },
  mixins: [initData, initDict],
  data() {
    return {
      defaultProps: {
        children: 'children',
        label: 'label'
      },
      delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false,
      menus: [], menuIds: [], id: '', showBtn: true
    }
  },
  created() {
    this.getMenus()
    this.$nextTick(() => {
      this.init()
      this.getDict('YES_NO')
      this.getDict('YES_NO')
    })
  },
  methods: {
    parseTime,
    checkPermission,
    getMenus() {
      this.showBtn = true
      getMenusTree().then(res => {
        this.menus = res
      })
    },
    clickCell(row, column, cell, event) {
      this.id = row.id
      this.menuIds = row.menuIdSet
      this.showBtn = false
    },
    handleCurrentChange(val) {
      if (val) {
        const _this = this
        // 清空权限与菜单的选中
        this.$refs.menu.setCheckedKeys([])
        // 保存当前的角色id
        this.id = val.id
        // 点击后显示按钮
        this.showBtn = false
        // 初始化
        this.menuIds = []
        // 菜单数据需要特殊处理
        _this.menuIds = val.menuIdSet
        console.log(val.menuIdSet)
      }
    },
    saveMenu() {
      const menusList = []
      const role = { tenantId: this.id, menuIds: menusList }
      // 得到半选的父节点数据，保存起来
      this.$refs.menu.getHalfCheckedNodes().forEach(function(data, index) {
        menusList.push(data.id)
      })
      // 得到已选中的 key 值
      this.$refs.menu.getCheckedKeys().forEach(function(data, index) {
        menusList.push(data)
      })
      console.log(menusList)
      saveOrUpdateMenu(role).then(res => {
        this.$mySuccessNotify('保存成功')
        this.init()
      }).catch(err => {
        console.log(err)
        this.$myErrorNotify('保存失败')
      })
    },
    beforeInit() {
      this.url = 'adminapi/tenant/tenantList'
      let sort = 't.id desc'
      const query = this.query || {}
      if (query.sort) { sort = query.sort }
      this.params = { page: this.page, size: this.size, sort }
      if (query.name) { this.params['name'] = query.name }
      if (query.industryName) { this.params['industryName'] = query.industryName }
      if (query.companyPhone) { this.params['companyPhone'] = query.companyPhone }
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
    showEditForm(data) {
      this.isAdd = false
      const _this = this.$refs.form
      _this.form = {
        id: data.id,
        code: data.code,
        name: data.name,
        logo: data.logo,
        industryId: data.industryId,
        industryName: data.industryName,
        address: data.address,
        companyPhone: data.companyPhone,
        delegate: data.delegate,
        isDeleted: data.isDeleted,
        payAccount: data.payAccount,
        isExperience: data.isExperience,
        isTrial: data.isTrial,
        expiredAt: data.expiredAt,
        payType: data.payType,
        sortBy: data.sortBy,
        remark: data.remark,
        mobile: data.mobile,
        firstPinyin: data.firstPinyin,
        fullPinyin: data.fullPinyin,
        updateTime: data.updateTime,
        createUserName: data.createUserName,
        updateUserName: data.updateUserName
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
    onInit() {
      this.init()
    }
  }
}
</script>

<style scoped>

</style>
