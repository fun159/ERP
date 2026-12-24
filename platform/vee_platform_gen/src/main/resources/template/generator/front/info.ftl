<template>
  <div class="container">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <!--新增商品数据-->
      <div style="background-color: #fff;">
  <#assign count = 0>
  <#if columns??>
    <#list columns as column>
    <#if column.isFormShow != 'false'>
      <#if count == 0 || (count % 3) == 0>
        <el-row>
      </#if>
          <el-col :span="8">
            <el-form-item label="<#if column.columnComment != ''>${column.columnComment}<#else>${column.changeColumnName}</#if>" prop="${column.changeColumnName}">
            <#if column.formType == '2'>
              <el-input-number v-model="form.${column.changeColumnName}" :readonly="isReadOnly" :min="1" :max="99999" label="<#if column.columnComment != ''>${column.columnComment}<#else>${column.changeColumnName}</#if>" controls-position="right" style="width: 200px;" />
            <#elseif column.formType == '4' || column.columnType == 'Timestamp'>
              <el-date-picker
                v-model="form.${column.changeColumnName}"
                :readonly="isReadOnly"
                type="date"
                placeholder="<#if column.columnComment != ''>${column.columnComment}<#else>${column.changeColumnName}</#if>"
                format="yyyy-MM-dd"
                value-format="yyyy-MM-dd HH:mm:ss"
                style="width: 185px;"/>
            <#elseif column.formType == '5'>
              <el-input v-model="form.${column.changeColumnName}" type="textarea" :readonly="isReadOnly" placeholder="<#if column.columnComment != ''>${column.columnComment}<#else>${column.changeColumnName}</#if>" maxlength="50" show-word-limit />
            <#elseif column.formType == '6'>
              <SingleImageUpload  :img.sync="form.${column.changeColumnName}" :style-object="{width:'80px',height:'80px'}"/>
            <#elseif column.formType == '7'>
              <MultipleImageUpload :imgs.sync="form.${column.changeColumnName}" />
            <#elseif column.formType == '8' && column.dictName?? && column.dictName != ''>
              <span>
                <el-radio v-for="item in dict['${column.dictName}']" :key="item.value" v-model="form.${column.changeColumnName}" :readonly="isReadOnly" :label="<#if column.columnType == 'Integer'>parseInt(item.value)<#else>item.value</#if>">{{item.label}}</el-radio>
              </span>
            <#elseif column.formType == '9' && column.dictName?? && column.dictName != ''>
              <el-select v-model="form.${column.changeColumnName}" placeholder="请选择" >
                <el-option
                  v-for="item in dict['${column.dictName}']"
                  :key="item.label"
                  :label="item.label"
                  :value="<#if column.columnType == 'Integer'>parseInt(item.value)<#else>item.value</#if>"/>
              </el-select>
            <#else>
              <el-input :readonly="isReadOnly" v-model="form.${column.changeColumnName}" placeholder="<#if column.columnComment != ''>${column.columnComment}<#else>${column.changeColumnName}</#if>" maxlength="20" style="width: 200px"/>
            </#if>
            </el-form-item>
          </el-col>
          <#assign count = count + 1>
      <#if (count % 3) == 0>
        </el-row>
      </#if>
    </#if>
    </#list>
      <#if (count % 3) != 0>
        </el-row>
      </#if>
  </#if>
      </div>
    </el-form>
    <div class="footer-btn">
      <el-button v-if="!isReadOnly" type="success" size="mini" @click="doSubmit">提交</el-button>
      <el-button type="info" size="mini" @click="goBack">返回</el-button>
    </div>
  </div>
</template>

<script>
import globalRules from '@/utils/rules'
import { add, edit, info } from '@/api/${moduleName}/${changeClassName}'
<#if hasListImg>
import MultipleImageUpload from '@/components/Upload/MutipleImageUpload'
</#if>
<#if hasSingleImg>
import SingleImageUpload from '@/components/Upload/SingleImageUpload'
</#if>
<#if hasDict>
import initDict from '@/mixins/initDict'
</#if>
export default {
<#if hasListImg && hasSingleImg>
  components: { MultipleImageUpload, SingleImageUpload },
<#elseif hasListImg>
  components: { MultipleImageUpload },
<#elseif hasSingleImg>
  components: { SingleImageUpload },
</#if>
  mixins: [<#if hasDict>initDict</#if>],
  created() {
    this.$nextTick(() => {
      if (this.$route.query.isReadOnly && this.$route.query.isReadOnly === '1') {
        this.isReadOnly = true
      }
      this.form.id = this.$route.query.id
      if (this.form.id) {
        this.getInfo()
      }
      <#if hasDict>
      <#list dictColumns as column>
      this.getDict('${column.dictName}')
      </#list>
      </#if>
    })
  },
  data() {
    return {
      loading: false, dialog: false, isReadOnly: false,
      rules: {
<#if columns??>
    <#list columns as column>
      <#if column.formType == '3' || column.columnType == 'BigDecimal'>
        <#if column.columnCheck == 'true'>
          ${column.changeColumnName}: [
            { required: true, message: '请输入<#if column.columnComment != ''>${column.columnComment}<#else>${column.changeColumnName}</#if>', trigger: 'blur' },
            globalRules.numPot2[0]
          ],
        <#else>
          ${column.changeColumnName}: globalRules.numPot2,
        </#if>
      <#elseif column.columnCheck == 'true'>
        ${column.changeColumnName}: [
          { required: true, message: '请输入<#if column.columnComment != ''>${column.columnComment}<#else>${column.changeColumnName}</#if>', trigger: 'blur' }
        ],
      </#if>
    </#list>
</#if>
      },

      form: {
<#if columns??>
    <#list columns as column>
    <#if column.changeColumnName != 'createTime'>
      <#if column.changeColumnName == 'status'>
        ${column.changeColumnName}: 0<#if column_has_next>,</#if>
      <#elseif column.changeColumnName == 'sortBy'>
        ${column.changeColumnName}: 99<#if column_has_next>,</#if>
      <#else>
        ${column.changeColumnName}: ''<#if column_has_next>,</#if>
      </#if>
     </#if>
    </#list>
</#if>
      }
    }
  },
  methods: {
    goBack() {
      this.$myUtils.closeCurrentTabAndGoTo(this)
    },
    getInfo() {
      info(this.form.id).then(res => {
        this.form = res
      })
    },
    doSubmit() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.loading = true
          if (!this.form.id) {
            this.doAdd()
          } else this.doEdit()
        } else {
          return false
        }
      })
    },
    doAdd() {
      add(this.form).then(res => {
        this.resetForm()
        this.$mySuccessNotify('添加成功')
        this.loading = false
      }).catch(err => {
        this.loading = false
        this.$myErrorNotify(err.message || '添加失败')
      })
    },
    doEdit() {
      edit(this.form).then(res => {
        this.resetForm()
        this.$mySuccessNotify('修改成功')
        this.loading = false
      }).catch(err => {
        this.loading = false
        this.$myErrorNotify(err.message || '修改失败')
      })
    },
    resetForm() {
      this.dialog = false
      this.$refs['form'].resetFields()
      this.form = {
<#if columns??>
    <#list columns as column>
     <#if column.changeColumnName != 'createTime'>
      <#if column.changeColumnName == 'status'>
        ${column.changeColumnName}: 0<#if column_has_next>,</#if>
      <#elseif column.changeColumnName == 'sortBy'>
        ${column.changeColumnName}: 99<#if column_has_next>,</#if>
      <#else>
        ${column.changeColumnName}: ''<#if column_has_next>,</#if>
      </#if>
     </#if>
    </#list>
</#if>
      }
    }
  }
}
</script>

<style scoped>
  .container {
    padding: 20px 10px 10px 20px;
    background-color: #fff;
  }
  .footer-btn {
    margin-top: 20px;
    text-align: center;
  }
</style>
