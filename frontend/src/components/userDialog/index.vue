<template>
  <div class="content">
    <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" title="人员列表" width="700px" >
      <el-table v-loading="loading" ref="multipleTable" :data="userList" size="small" border style="width: 100%;" @cell-click="clickCell" >
        <el-table-column type="index" label="序号" align="center" />
        <el-table-column prop="realName" label="真实姓名"/>
        <el-table-column prop="phone" label="电话"/>
        <el-table-column prop="deptName" label="部门"/>
      </el-table>
      <!--分页组件-->
      <el-pagination
        :total="total"
        :current-page="page"
        style="margin-top: 8px;"
        layout="total, prev, pager, next, sizes"
        @size-change="sizeChange"
        @current-change="pageChange"/>
    </el-dialog>
  </div>
</template>

<script>
import { userList } from '@/api/sys/user'
import initDict from '@/mixins/initDict'
export default {
  name: 'Index',
  mixins: [initDict],
  data() {
    return {
      dialog: false,
      userList: [],
      loading: false,
      page: 1,
      size: 10,
      total: 0
    }
  },
  mounted() {
    this.getUserLists()
    this.getDict('customer_type')
  },
  methods: {
    //  获取客户列表
    getUserLists() {
      this.loading = true
      userList({ page: this.page, size: this.size, sort: this.sort }).then(res => {
        this.total = res.total
        this.userList = res.list
        this.loading = false
      }).catch(err => {
        this.loading = false
      })
    },
    //  选择人员
    clickCell(row) {
      this.$emit('chooseUser', row)
      this.dialog = false
    },
    // 分页
    pageChange(e) {
      this.page = e
      this.getUserLists()
    },
    sizeChange(e) {
      this.page = 1
      this.size = e
      this.getUserLists()
    }
  }
}
</script>

<style scoped>

</style>
