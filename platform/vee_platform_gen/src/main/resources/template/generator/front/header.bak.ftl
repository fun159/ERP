<template>
  <div class="head-container">
<#if hasQuery>
    <!-- 搜索 -->
    <#if queryColumns??>
      <#list queryColumns as column>
    <el-input v-model="query.${column.changeColumnName}" clearable placeholder="输入<#if column.columnComment != ''>${column.columnComment}<#else>${column.changeColumnName}</#if>" style="width: 200px;" class="filter-item" @keyup.enter.native="toQuery"/>
      </#list>
    </#if>
    <el-button class="filter-item" size="mini" type="primary" icon="el-icon-search" @click="toQuery">搜索</el-button>
</#if>
    <!-- 新增 -->
    <div style="display: inline-block;margin: 0px 2px;">
      <el-button
        v-if="checkPermission(['ADMIN', '${upperClassName}_ALL', '${upperClassName}_ADD'])"
        class="filter-item"
        size="mini"
        type="primary"
        icon="el-icon-plus"
        @click="$refs.form.dialog = true">新增</el-button>
      <eForm ref="form" :is-add="true"/>
    </div>
  </div>
</template>

<script>
import checkPermission from '@/utils/permission' // 权限判断函数
import eForm from './form'
export default {
  components: { eForm },
  props: {
    query: {
      type: Object,
      required: true
    }
  },
  data() {
    return {

    }
  },
  methods: {
    checkPermission<#if hasQuery>,
    toQuery() {
      this.$parent.page = 1
      this.$parent.init()
    }</#if>
  }
}
</script>
