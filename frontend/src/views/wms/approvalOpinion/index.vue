<template>
  <el-table v-loading="loading" :data="opinionDataList" size="small" border style="width: 100%;margin-top: 20px">
    <el-table-column prop="isTodo" label="已办/待办">
      <template slot-scope="scope">
        <span>{{ scope.row.isTodo ? '待办' : '已办' }}</span>
      </template>
    </el-table-column>
    <el-table-column prop="approvalComment" label="审批意见"/>
    <el-table-column prop="processInstanceName" label="流程跟踪"/>
    <el-table-column prop="taskName" label="环节名称"/>
    <el-table-column prop="isAgreed" label="是否同意">
      <template slot-scope="scope">
        <span v-if="scope.row.isAgreed === 1">是</span>
        <span v-else-if="scope.row.isAgreed === 0 ">否</span>
      </template>
    </el-table-column>
    <el-table-column prop="isReceived" label="是否已接收">
      <template slot-scope="scope">
        <span v-if="scope.row.isReceived === 1 ">是</span>
        <span v-else-if="scope.row.isReceived === 0 ">否</span>
      </template>
    </el-table-column>
    <el-table-column prop="userName" label="审批账号"/>
    <el-table-column prop="realName" label="审批人"/>
  </el-table>
</template>

<script>
import { approvalCommentList } from '@/api/taskdone/taskdone'
export default {
  name: 'Index',
  data() {
    return {
      orderSn: '',
      taskDoneData: [],
      taskTodoData: [],
      opinionDataList: [],
      loading: false
    }
  },
  methods: {
    getApprovalCommentList() {
      this.loading = true
      approvalCommentList({ orderSn: this.orderSn }).then(res => {
        console.log(res)
        this.opinionDataList = res
        this.loading = false
      }).catch(err => {
        this.loading = false
        console.log(err)
        console.log('请求审核意见失败')
      })
    }
  }
}
</script>

<style scoped>

</style>
