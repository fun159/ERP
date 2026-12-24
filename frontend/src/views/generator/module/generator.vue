<template>
  <div>
    <el-button :close-on-click-modal="false" type="primary" size="mini" @click="to">生成代码</el-button>
    <el-button :close-on-click-modal="false" type="primary" size="mini" @click="refresh">刷新</el-button>
    <el-dialog :visible.sync="dialog" :close-on-click-modal="false" size="mini" title="代码生成配置" append-to-body width="90%" >
      <el-form ref="form" :model="form" :inline="true" size="mini" label-width="120px">
        <el-form-item label="后台controller" prop="adminController">
          <el-tooltip :content="form.adminController === 'true' ?'生成':'不生成'" placement="top">
            <el-switch
              v-model="form.adminController"
              active-color="#13ce66"
              inactive-color="#ff4949"
              active-value="true"
              inactive-value="false"/>
          </el-tooltip>
        </el-form-item>
        <el-form-item label="前台controller" prop="clientController">
          <el-tooltip :content="form.clientController === 'true' ?'生成':'不生成'" placement="top">
            <el-switch
              v-model="form.clientController"
              active-color="#13ce66"
              inactive-color="#ff4949"
              active-value="true"
              inactive-value="false"/>
          </el-tooltip>
        </el-form-item>
        <el-form-item label="后台页面" prop="adminPage">
          <el-tooltip :content="form.adminPage === 'true' ?'生成':'不生成'" placement="top">
            <el-switch
              v-model="form.adminPage"
              active-color="#13ce66"
              inactive-color="#ff4949"
              active-value="true"
              inactive-value="false"/>
          </el-tooltip>
        </el-form-item>
        <el-form-item label="服务层" prop="domain">
          <el-tooltip :content="form.domain === 'true' ?'生成':'不生成'" placement="top">
            <el-switch
              v-model="form.domain"
              active-color="#13ce66"
              inactive-color="#ff4949"
              active-value="true"
              inactive-value="false"/>
          </el-tooltip>
        </el-form-item>
        <el-form-item label="表单形式" prop="dialogOrTab">
          <!--<el-input v-model="form.recommend" />-->
          <el-radio key="dialog" v-model="form.dialogOrTab" label="dialog">弹窗</el-radio>
          <el-radio key="tab" v-model="form.dialogOrTab" label="tab">Tab</el-radio>
        </el-form-item>
      </el-form>
      <el-table v-loading="loading" :data="data" size="mini" style="width: 100%;">
        <el-table-column label="序号" width="60" align="center">
          <template slot-scope="scope">
            <div>{{ scope.$index + 1 }}</div>
          </template>
        </el-table-column>
        <el-table-column prop="columnName" label="字段名称" width="100"/>
        <el-table-column prop="columnType" label="字段类型" width="100"/>
        <el-table-column prop="columnComment" label="字段标题" >
          <template slot-scope="scope">
            <el-input v-model="data[scope.$index].columnComment" class="edit-input"/>
          </template>
        </el-table-column>
        <el-table-column label="表单类型" >
          <template slot-scope="scope">
            <el-select v-model="data[scope.$index].formType" class="edit-input" clearable placeholder="请选择" >
              <el-option
                v-for="item in dict.data_type"
                :key="item.label"
                :label="item.label"
                :value="item.value"/>
            </el-select>
          </template>
        </el-table-column>
        <el-table-column label="数据字典" >
          <template slot-scope="scope">
            <el-select v-model="data[scope.$index].dictName" class="edit-input" clearable placeholder="请选择" >
              <el-option
                v-for="item in dictList"
                :key="item.name"
                :label="item.remark"
                :value="item.name"/>
            </el-select>
          </template>
        </el-table-column>
        <el-table-column label="查询方式" >
          <template slot-scope="scope">
            <el-select v-model="data[scope.$index].columnQuery" class="edit-input" clearable placeholder="请选择" >
              <el-option
                label="模糊查询"
                value="1"/>
              <el-option
                label="精确查询"
                value="2"/>
            </el-select>
          </template>
        </el-table-column>
        <el-table-column label="排序方式" >
          <template slot-scope="scope">
            <el-select v-model="data[scope.$index].columnSort" class="edit-input" clearable placeholder="请选择" >
              <el-option
                label="升序"
                value="1"/>
              <el-option
                label="降序"
                value="2"/>
            </el-select>
          </template>
        </el-table-column>
        <el-table-column align="center" prop="columnCheck" label="必填" width="100">
          <template slot-scope="scope">
            <el-tooltip :content="scope.row.columnCheck === 'true' ?'校验必填':'不校验'" placement="top">
              <el-switch
                v-model="data[scope.$index].columnCheck"
                active-color="#13ce66"
                inactive-color="#ff4949"
                active-value="true"
                inactive-value="false"/>
            </el-tooltip>
          </template>
        </el-table-column>
        <el-table-column align="center" prop="columnShow" label="列表" width="100">
          <template slot-scope="scope">
            <el-tooltip :content="scope.row.columnShow === 'true' ?'显示':'不显示'" placement="top">
              <el-switch
                v-model="data[scope.$index].columnShow"
                active-color="#13ce66"
                inactive-color="#ff4949"
                active-value="true"
                inactive-value="false"/>
            </el-tooltip>
          </template>
        </el-table-column>
        <el-table-column align="center" prop="isFormShow" label="表单" width="100">
          <template slot-scope="scope">
            <el-tooltip :content="scope.row.isFormShow === 'true' ?'显示':'不显示'" placement="top">
              <el-switch
                v-model="data[scope.$index].isFormShow"
                active-color="#13ce66"
                inactive-color="#ff4949"
                active-value="true"
                inactive-value="false"/>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>
      <div slot="footer" class="dialog-footer">
        <el-button size="small" @click="cancel">取消</el-button>
        <el-button :loading="genLoading" size="small" type="primary" @click="doSubmit">生成</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import initData from '@/mixins/initData'
import initDict from '@/mixins/initDict'
import { generator, refresh } from '@/api/generator'
import { list } from '@/api/dict'
export default {
  name: 'Generator',
  mixins: [initData, initDict],
  props: {
    name: {
      type: String,
      required: true
    }
  },
  data() {
    return {
      genLoading: false, dialog: false, columnQuery: '',
      dictList: [],
      form: { adminController: 'true', clientController: 'true', adminPage: 'true', domain: 'true', dialogOrTab: 'dialog' }
    }
  },
  created() {
    this.$nextTick(() => {
      // 加载数据字典
      this.getDict('data_type')
    })
  },
  mounted() {
    this.getDictList()
  },
  methods: {
    getDictList() {
      list({ size: 1000 }).then(res => {
        this.dictList = res.list
      })
    },
    to() {
      this.dialog = true
      this.time = 130
      this.$nextTick(() => {
        this.init()
      })
    },
    beforeInit() {
      this.url = 'adminapi/generator/columns'
      const tableName = this.name
      this.params = { tableName }
      return true
    },
    cancel() {
      this.dialog = false
    },
    refresh() {
      refresh(this.name).then(res => {
        this.$notify({
          title: '刷新成功',
          type: 'success',
          duration: 2500
        })
        this.dialog = false
        this.genLoading = false
      })
    },
    doSubmit() {
      this.genLoading = true
      generator({ columnInfoStr: JSON.stringify(this.data) }, this.name, this.form).then(res => {
        this.$notify({
          title: '生成成功',
          type: 'success',
          duration: 2500
        })
        this.dialog = false
        this.genLoading = false
      }).catch(err => {
        // this.dialog = false
        this.genLoading = false
        console.log('>>>>generator>>>>>', err)
      })
    }
  }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
  /deep/ .edit-input {
    .el-input__inner {
      border: none;
    }
  }
</style>
