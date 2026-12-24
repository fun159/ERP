<template>
  <div class="app-container">
    <eHeader :query="query" :tenant-list="tenantList"/>
    <el-row :gutter="15">
      <!--角色管理-->
      <el-col :xs="24" :sm="24" :md="16" :lg="16" :xl="17">
        <el-card class="box-card" shadow="never">
          <div slot="header" class="clearfix">
            <span class="role-span">角色列表</span>
            <div id="opt" style="float: right">
              <el-radio-group v-model="opt" size="mini">
                <!--<el-radio-button label="菜单分配"/>-->
                <!--<el-radio-button label="权限分配"/>-->
              </el-radio-group>
            </div>
          </div>
          <el-table v-loading="loading" :data="data" highlight-current-row size="small" style="width: 100%;" @current-change="handleCurrentChange">
            <el-table-column prop="name" label="名称"/>
            <el-table-column v-if="isSuperTenant()" prop="tenantName" label="商户"/>
            <!--<el-table-column prop="dataScope" label="数据权限"/>-->
            <el-table-column :show-overflow-tooltip="true" prop="remark" label="描述"/>
            <el-table-column :show-overflow-tooltip="true" prop="createTime" label="创建日期">
              <template slot-scope="scope">
                <span>{{ parseTime(scope.row.createTime) }}</span>
              </template>
            </el-table-column>
            <el-table-column v-if="checkPermission(['ADMIN','ROLE_ALL','ROLE_EDIT','ROLE_DELETE'])" label="操作" width="130px" align="center">
              <template slot-scope="scope">
                <edit v-permission="['ADMIN','ROLE_ALL','ROLE_EDIT']" :data="scope.row" :sup_this="sup_this"/>
                <el-popover
                  v-permission="['ADMIN','ROLE_ALL','ROLE_DELETE']"
                  :ref="scope.row.id"
                  placement="top"
                  width="180">
                  <p>确定删除本条数据吗？</p>
                  <div style="text-align: right; margin: 0">
                    <el-button size="mini" type="text" @click="$refs[scope.row.id].doClose()">取消</el-button>
                    <el-button :loading="delLoading" type="primary" size="mini" @click="subDelete(scope.row.id)">确定</el-button>
                  </div>
                  <el-button slot="reference" type="danger" icon="el-icon-delete" size="mini"/>
                </el-popover>
              </template>
            </el-table-column>
          </el-table>
          <!--分页组件-->
          <div class="pagination-auto" style="text-align: center;margin-top:10px;">
            <el-pagination
              :total="total"
              background
              style="margin-top: 8px;"
              layout="total, prev, pager, next, sizes"
              @size-change="sizeChange"
              @current-change="pageChange"/>
          </div>
        </el-card>
      </el-col>
      <!-- 授权 -->
      <el-col :xs="24" :sm="24" :md="8" :lg="8" :xl="7">
        <el-card v-show="opt === '菜单分配'" class="box-card" shadow="never">
          <div slot="header" class="clearfix">
            <el-tooltip class="item" effect="dark" content="选择指定角色分配菜单" placement="top">
              <span class="role-span">菜单分配</span>
            </el-tooltip>
            <el-button
              v-permission="['ADMIN','ROLE_ALL','ROLE_EDIT']"
              :disabled="!showButton"
              :loading="menuLoading"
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
            check-strictly
            accordion
            show-checkbox
            node-key="id"/>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import checkPermission from '@/utils/permission'
import isSuperTenant from '@/utils/superTenant'
import initData from '@/mixins/initData'
import { del } from '@/api/role'
import { list as getTenantList } from '@/api/sys/tenant'
import { getMenusTree } from '@/api/menu'
import { parseTime } from '@/utils/index'
import eHeader from './module/header'
import edit from './module/edit'
import { editMenu, get } from '@/api/role'
export default {
  name: 'Role',
  components: { eHeader, edit },
  mixins: [initData],
  data() {
    return {
      defaultProps: {
        children: 'children',
        label: 'label'
      },
      currentId: 0, menuLoading: false, showButton: false, opt: '菜单分配',
      delLoading: false, sup_this: this, menus: [], menuIds: [], tenantList: []
    }
  },
  created() {
    // this.getPermissions()
    this.getMenus()
    this.getTenantList()
    this.$nextTick(() => {
      this.init()
    })
  },
  methods: {
    parseTime,
    checkPermission,
    isSuperTenant,
    beforeInit() {
      this.$refs.menu.setCheckedKeys([])
      this.showButton = false
      this.url = 'adminapi/role/roleList'
      const sort = 'id asc'
      const query = this.query
      const value = query.value
      const tenantId = query.tenantId
      this.params = { page: this.page, size: this.size, sort: sort }
      if (value) { this.params['name'] = value }
      if (tenantId) { this.params['tenantId'] = tenantId }
      return true
    },
    subDelete(id) {
      this.delLoading = true
      del(id).then(res => {
        this.delLoading = false
        this.$refs[id].doClose()
        this.init()
        this.$notify({
          title: '删除成功',
          type: 'success',
          duration: 2500
        })
      }).catch(err => {
        this.delLoading = false
        this.$refs[id].doClose()
        this.$notify({
          title: err.message || '删除失败',
          type: 'error',
          duration: 2500
        })
      })
    },
    getMenus() {
      getMenusTree().then(res => {
        this.menus = res
      })
    },
    getTenantList() {
      if (!checkPermission(['ADMIN', 'TENANT_SELECT'])) {
        return
      }
      getTenantList({ page: 1, size: 9999 }).then(res => {
        this.tenantList = res.list
      })
    },
    handleCurrentChange(val) {
      if (val) {
        const _this = this
        // 清空权限与菜单的选中
        this.$refs.menu.setCheckedKeys([])
        // 保存当前的角色id
        this.currentId = val.id
        // 点击后显示按钮
        this.showButton = true
        // 初始化
        this.menuIds = []
        // 菜单数据需要特殊处理
        val.menus.forEach(function(data, index) {
          _this.menuIds.push(data.id)
        })
      }
    },
    saveMenu() {
      this.menuLoading = true
      const role = { id: this.currentId, menusIds: '' }
      const menusList = []
      // 得到半选的父节点数据，保存起来
      this.$refs.menu.getHalfCheckedNodes().forEach(function(data, index) {
        menusList.push(data.id)
      })
      // 得到已选中的 key 值
      this.$refs.menu.getCheckedKeys().forEach(function(data, index) {
        menusList.push(data)
      })
      console.log(menusList)
      role.menusIds = JSON.stringify(menusList)
      editMenu(role).then(res => {
        this.$notify({
          title: '保存成功',
          type: 'success',
          duration: 2500
        })
        console.log(role)
        this.menuLoading = false
        this.update()
      }).catch(err => {
        this.menuLoading = false
        this.$notify({
          title: err.message || '保存失败',
          type: 'error',
          duration: 2500
        })
      })
    },
    update() {
      // 无刷新更新 表格数据
      get(this.currentId).then(res => {
        for (let i = 0; i < this.data.length; i++) {
          if (res.id === this.data[i].id) {
            this.data[i] = res
            break
          }
        }
      })
    }
  }
}
</script>

<style rel="stylesheet/scss" lang="scss">
  .role-span {
    font-weight: bold;color: #303133;
    font-size: 15px;
  }
</style>
