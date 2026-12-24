<template>
  <div>
    <form-input-item
      v-if="item.type !== 'grid' && item.type !== 'subtable' && item.type !== 'title' && item.type !== 'redTitle'"
      :item="item"
      :form-value="formValue"
    />
    <red-title
      v-if="item.type === 'redTitle'"
      :item="item"
    />
    <div
      v-if="item.type === 'subtable'"
    >
      <el-table
        :data="formValue[item.key]"
        border
        :style="{width: item.options.width}"
      >
        <el-table-column
          v-for="(col, i) in item.cols"
          :key="i"
          :label="col.title"
          :prop="col.key"
        >
          <template slot-scope="scope">
            <form-input-item-view :item="col" :item-value="scope.row[col.key]" />
          </template>
        </el-table-column>

        <el-table-column
          fixed="right"
          label="操作"
          width="100"
        >
          <template slot-scope="scope">
            <el-button type="text" size="small" @click="handDeleteSubTableRow(scope.$index, scope.row)">删除</el-button>
            <el-button type="text" size="small" @click="handelEditSubTableRow(scope.$index, scope.row)">编辑</el-button>
          </template>
        </el-table-column>
      </el-table>
      <button type="button" class="el-button el-button--text el-button--small" @click="addSubTableRow">
        <i class="el-icon-plus" />
        <span>添加</span>
      </button>
      <el-dialog :title="'添加' + item.title" :visible.sync="subTableDialogVisible" append-to-body>
        <el-form ref="subTableRowForm" :model="subTableRowData" :rules="subTableRowRules">
          <form-input-item
            v-for="(subTableItem, i) in item.cols"
            :key="i"
            :item="subTableItem"
            :form-value.sync="subTableRowData"
          />
        </el-form>

        <div slot="footer" class="dialog-footer">
          <el-button @click="subTableDialogVisible = false">取 消</el-button>
          <el-button type="primary" @click="saveSubTableRow">确 定</el-button>
        </div>
      </el-dialog>
    </div>
    <el-row v-if="item.type === 'grid'" :gutter="10">
      <el-col v-for="(col, i) in item.cols" :key="i" :span="col.span" class="col">
        <template v-for="(colItem, j) in col.list">
          <form-input-item :key="j" :item="colItem" :form-value="formValue" />
        </template>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import RedTitle from '@/components/FormBuilder/Editor/MiddlePanel/RedTitle'
import FormInputItem from '@/components/CustomForm/FormInputItem'
import FormInputItemView from '@/components/CustomForm/View/FormInputItemView'
import formBuilderUtil from '@/utils/form-builder'
import { MessageBox } from 'element-ui'
import common from '@/utils/common'

export default {
  name: 'CustomForm',
  components: {
    FormInputItem,
    FormInputItemView,
    RedTitle
  },
  props: {
    item: {
      type: Object,
      default: function() {
        return {}
      }
    },
    formValue: {
      type: Object,
      default: function() {
        return {}
      }
    },
    edit: {
      // 是：编辑状态，否：查看状态
      type: Boolean,
      default: true
    },
    viewItemWhenEdit: {
      // 当出于编辑状态，表示这些元素查看
      type: Array,
      default: function() {
        return []
      }
    },
    editItemWhenView: {
      // 当出于查看状态，表示这些元素编辑
      type: Array,
      default: function() {
        return []
      }
    }
  },
  data: function() {
    return {
      subTableRow: [],
      subTableDialogVisible: false,
      subTableRowData: {},
      editRow: false,
      editRowIndex: 0
    }
  },
  computed: {
    subTableRowRules: function() {
      const rules = {}
      formBuilderUtil.buildRules(this.item.cols, rules)
      return rules
    }
  },
  created() {
  },
  mounted() {
  },
  methods: {
    saveSubTableRow: function() {
      this.$refs['subTableRowForm'].validate(valid => {
        if (valid) {
          if (this.editRow) {
            const old = this.formValue[this.item.key][this.editRowIndex]
            Object.assign(old, this.subTableRowData)
          } else {
            if (!this.formValue[this.item.key]) {
              this.formValue[this.item.key] = []
            }
            this.formValue[this.item.key].push(common.deepClone(this.subTableRowData))
          }
          this.subTableDialogVisible = false
        } else {
          return false
        }
      })
    },
    handDeleteSubTableRow: function(index, row) {
      MessageBox.confirm('确认删除', '删除', {
        confirmButtonText: '删除',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.formValue[this.item.key].splice(index, 1)
      })
    },
    handelEditSubTableRow: function(index, row) {
      this.subTableRowData = common.deepClone(row)
      this.editRow = true
      this.editRowIndex = index
      this.subTableDialogVisible = true
    },
    addSubTableRow: function() {
      if (this.item.cols.length === 0) return
      this.subTableRowData = {}
      common.initFormData(this, this.item.cols, this.subTableRowData, true)
      this.editRow = false
      common.initFormData(this, this.item.cols, this.subTableRowData)
      this.subTableDialogVisible = true
    },
    clearSubTableRowForm() {
      this.subTableRowData = {}
      common.initFormData(this, this.item.cols, this.subTableRowData)
      this.$refs['subTableRowForm'].resetFields()
    }
  }
}
</script>

<style scoped>

</style>
