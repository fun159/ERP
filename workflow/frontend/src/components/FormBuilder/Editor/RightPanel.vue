<template>
  <el-tabs
    id="form-design-right"
    v-model="formDesign.activeName"
    class="form-design"
    style="border-left: 1px solid #eee;padding: 0 10px;overflow: auto;height: 100%;"
  >
    <el-tab-pane v-show="formDesign.showType" label="字段属性" name="1">
      <item-input
        v-if="formDesign.showType === 'input'"
        :prop-data="formDesign.activeItem"
      />
      <item-text-area
        v-if="formDesign.showType === 'textarea'"
        :prop-data="formDesign.activeItem"
      />
      <item-radio
        v-if="formDesign.showType === 'radio'"
        :prop-data="formDesign.activeItem"
      />
      <item-number
        v-if="formDesign.showType === 'number'"
        :prop-data="formDesign.activeItem"
      />
      <item-checkbox
        v-if="formDesign.showType === 'checkbox'"
        :prop-data="formDesign.activeItem"
      />
      <item-date-time
        v-if="formDesign.showType === 'datetime'"
        :prop-data="formDesign.activeItem"
      />
      <item-select
        v-if="formDesign.showType === 'select'"
        :prop-data="formDesign.activeItem"
      />
      <item-switch
        v-if="formDesign.showType === 'switch'"
        :prop-data="formDesign.activeItem"
      />
      <item-img
        v-if="formDesign.showType === 'img'"
        :prop-data="formDesign.activeItem"
      />
      <item-grid
        v-if="formDesign.showType === 'grid'"
        :prop-data="formDesign.activeItem"
      />
      <item-color-picker
        v-if="formDesign.showType === 'colorPicker'"
        :prop-data="formDesign.activeItem"
      />
      <item-file
        v-if="formDesign.showType === 'file'"
        :prop-data="formDesign.activeItem"
      />
      <item-html
        v-if="formDesign.showType === 'html'"
        :prop-data="formDesign.activeItem"
      />
      <item-organization
        v-if="formDesign.showType === 'organization'"
        :prop-data="formDesign.activeItem"
      />
      <item-rate
        v-if="formDesign.showType === 'rate'"
        :prop-data="formDesign.activeItem"
      />
      <item-red-title
        v-if="formDesign.showType === 'redTitle'"
        :prop-data="formDesign.activeItem"
      />
      <item-role
        v-if="formDesign.showType === 'role'"
        :prop-data="formDesign.activeItem"
      />
      <item-slider
        v-if="formDesign.showType === 'slider'"
        :prop-data="formDesign.activeItem"
      />
      <item-sub-table
        v-if="formDesign.showType === 'subtable'"
        :prop-data="formDesign.activeItem"
      />
      <item-text
        v-if="formDesign.showType === 'itemText'"
        :prop-data="formDesign.activeItem"
      />
      <item-user
        v-if="formDesign.showType === 'user'"
        :prop-data="formDesign.activeItem"
      />
    </el-tab-pane>

    <el-tab-pane label="表单属性" name="2">
      <el-form label-position="top" label-width="80px" size="mini">
        <el-form-item label="标签对齐方式">
          <el-radio-group v-model="formAttr.align">
            <el-radio-button label="left">左对齐</el-radio-button>
            <el-radio-button label="right">右对齐</el-radio-button>
            <el-radio-button label="top">顶部对齐</el-radio-button>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="组件尺寸">
          <el-radio-group v-model="formAttr.size">
            <el-radio-button label="large">大</el-radio-button>
            <el-radio-button label="medium">中等</el-radio-button>
            <el-radio-button label="small ">小</el-radio-button>
            <el-radio-button label="mini ">迷你</el-radio-button>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="表单字段宽度">
          <el-input v-model="formAttr.labelWidth" />
        </el-form-item>
      </el-form>
    </el-tab-pane>
  </el-tabs>
</template>
<script>
import ItemCheckbox from '@/components/FormBuilder/Editor/metadata/ItemCheckbox'
import ItemColorPicker from '@/components/FormBuilder/Editor/metadata/ItemColorPicker'
import ItemDateTime from '@/components/FormBuilder/Editor/metadata/ItemDateTime'
import ItemFile from '@/components/FormBuilder/Editor/metadata/ItemFile'
import ItemGrid from '@/components/FormBuilder/Editor/metadata/ItemGrid'
import ItemHtml from '@/components/FormBuilder/Editor/metadata/ItemHtml'
import ItemImg from '@/components/FormBuilder/Editor/metadata/ItemImg'
import ItemInput from '@/components/FormBuilder/Editor/metadata/ItemInput'
import ItemNumber from '@/components/FormBuilder/Editor/metadata/ItemNumber'
import ItemOrganization from '@/components/FormBuilder/Editor/metadata/ItemOrganization'
import ItemRadio from '@/components/FormBuilder/Editor/metadata/ItemRadio'
import ItemRate from '@/components/FormBuilder/Editor/metadata/ItemRate'
import ItemRedTitle from '@/components/FormBuilder/Editor/metadata/ItemRedTitle'
import ItemRole from '@/components/FormBuilder/Editor/metadata/ItemRole'
import ItemSelect from '@/components/FormBuilder/Editor/metadata/ItemSelect'
import ItemSlider from '@/components/FormBuilder/Editor/metadata/ItemSlider'
import ItemSubTable from '@/components/FormBuilder/Editor/metadata/ItemSubTable'
import ItemSwitch from '@/components/FormBuilder/Editor/metadata/ItemSwitch'
import ItemText from '@/components/FormBuilder/Editor/metadata/ItemText'
import ItemTextArea from '@/components/FormBuilder/Editor/metadata/ItemTextArea'
import ItemUser from '@/components/FormBuilder/Editor/metadata/ItemUser'

export default {
  name: 'RightPanel',
  components: {
    ItemCheckbox,
    ItemColorPicker,
    ItemDateTime,
    ItemFile,
    ItemGrid,
    ItemHtml,
    ItemImg,
    ItemInput,
    ItemNumber,
    ItemOrganization,
    ItemRadio,
    ItemRate,
    ItemRedTitle,
    ItemRole,
    ItemSelect,
    ItemSlider,
    ItemSubTable,
    ItemSwitch,
    ItemText,
    ItemTextArea,
    ItemUser
  },
  props: {
  },
  computed: {
    formDesign() {
      return this.$store.state.formDesign
    },
    formAttr() {
      return this.$store.state.formDesign.formAttr
    }
  },
  watch: {
    formAttr: {
      handler: function(value, oldValue) {
        this.$store.commit('formDesign/updateFormAttr', value)
      },
      deep: true
    }
  }
}
</script>
