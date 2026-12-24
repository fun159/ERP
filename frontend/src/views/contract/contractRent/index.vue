<template>
  <div class="app-container">
    <div class="head-container">
      <!-- 搜索 -->
      <el-input v-model="contractName" clearable placeholder="输入合同名称" style="width: 200px;" class="filter-item" @clear="toQuerys" @keyup.enter.native="toQuerys"/>
      <el-input v-model="name" clearable placeholder="输入名称" style="width: 200px;" class="filter-item" @clear="toQuerys" @keyup.enter.native="toQuerys"/>
      <el-date-picker v-model="month" class="filter-item" type="month" format="MM" value-format="MM" placeholder="选择月" @change="toQuerys"/>
      <el-date-picker v-model="year" class="filter-item" type="year" format="yyyy" value-format="yyyy" placeholder="选择年" @change="toQuerys"/>
      <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuerys">搜索</el-button>
      <!-- 新增 -->
      <div style="display: inline-block;margin: 0px 2px; float:right">
        <el-button
          v-if="checkPermission(['ADMIN', 'CONTRACTRENT_ADD'])"
          class="filter-item"
          size="mini"
          type="primary"
          icon="el-icon-plus"
          @click="add">新增</el-button>
        <el-button
          v-if="checkPermission(['ADMIN', 'CONTRACTRENT_DELETE'])"
          class="filter-item"
          size="mini"
          type="info"
          icon="el-icon-delete"
          @click="batchDelete"
        >批量删除</el-button>
      </div>
    </div>
    <!--表格渲染-->
    <el-table v-loading="loading" ref="multipleTable" :data="contractRentData" max-height="700" size="small" border style="width: 100%;" @cell-click="clickCell" @sort-change="sortChange">
      <el-table-column type="selection" align="center" />
      <el-table-column type="index" label="序号" align="center">
        <template slot-scope="scope">
          <span v-if="!scope.row.allLabel">{{ scope.$index + 1 }}</span>
          <span v-else/>
        </template>
      </el-table-column>
      <!--  sortable="custom" -->
      <el-table-column prop="contractName" label="合同名称"/>
      <el-table-column prop="year" label="年份"/>
      <el-table-column prop="month" label="月份" />
      <el-table-column prop="name" label="名称" width="200">
        <template slot-scope="scope">
          <span v-if="!scope.row.allLabel">{{ scope.row.name }}</span>
          <span v-else style="color: #0076FF;font-size: 20px">{{ scope.row.allLabel }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="rentAmount" label="租金" >
        <template slot-scope="scope">
          <span :style="{color: scope.row.allLabel ? '#0076FF':'', fontSize: scope.row.allLabel ? '20px':'' }">{{ scope.row.rentAmount }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="warterFee" label="水费">
        <template slot-scope="scope">
          <span :style="{color: scope.row.allLabel ? '#0076FF':'', fontSize: scope.row.allLabel ? '20px':'' }">{{ scope.row.warterFee }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="electricityFee" label="电费">
        <template slot-scope="scope">
          <span :style="{color: scope.row.allLabel ? '#0076FF':'', fontSize: scope.row.allLabel ? '20px':'' }">{{ scope.row.electricityFee }}</span>
        </template>
      </el-table-column>

      <el-table-column prop="hotWaterFee" label="热水费">
        <template slot-scope="scope">
          <span :style="{color: scope.row.allLabel ? '#0076FF':'', fontSize: scope.row.allLabel ? '20px':'' }">{{ scope.row.hotWaterFee }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="taxFee" label="税金">
        <template slot-scope="scope">
          <span :style="{color: scope.row.allLabel ? '#0076FF':'', fontSize: scope.row.allLabel ? '20px':'' }">{{ scope.row.taxFee }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="managerFee" label="物业管理费">
        <template slot-scope="scope">
          <span :style="{color: scope.row.allLabel ? '#0076FF':'', fontSize: scope.row.allLabel ? '20px':'' }">{{ scope.row.managerFee }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="otherFee" label="其他费用">
        <template slot-scope="scope">
          <span :style="{color: scope.row.allLabel ? '#0076FF':'', fontSize: scope.row.allLabel ? '20px':'' }">{{ scope.row.otherFee }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="total" label="合计">
        <template slot-scope="scope">
          <span :style="{color: scope.row.allLabel ? '#0076FF':'', fontSize: scope.row.allLabel ? '20px':'' }">{{ scope.row.total }}</span>
        </template>
      </el-table-column>

      <el-table-column prop="payTime" label="缴费日期">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.payTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="remark" label="备注"/>
      <el-table-column label="操作" width="200px" align="center">
        <template v-if="!scope.row.allLabel" slot-scope="scope">
          <el-button size="mini" type="success" style="margin-left: 0;" @click="detail(scope.row)" >查看</el-button>
          <el-button v-permission="['ADMIN','CONTRACTRENT_EDIT']" size="mini" type="primary" style="margin-left: 0;" @click="edit(scope.row)" >编辑</el-button>
          <el-popover
            v-if="checkPermission(['ADMIN', 'CONTRACTRENT_DELETE'])"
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
      <template>
        <div>我是插入的</div>
      </template>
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
import { del, batchDelete, sumList, list } from '@/api/contract/contractRent'
import { parseTime } from '@/utils/index'
import eForm from './form'
export default {
  name: 'ContractRent',
  components: { eForm },
  mixins: [initData],
  data() {
    return {
      delLoading: false, batchDeleteLoading: false, sup_this: this, readOnly: false, isAdd: false, dataList: [], rentObj: null,
      contractRentData: [], month: null, year: null, contractName: '', name: ''
    }
  },
  created() {
    this.getList()
  },
  methods: {
    parseTime,
    checkPermission,
    pageChange(e) {
      this.page = e
      const checkMonth = parseInt(this.month)
      const checkYear = parseInt(this.year)
      this.getList(checkMonth, checkYear)
    },
    getList(month, year) {
      const formProms = {
        page: this.page,
        size: this.size,
        contractName: this.contractName,
        name: this.name,
        sort: 't.payTime desc'
      }
      if (month) {
        formProms.month = month
      }
      if (year) {
        formProms.year = year
      }
      this.loading = true
      list(formProms).then(res => {
        this.contractRentData = res.list
        this.getRentList(formProms)
        this.total = res.total
      }).catch(err => {
        this.loading = false
      })
    },
    getRentList(formProms) {
      sumList(formProms).then(res => {
        this.rentObj = res
        this.rentObj.id = ''
        this.rentObj.payTime = ''
        this.rentObj.contractName = ''
        this.rentObj.year = ''
        this.rentObj.month = ''
        this.rentObj.name = ''
        this.rentObj.remark = ''
        this.rentObj.allLabel = '查询得汇总：'
        this.contractRentData.push(this.rentObj)
        this.loading = false
        console.log(this.rentObj)
      }).catch(err => {
        this.loading = false
        console.log(err)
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
          this.$mySuccessNotify('批量删除成功')
          this.getList()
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
    toQuerys() {
      this.page = 1
      const checkMonth = parseInt(this.month)
      const checkYear = parseInt(this.year)
      this.getList(checkMonth, checkYear)
    },
    add() {
      this.$router.push('/contractRent/info')
    },
    detail(data) {
      this.$router.push(`/contractRent/info?id=${data.id}&readOnly=${true}`)
    },
    edit(data) {
      this.$router.push(`/contractRent/info?id=${data.id}`)
    },
    clickCell(row, column, cell, event) {
      if (column.label === '操作') {
        return false
      } else {
        if (!row.allLabel) {
          this.detail(row)
        }
      }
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
    }
  }
}
</script>

<style scoped>

</style>
