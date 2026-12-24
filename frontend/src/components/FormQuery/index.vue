<template>
  <el-form ref="form" :model="queryData" label-width="100px">
    <el-row :gutter="20">
      <el-col v-for="(item, index) in itemList" :key="index" :span="24 / cols" style="margin-top: 10px">
        <el-form-item :label="item.title">
          <el-input
            v-if="item.type === 'input' || item.type === 'textarea'"
            v-model="queryData[item.key]"
          />
          <el-checkbox-group
            v-if="item.type === 'checkbox'"
            v-model="queryData[item.key]"
          >
            <el-checkbox
              v-for="(o, i) in item.options.option"
              :key="i"
              :label="o.value"
            >{{ o.label }}</el-checkbox>
          </el-checkbox-group>
          <el-date-picker
            v-if="isDatePicker(item)"
            v-model="queryData[item.key]"
            :type="datePickerType(item)"
            :format="item.options.format[1]"
            :unlink-panels="isRange(item)"
            :value-format="'yyyy-MM-dd HH:mm:ss'"
            :picker-options="pickerOptions"
            style="width: 100%"
          />
          <el-time-picker
            v-if="isTimePicker(item)"
            v-model="queryData[item.key]"
            :is-range="isRange(item)"
            :format="item.options.format[1]"
            :value-format="'1917-01-01 HH:mm:ss'"
            style="width: 100%"
          />
          <el-rate
            v-if="item.type === 'rate'"
            v-model="queryData[item.key]"
          />
          <el-slider
            v-if="item.type === 'slider'"
            v-model="queryData[item.key]"
            :min="item.options.range[0]"
            :max="item.options.range[1]"
            :step="item.options.step"
            :show-tooltip="true"
          />
          <el-input-number
            v-if="item.type === 'number'"
            v-model="queryData[item.key]"
            :min="item.options.min"
            :max="item.options.max"
          />
          <el-radio-group
            v-if="item.type === 'radio'"
            v-model="queryData[item.key]"
          >
            <el-radio
              v-for="(p, i) in item.options.option"
              :key="i"
              :label="p.value"
            >{{ p.label }}</el-radio>
          </el-radio-group>
          <el-select
            v-if="item.type === 'select'"
            v-model="queryData[item.key]"
          >
            <el-option
              v-for="(o, i) in item.options.option"
              :key="i"
              :label="o.label"
              :value="o.value"
            />
          </el-select>
          <el-switch
            v-if="item.type === 'switch'"
            v-model="queryData[item.key]"
            active-color="#13ce66"
            inactive-color="#EEEEEE"
          />

          <treeselect
            v-if="item.type === 'organization'"
            v-model="queryData[item.key]"
            :multiple="true"
            :flat="true"
            :options="organizationList"
            :placeholder="'请选择'"
            :no-children-text="'没有子节点'"
            :no-option-text="'没有选项'"
            :no-results-text="'没有结果'"
            style="width: 90%"
          />

          <treeselect
            v-if="item.type === 'role'"
            v-model="queryData[item.key]"
            :multiple="true"
            :flat="true"
            :options="roleList"
            :placeholder="'请选择'"
            :no-children-text="'没有子节点'"
            :no-option-text="'没有选项'"
            :no-results-text="'没有结果'"
            style="width: 90%"
          />

          <treeselect
            v-if="item.type === 'user'"
            v-model="queryData[item.key]"
            :multiple="true"
            :flat="true"
            :disable-branch-nodes="true"
            :options="userList"
            :placeholder="'请选择'"
            :no-children-text="'没有子节点'"
            :no-option-text="'没有选项'"
            :no-results-text="'没有结果'"
            style="width: 90%"
          />
        </el-form-item>

      </el-col>
    </el-row>
    <el-button type="primary" @click="queryForm()">模拟查询数据</el-button>
  </el-form>
</template>

<script>
import Treeselect from '@riophae/vue-treeselect'
import '@riophae/vue-treeselect/dist/vue-treeselect.css'
import { filterFormData } from '@/api/form'

export default {
  name: 'FormQuery',
  components: {
    Treeselect
  },
  props: {
    itemList: {
      type: Array,
      required: true
    },
    cols: {
      type: Number,
      default: 3
    },
    formId: {
      type: String,
      required: true
    },
    tenantId: {
      type: Number,
      required: true
    }
  },
  data() {
    return {
      queryData: {},
      pickerOptions: {
        shortcuts: [{
          text: '最近一周',
          onClick(picker) {
            const end = new Date()
            const start = new Date()
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 7)
            picker.$emit('pick', [start, end])
          }
        }, {
          text: '最近一个月',
          onClick(picker) {
            const end = new Date()
            const start = new Date()
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 30)
            picker.$emit('pick', [start, end])
          }
        }, {
          text: '最近三个月',
          onClick(picker) {
            const end = new Date()
            const start = new Date()
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 90)
            picker.$emit('pick', [start, end])
          }
        }]
      }
    }
  },
  computed: {
    roleList: function() {
      return this.$store.state.user.roleList
    },
    organizationList: function() {
      return this.$store.state.user.organizationList
    },
    userList: function() {
      return this.$store.state.user.userList
    }
  },
  watch: {
    itemList: function(val) {
      this.initFormData(val)
    }
  },
  created() {
  },
  mounted() {
    this.initFormData(this.itemList)
  },
  methods: {
    isDatePicker(item) {
      return item.type === 'datetime' && ['year', 'month', 'date', 'datetime'].indexOf(item.options.format[0]) >= 0
    },
    datePickerType(item) {
      if (this.isRange(item)) {
        if (item.options.format[0] === 'datetime') {
          return 'datetimerange'
        } else {
          return 'daterange'
        }
      } else {
        return item.options.format[0]
      }
    },
    isTimePicker(item) {
      return item.type === 'datetime' && ['hm', 'hms'].indexOf(item.options.format[0]) >= 0
    },
    isRange(item) {
      return item.options.query.con === 'btn'
    },
    initFormData(itemList) {
      for (const item of itemList) {
        if (!this.queryData[item.key]) {
          if (item.type === 'subtable' || item.type === 'checkbox' || item.type === 'file' || item.type === 'img' ||
            item.type === 'role' || item.type === 'user' || item.type === 'organization') {
            this.$set(this.queryData, item.key, [])
          } else if (item.type === 'slider') {
            this.$set(this.queryData, item.key, item.options.range[0])
          } else if (item.type === 'switch') {
            this.$set(this.queryData, item.key, false)
          } else if (item.type === 'rate') {
            this.$set(this.queryData, item.key, 0)
          } else {
            this.$set(this.queryData, item.key, '')
          }
        }
      }
    },
    queryForm() {
      const filterData = {}
      for (const item of this.itemList) {
        const v = this.queryData[item.key]
        const con = item.options.query.con
        if (con === 'in' || con === 'btn') {
          if (v && v.length > 0) {
            filterData[item.key] = con + ':' + item.type + ':' + JSON.stringify(v)
          }
        } else {
          filterData[item.key] = con + ':' + item.type + ':' + v
        }
      }
      console.info(filterData)
      filterFormData(this.tenantId, this.formId, filterData).then(response => {
        console.info(response.data.content)
      })
    }
  }
}
</script>

<style scoped>

</style>
