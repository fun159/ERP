<template>
  <div class="app-container">

    <el-row :gutter="20">
      <!--侧边部门数据-->
      <el-col :xs="9" :sm="6" :md="4" :lg="4" :xl="4">
        <div class="head-container">
          <el-input
            v-model="deptName"
            clearable
            size="small"
            placeholder="输入部门名称搜索"
            prefix-icon="el-icon-search"
            class="filter-item"
            @input="getDeptDatas"
          />
        </div>
        <el-tree
          :data="deptDatas"
          :props="defaultProps"
          :expand-on-click-node="false"
          default-expand-all
          @node-click="handleNodeClick"
        />
      </el-col>
      <!--用户数据-->
      <el-col :xs="15" :sm="18" :md="20" :lg="20" :xl="20">
        <eHeader :query="query" :sup_this="sup_this" :dicts="dicts"/>
        <!--表格渲染-->
        <el-table v-loading="loading" :data="data" size="small" style="width: 100%;">
          <el-table-column v-if="isSuperTenant()" prop="tenantName" label="商户"/>
          <el-table-column prop="userName" label="登陆账号"/>
          <el-table-column prop="realName" label="真实姓名"/>
          <el-table-column prop="phone" label="电话"/>
          <!--          <el-table-column :show-overflow-tooltip="true" prop="email" label="邮箱"/>-->
          <el-table-column prop="deptName" label="部门"/>

          <el-table-column label="状态" align="center">
            <template slot-scope="scope">
              <div v-for="item in dicts" :key="item.id">
                <el-tag v-if="scope.row.isEnabled.toString() === item.value" :type="scope.row.isEnabled ? '' : 'info'">{{ item.label }}</el-tag>
              </div>
            </template>
          </el-table-column>
          <el-table-column :show-overflow-tooltip="true" prop="createTime" label="创建日期">
            <template slot-scope="scope">
              <span>{{ parseTime(scope.row.createTime) }}</span>
            </template>
          </el-table-column>
          <el-table-column v-if="checkPermission(['ADMIN','USER_ALL','USER_EDIT','USER_DELETE'])" label="操作" width="125" align="center">
            <template slot-scope="scope">
              <edit v-permission="['ADMIN','USER_ALL','USER_EDIT']" :dicts="dicts" :data="scope.row" :sup_this="sup_this"/>
              <el-popover
                v-permission="['ADMIN','USER_ALL','USER_DELETE']"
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
      </el-col>
    </el-row>
  </div>
</template>

<script>
import checkPermission from '@/utils/permission'
import initData from '@/mixins/initData'
import initDict from '@/mixins/initDict'
import { del } from '@/api/user'
import { tree as getDepts } from '@/api/sys/dept'
import { parseTime } from '@/utils/index'
import eHeader from './module/header'
import edit from './module/edit'
import isSuperTenant from '@/utils/superTenant'
export default {
  name: 'User',
  components: { eHeader, edit },
  mixins: [initData, initDict],
  data() {
    return {
      height: document.documentElement.clientHeight - 180 + 'px;',
      delLoading: false, sup_this: this,
      defaultProps: {
        children: 'children',
        label: 'name'
      },
      deptDatas: [],
      deptName: ''

    }
  },
  created() {
    this.$nextTick(() => {
      this.init()
      // 加载数据字典
      this.getDict('user_status')
      this.getDeptDatas()
    })
  },
  mounted: function() {
    const that = this
    window.onresize = function temp() {
      that.height = document.documentElement.clientHeight - 180 + 'px;'
    }
  },
  methods: {
    parseTime,
    checkPermission,
    isSuperTenant,
    beforeInit() {
      this.url = 'adminapi/user/userList'
      const sort = 'id desc'
      const query = this.query
      const userName = query.userName
      const email = query.email
      const isEnabled = query.isEnabled

      this.params = { page: this.page, size: this.size, sort: sort }
      if (userName) { this.params['userName'] = userName }
      if (email) { this.params['email'] = email }
      if (isEnabled) { this.params['isEnabled'] = isEnabled }
      if (this.query.deptId) { this.params['deptId'] = this.query.deptId }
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
    // 切换部门
    handleNodeClick(data) {
      if (data.id) { this.query.deptId = data.id }
      this.init()
    },
    // 获取左侧部门数据
    getDeptDatas() {
      const sort = ''
      const params = { sort: sort }
      if (this.deptName) { params['name'] = this.deptName }
      getDepts(params).then(res => {
        this.deptDatas = res.list
      })
    }
  }
}
</script>

<style scoped>
</style>
