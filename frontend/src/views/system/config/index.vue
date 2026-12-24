<template>
  <div class="app-container">
    <el-row :gutter="10">
      <el-col v-if="isSuperTenant()" :xs="24" :sm="24" :md="24" :lg="7" :xl="10">
        <el-card class="box-card">
          <div class="header-serch">
            <el-input v-model="name" clearable placeholder="请输入商户名称" maxlength="20" style="width:100%" @clear="toQuery" @keyup.enter.native="toQuery">
              <el-button slot="append" size="mini" icon="el-icon-search" @click="toQuery">搜索</el-button>
            </el-input>

          </div>
          <el-table v-loading="loading" :data="teantData" size="small" border highlight-current-row style="width: 100%;" @current-change="handleCurrentChange">
            <el-table-column type="selection" align="center" />
            <el-table-column prop="name" label="商户名称"/>
            <el-table-column prop="industryName" label="行业名称"/>
          </el-table>
        </el-card>
      </el-col>
      <el-col v-if="!isSuperTenant()" :xs="24" :sm="24" :md="24" :lg="24" :xl="24" >
        <el-card class="box-card">
          <configDetail ref="configDetail"/>
        </el-card>
      </el-col>
      <el-col v-else :xs="24" :sm="24" :md="24" :lg="17" :xl="14">
        <el-card class="box-card">
          <configDetail ref="configDetail"/>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { list } from '@/api/sys/tenant'
import configDetail from '../configDetail/index'
import isSuperTenant from '@/utils/superTenant'
export default {
  name: 'Config',
  components: { configDetail },
  data() {
    return {
      teantData: [], name: '', loading: false
    }
  },
  created() {
    this.getTenantList()
  },
  methods: {
    isSuperTenant,
    getTenantList() {
      this.loading = true
      list({ page: 1, size: 10, name: this.name }).then(res => {
        this.teantData = res.list
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    handleCurrentChange(value) {
      if (value) {
        this.$refs.configDetail.tenantId = value.id
        this.$refs.configDetail.getConfigList(value.id)
      }
    },
    toQuery() {
      this.getTenantList()
    }
  }
}
</script>

<style scoped>

</style>
