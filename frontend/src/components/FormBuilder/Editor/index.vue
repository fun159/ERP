<template>
  <div style="padding: 10px 20px; height: 100vh">
    <el-row :gutter="20">
      <el-col :span="5" class="scroll-y">
        <left-menu />
      </el-col>
      <el-col :span="14" :class="{'fd-main': formDesign.itemList.length === 0, 'scroll-y': true}">
        <middle-panel />
      </el-col>
      <el-col :span="5" class="scroll-y">
        <div style="margin-bottom: 10px;">
          <el-button
            type="primary"
            icon="el-icon-check"
            size="mini"
            style="margin: 0 5px 10px 10px;"
            @click="dialogVisible = true"
          >保存</el-button>
          <el-button
            v-if="formDataId > 0"
            type="primary"
            icon="el-icon-check"
            size="mini"
            style="margin: 0 5px 10px 10px;"
            @click="editForm"
          >编辑表单数据</el-button>
          <el-button
            v-if="showNewVersion"
            type="primary"
            icon="el-icon-check"
            size="mini"
            style="margin: 0 5px 10px 10px;"
            @click="dialogVisible_newVersion = true"
          >保存新版本</el-button>
          <el-button
            type="info"
            icon="el-icon-view"
            size="mini"
            style="margin: 0 5px 10px 10px;"
            @click="showPreview"
          >预览</el-button>
        </div>
        <right-panel />
      </el-col>
    </el-row>

    <el-dialog :visible.sync="dialogFormVisible" title="表单预览" append-to-body custom-class="form-design-main">
      <el-form
        ref="rules"
        :label-position="formAttr.align"
        :label-width="formAttr.labelWidth"
        :size="formAttr.size"
        :rules="rules"
        :model="previewFormData"
      >
        <template v-for="(item, i) in itemListPreview">
          <custom-form :key="i" :item="item" :form-value="previewFormData" />
        </template>
        <el-form-item>
          <el-button type="primary" @click="submitForm('rules')">模拟提交表单</el-button>
        </el-form-item>
      </el-form>

      <div slot="footer" class="dialog-footer">
        <el-button @click="closePreviewDialog()">取 消</el-button>
        <el-button type="primary" @click="closePreviewDialog()">确 定</el-button>
      </div>
    </el-dialog>

    <el-dialog :visible.sync="dialogVisible" title="保存" append-to-body>
      <el-form ref="saveForm" :model="formBean" :rules="saveFormRules" label-position="left">
        <el-form-item label="名称" prop="name">
          <el-input v-model="formBean.name" placeholder="名称" clearable style="width: 100%;" />
        </el-form-item>
        <el-form-item label="备注" prop="description">
          <el-input
            v-model="formBean.description"
            :autosize="{ minRows: 2, maxRows: 4}"
            style="width: 100%;"
            type="textarea"
            placeholder="请输入备注"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="save">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import common from '@/utils/common'
import formBuilderUtil from '@/utils/form-builder'
import CustomForm from '@/components/CustomForm'

import LeftMenu from '@/components/FormBuilder/Editor/LeftMenu'
import MiddlePanel from '@/components/FormBuilder/Editor/MiddlePanel/index'
import RightPanel from '@/components/FormBuilder/Editor/RightPanel'

import { getFormData, saveForm, saveFormData } from '@/api/form'

export default {
  components: {
    LeftMenu,
    MiddlePanel,
    RightPanel,
    CustomForm
  },
  filters: {
    labelWidth(value) {
      return `${value}px`
    }
  },
  props: {
    formBean: {
      type: Object,
      default: function() {
        return {
          name: '',
          description: ''
        }
      }
    }
  },
  data() {
    return {
      saveFormRules: {
        name: [
          { required: true, message: '请输入表单名称', trigger: 'blur' },
          { min: 1, max: 100, message: '长度在 1 到 100 个字符', trigger: 'blur' }
        ],
        description: [
          { min: 0, max: 200, message: '长度在 0 到 200 个字符', trigger: 'blur' }
        ]
      },
      activeName: '1',
      dialogFormVisible: false,
      dataListLoading: false,
      dialogVisible: false,
      dialogVisible_newVersion: false,
      tabIndex: '0',
      saveData: {
        columnList: [
        ],
        metadata: '',
        name: '',
        description: ''
      },
      dataForm: {
        name: '',
        code: ''
      },
      dataList: [],
      pageIndex: 1,
      pageSize: 10,
      totalPage: 0,
      columnList: [],
      columnList_extend: [],
      rules: {},
      defaultValueList: [],
      id: '',
      itemListPreview: [],
      previewFormData: {},
      // 测试用
      formDataId: 0
    }
  },
  computed: {
    showNewVersion() {
      return !common.isEmpty(this.id)
    },
    formDesign() {
      return this.$store.state.formDesign
    },
    formAttr() {
      return this.$store.state.formDesign.formAttr
    },
    userInfo() {
      return this.$store.state.user.user
    }
  },
  mounted() {
  },
  beforeDestroy() {
    this.$store.dispatch('formDesign/setFormList', [])
  },
  methods: {
    showPreview() {
      this.itemListPreview = common.deepClone(this.formDesign.itemList)
      const rules = {}
      formBuilderUtil.buildRules(this.itemListPreview, rules)
      this.rules = rules
      this.previewFormData = {}
      this.initFormData()
      this.dialogFormVisible = true
    },
    initFormData() {
      for (const item of this.itemListPreview) {
        if (!this.previewFormData[item.key]) {
          if (item.type === 'subtable' || item.type === 'checkbox' || item.type === 'file' || item.type === 'img' ||
            item.type === 'role' || item.type === 'user' || item.type === 'organization') {
            this.$set(this.previewFormData, item.key, [])
          } else {
            this.$set(this.previewFormData, item.key, item.options.defaultValue)
          }
        }
      }
    },
    handleClick(tab, event) {
    },
    submitForm(formName) {
      this.$refs[formName].validate(valid => {
        if (valid) {
          console.info(JSON.stringify(this.previewFormData))
          if (this.formBean.id) {
            const formData = {
              id: this.formDataId,
              formId: this.formBean.id,
              formData: JSON.stringify(this.previewFormData)
            }
            saveFormData(formData).then(response => {
              this.$message({
                message: '保存成功',
                type: 'success'
              })
              this.formDataId = response.data.id
              this.dialogFormVisible = false
            })
          }
        } else {
          console.info('not valid')
          return false
        }
      })
    },
    editForm() {
      getFormData(this.formDataId).then(response => {
        this.previewFormData = JSON.parse(response.data.formData)
        this.dialogFormVisible = true
      })
    },
    // 保存数据
    save() {
      this.$refs['saveForm'].validate((valid) => {
        if (valid) {
          this.formBean.metadata = JSON.stringify(this.formDesign.itemList)
          this.formBean.tenantId = this.userInfo.tenantId
          this.formBean.formAttr = JSON.stringify(this.formAttr)
          this.columnList = []
          this.dataListLoading = true
          common.loading.show()
          saveForm(this.formBean)
            .then(({ success, msg }) => {
              common.loading.hide()
              if (success) {
                this.$message({
                  message: '保存成功',
                  type: 'success'
                })
                this.formBean.id = msg.id
                this.dialogVisible = false
              } else {
                this.$message.error(msg)
              }
            })
            .catch(() => { common.loading.hide() })
        } else {
          return false
        }
      })
    },
    closePreviewDialog() {
      this.previewFormData = false
      this.$set(this, 'itemListPreview', [])
      this.$set(this, 'previewFormData', {})
      this.dialogFormVisible = false
    }
  }
}
</script>

<style lang="css" scoped>
  .form-design .el-tabs__nav {
    width: 100%;
  }
  .form-design .el-tabs__nav .el-tabs__active-bar {
    width: 50%;
    transform: translateX(0px);
  }
  .form-design .el-tabs__nav .el-tabs__item {
    width: 50%;
    text-align: center;
  }
  .form-design .el-tabs__header {
    position: fixed;
    width: 232px;
    height: 40px;
    z-index: 1;
    background-color: #fff;
  }
  .form-design .el-tabs__content {
    position: relative;
    top: 55px;
  }
  .form-design .el-form-item__label {
    line-height: 20px;
  }
  .fd-main {
    background: url(data:image/png;base64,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)
    no-repeat center 100px;
  }
  .scroll-y {
    height: 100vh;
    overflow: scroll;
  }
</style>

