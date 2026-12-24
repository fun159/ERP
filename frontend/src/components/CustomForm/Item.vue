<template>
  <div>
    <el-input
      v-if="item.type === 'input'"
      :key="item.key"
      v-model="formValue[item.key]"
      :placeholder="item.options.placeholder"
      :disabled="item.options.disabled"
      :readonly="readOnly || item.options.readonly"
      :style="{width: item.options.width}"
    />
    <el-input
      v-if="item.type === 'textarea'"
      :key="item.key"
      v-model="formValue[item.key]"
      :placeholder="item.options.placeholder"
      :disabled="item.options.disabled"
      :readonly="readOnly || item.options.readonly"
      :rows="5"
      :style="{width: item.options.width}"
      type="textarea"
    />
    <el-rate
      v-if="item.type === 'rate'"
      :key="item.key"
      v-model="formValue[item.key]"
      :disabled="item.options.disabled"
      :readonly="readOnly || item.options.readonly"
    />
    <el-color-picker
      v-if="item.type === 'colorPicker'"
      :key="item.key"
      v-model="formValue[item.key]"
      :disabled="item.options.disabled"
      :readonly="readOnly || item.options.readonly"
    />
    <el-slider
      v-if="item.type === 'slider'"
      :key="item.key"
      v-model="formValue[item.key]"
      :disabled="item.options.disabled"
      :readonly="readOnly || item.options.readonly"
      :min="item.options.range[0]"
      :max="item.options.range[1]"
      :step="item.options.step"
      :show-tooltip="true"
    />
    <div
      v-if="item.type === 'itemText'"
      :key="item.key"
      :style="{width: item.options.width}"
    >
      {{ item.options.defaultValue }}
    </div>
    <el-input-number
      v-if="item.type === 'number'"
      :key="item.key"
      v-model="formValue[item.key]"
      :disabled="item.options.disabled"
      :readonly="readOnly || item.options.readonly"
      :style="{width: item.options.width}"
      :min="item.options.min"
      :max="item.options.max"
    />
    <el-radio-group
      v-if="item.type === 'radio'"
      :key="item.key"
      v-model="formValue[item.key]"
      :disabled="item.options.disabled"
      :readonly="readOnly || item.options.readonly"
      :style="{width: item.options.width}"
      @change="updateItem"
    >
      <el-radio
        v-for="(p, i) in item.options.option"
        :key="i"
        :label="p.value"
      >{{ p.label }}</el-radio>
    </el-radio-group>
    <el-checkbox-group
      v-if="item.type === 'checkbox'"
      :key="item.key"
      v-model="formValue[item.key]"
      :disabled="item.options.disabled"
      :readonly="readOnly || item.options.readonly"
      :style="{width: item.options.width}"
      @change="updateItem"
    >
      <el-checkbox
        v-for="(o, i) in item.options.option"
        :key="i"
        :label="o.value"
      >{{ o.label }}</el-checkbox>
    </el-checkbox-group>
    <el-select
      v-if="item.type === 'select'"
      :key="item.key"
      v-model="formValue[item.key]"
      :placeholder="item.options.placeholder"
      :style="{width: item.options.width}"
      :readonly="readOnly || item.options.readonly"
      :disabled="item.options.disabled"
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
      :key="item.key"
      v-model="formValue[item.key]"
      :style="{width: item.options.width}"
      :readonly="readOnly || item.options.readonly"
      :disabled="item.options.disabled"
      active-color="#13ce66"
      inactive-color="#EEEEEE"
    />
    <el-date-picker
      v-if="isDatePicker"
      :key="item.key"
      v-model="formValue[item.key]"
      :type="item.options.format[0]"
      :placeholder="item.options.placeholder"
      :format="item.options.format[1]"
      :style="{width: item.options.width}"
      :disabled="item.options.disabled"
      :value-format="'yyyy-MM-dd HH:mm:ss'"
    />
    <el-time-picker
      v-if="isTimePicker"
      :key="item.key"
      v-model="formValue[item.key]"
      :placeholder="item.options.placeholder"
      :style="{width: item.options.width}"
      :format="item.options.format[1]"
      :value-format="'1917-01-01 HH:mm:ss'"
    />
    <el-upload
      v-if="item.type === 'img'"
      :key="item.key"
      :action="'/api/file/upload?token=' + userToken"
      :limit="item.options.limit"
      :file-list="formValue[item.key]"
      :disabled="item.options.disabled"
      :on-success="fileUploadSuccess"
      :on-error="fileUploadError"
      :on-remove="fileRemove"
      class="upload-demo"
      list-type="picture-card"
    >
      <i class="el-icon-plus" />
      <div slot="tip" class="el-upload__tip">{{ item.options.tip }}</div>
    </el-upload>
    <el-upload
      v-if="item.type === 'file'"
      :key="item.key"
      :action="'/api/file/upload?token=' + userToken"
      :limit="item.options.limit"
      :file-list="formValue[item.key]"
      :disabled="item.options.disabled"
      :on-success="fileUploadSuccess"
      :on-error="fileUploadError"
      :on-remove="fileRemove"
      class="upload-demo"
      multiple
    >
      <el-button size="small" type="primary">点击上传</el-button>
      <div slot="tip" class="el-upload__tip">{{ item.options.tip }}</div>
    </el-upload>

    <vue-editor v-if="item.type === 'html'" v-model="formValue[item.key]" use-custom-image-handler @imageAdded="handleImageAdded" />

    <treeselect
      v-if="item.type === 'organization'"
      :key="item.key"
      v-model="formValue[item.key]"
      :multiple="true"
      :flat="true"
      :options="organizationList"
      :style="{width: item.options.width}"
      :placeholder="'请选择'"
      :no-children-text="'没有子节点'"
      :no-option-text="'没有选项'"
      :no-results-text="'没有结果'"
      :value-format="'object'"
    />

    <treeselect
      v-if="item.type === 'role'"
      :key="item.key"
      v-model="formValue[item.key]"
      :multiple="true"
      :flat="true"
      :options="roleList"
      :style="{width: item.options.width}"
      :placeholder="'请选择'"
      :no-children-text="'没有子节点'"
      :no-option-text="'没有选项'"
      :no-results-text="'没有结果'"
      :value-format="'object'"
    />

    <treeselect
      v-if="item.type === 'user'"
      :key="item.key"
      v-model="formValue[item.key]"
      :multiple="true"
      :flat="true"
      :disable-branch-nodes="true"
      :options="userList"
      :style="{width: item.options.width}"
      :placeholder="'请选择'"
      :no-children-text="'没有子节点'"
      :no-option-text="'没有选项'"
      :no-results-text="'没有结果'"
      :value-format="'object'"
    />
  </div>
</template>

<script>
import { uploadImg } from '@/api/form'
import { VueEditor } from 'vue2-editor'
import Treeselect from '@riophae/vue-treeselect'
import '@riophae/vue-treeselect/dist/vue-treeselect.css'

export default {
  name: 'Item',
  components: {
    VueEditor,
    Treeselect
  },
  props: {
    item: {
      type: Object,
      required: true
    },
    readOnly: {
      type: Boolean,
      default: false
    },
    formValue: {
      type: Object,
      default: function() {
        return {}
      }
    }
  },
  data() {
    return {
    }
  },
  computed: {
    itemValue: function() {
      return this.formValue[this.item.key]
    },
    userToken: function() {
      return this.$store.state.user.token
    },
    tenantId: function() {
      return this.$store.state.user.user.tenantId
    },
    roleList: function() {
      return this.$store.state.user.roleList
    },
    organizationList: function() {
      return this.$store.state.user.organizationList
    },
    userList: function() {
      return this.$store.state.user.userList
    },
    isDatePicker: function() {
      return this.item.type === 'datetime' && ['year', 'month', 'date', 'datetime'].indexOf(this.item.options.format[0]) >= 0
    },
    isTimePicker: function() {
      return this.item.type === 'datetime' && ['hm', 'hms'].indexOf(this.item.options.format[0]) >= 0
    }
  },
  created() {
    this.initFormValue()
  },
  mounted() {
    this.initFormValue()
  },
  methods: {
    initFormValue() {
      if (!this.formValue[this.item.key]) {
        if (this.item.type === 'subtable' || this.item.type === 'checkbox' || this.item.type === 'file' || this.item.type === 'img' ||
          this.item.type === 'role' || this.item.type === 'user' || this.item.type === 'organization') {
          this.$set(this.formValue, this.item.key, [])
        } else if (this.item.type === 'slider') {
          this.$set(this.formValue, this.item.key, this.item.options.range[0])
        } else if (this.item.type === 'switch') {
          this.$set(this.formValue, this.item.key, false)
        } else if (this.item.type === 'rate') {
          this.$set(this.formValue, this.item.key, 0)
        } else {
          this.$set(this.formValue, this.item.key, '')
        }
      }
    },
    updateItem() {
      this.$forceUpdate()
    },
    fileUploadSuccess(response, file, fileList) {
      const uploadFiles = this.formValue[this.item.key]
      uploadFiles.push(response.data)
    },
    fileRemove(file, fileList) {
      const uploadFiles = this.formValue[this.item.key]
      if (uploadFiles) {
        const index = uploadFiles.findIndex(f => f.url === file.url)
        uploadFiles.splice(index, 1)
      }
    },
    fileUploadError(err, file, fileList) {
      this.$message.error(err)
    },
    handleImageAdded(file, Editor, cursorLocation, resetUploader) {
      console.info(123123)
      const formData = new FormData()
      formData.append('image', file)

      uploadImg(this.userToken, file)
        .then(result => {
          const url = result.data.url // Get url from response
          Editor.insertEmbed(cursorLocation, 'image', url)
          resetUploader()
        })
        .catch(err => {
          console.log(err)
        })
    }
  }
}
</script>

<style>
  .ql-editing {
    left: 0 !important;
  }
</style>
