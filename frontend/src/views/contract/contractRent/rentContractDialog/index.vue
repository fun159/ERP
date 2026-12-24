<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" title="合同列表">
    <el-input v-model="name" placeholder="合同名称" size="mini" style="width: 223px;" clearable @clear="toQuery" @keyup.native.enter="toQuery"/>
    <el-button type="primary" size="mini" @click="toQuery">搜索</el-button>
    <el-table v-loading="loading" ref="multipleTable" :data="contractList" size="small" border style="width: 100%;margin-top: 20px;" @cell-click="clickCell">
      <el-table-column prop="name" label="合同名称"/>
      <el-table-column prop="partya" sortable="custom" label="甲方"/>
      <el-table-column prop="partyb" sortable="custom" label="乙方"/>
      <el-table-column prop="totalAmount" sortable="custom" label="合同总金额"/>
    </el-table>
    <el-pagination
      :total="total"
      :current-page="page"
      style="margin-top: 8px;"
      background
      layout="total, prev, pager, next, sizes"
      @size-change="sizeChange"
      @current-change="pageChange"/>
  </el-dialog>
</template>

<script>
import { list } from '@/api/contract/contract'
export default {
  name: 'Index',
  props: {
    sup_this: {
      type: Object,
      default: () => []
    }
  },
  data() {
    return {
      name: '',
      dialog: false,
      loading: false,
      page: 1,
      size: 10,
      total: 0,
      contractList: []
    }
  },
  methods: {
    getContractList() {
      this.loading = true
      list({ page: this.page, size: this.size, name: this.name }).then(res => {
        this.total = res.total
        this.contractList = res.list
        this.loading = false
      }).catch(err => {
        this.loading = false
        console.log(err)
      })
    },
    clickCell(row) {
      this.sup_this.form.contractName = row.name
      this.sup_this.form.contractId = row.id
      this.dialog = false
    },
    toQuery() {
      this.getContractList()
    },
    // 分页器
    pageChange(e) {
      this.page = e
      this.getContractList()
    },
    sizeChange(e) {
      this.page = 1
      this.size = e
      this.getContractList()
    }
  }
}
</script>

<style scoped>

</style>
