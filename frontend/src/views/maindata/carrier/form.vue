<template>
  <el-dialog
    :title="title"
    :visible.sync="visible"
    :close-on-click-modal="false"
    :close-on-press-escape="!saving"
    :show-close="!saving"
    width="680px"
    top="8vh"
    append-to-body>
    <div v-loading="true" v-if="loading" class="loading"/>
    <dl v-else-if="mode === 'view'" class="details">
      <template v-for="field in fields">
        <dt :key="field.key + 'Label'">{{ field.label }}</dt>
        <dd :key="field.key">{{ displayValue(field.key) }}</dd>
      </template>
    </dl>
    <el-form v-else ref="form" :model="form" :rules="rules" :disabled="saving" size="small" label-width="100px" @submit.native.prevent="save">
      <el-form-item label="承运商名称" prop="name">
        <el-input v-model.trim="form.name" placeholder="请输入承运商全称"/>
      </el-form-item>
      <el-row :gutter="16">
        <el-col :span="12">
          <el-form-item label="联系人" prop="contactPeople">
            <el-input v-model.trim="form.contactPeople" placeholder="请输入联系人"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="电话" prop="phone">
            <el-input v-model.trim="form.phone" placeholder="手机或固定电话"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="微信" prop="weixin">
            <el-input v-model.trim="form.weixin" placeholder="微信号"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="邮箱" prop="email">
            <el-input v-model.trim="form.email" placeholder="电子邮箱"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="排序" prop="sortBy">
            <el-input-number v-model="form.sortBy" :min="1" :max="99999" :precision="0" controls-position="right" label="排序"/>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="状态" prop="status">
            <el-switch v-model="form.status" :active-value="1" :inactive-value="0" active-text="启用" inactive-text="禁用"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-form-item label="地址" prop="address">
        <el-input v-model.trim="form.address" :rows="2" type="textarea" placeholder="省、市、区及详细地址"/>
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model.trim="form.remark" :rows="2" type="textarea" placeholder="其他说明（选填）"/>
      </el-form-item>
    </el-form>
    <div slot="footer">
      <el-button :disabled="saving" size="small" @click="visible = false">{{ mode === 'view' ? '关闭' : '取消' }}</el-button>
      <el-button v-if="mode !== 'view' && !loading" :loading="saving" type="primary" size="small" @click="save">保存</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { getInfo, add, edit } from '@/api/maindata/carrier'

const maxLength = (max, label) => ({ max, message: label + '不能超过' + max + '个字符', trigger: 'blur' })
const required = label => ({ required: true, whitespace: true, message: '请输入' + label, trigger: 'blur' })

// 只提交允许编辑的字段，租户、拼音和审计信息由服务端维护。
function editableFields(data = {}) {
  return {
    name: data.name || '',
    contactPeople: data.contactPeople || '',
    phone: data.phone || '',
    weixin: data.weixin || '',
    email: data.email || '',
    address: data.address || '',
    remark: data.remark || '',
    status: data.status == null ? 1 : data.status,
    sortBy: data.sortBy == null ? 99 : data.sortBy
  }
}

export default {
  name: 'CarrierForm',
  data() {
    return {
      visible: false,
      loading: false,
      saving: false,
      mode: 'add',
      record: {},
      form: editableFields(),
      fields: [
        { key: 'name', label: '承运商名称' },
        { key: 'status', label: '状态' },
        { key: 'contactPeople', label: '联系人' },
        { key: 'phone', label: '电话' },
        { key: 'weixin', label: '微信' },
        { key: 'email', label: '邮箱' },
        { key: 'address', label: '地址' },
        { key: 'sortBy', label: '排序' },
        { key: 'remark', label: '备注' },
        { key: 'createUserName', label: '创建人' },
        { key: 'createTime', label: '创建时间' },
        { key: 'updateUserName', label: '更新人' },
        { key: 'updateTime', label: '更新时间' }
      ],
      rules: {
        name: [required('承运商名称'), maxLength(128, '承运商名称')],
        contactPeople: [required('联系人'), maxLength(128, '联系人')],
        phone: [
          required('电话'), maxLength(50, '电话'),
          { pattern: /^\+?(?=.*[0-9])[0-9() -]+$/, message: '电话格式不正确', trigger: 'blur' }
        ],
        email: [maxLength(128, '邮箱'), { type: 'email', message: '邮箱格式不正确', trigger: 'blur' }],
        weixin: [maxLength(128, '微信')],
        address: [maxLength(512, '地址')],
        remark: [maxLength(128, '备注')],
        sortBy: [{ required: true, type: 'integer', message: '请输入排序值', trigger: 'change' }]
      }
    }
  },
  computed: {
    title() {
      return { add: '新增承运商', edit: '编辑承运商', view: '承运商详情' }[this.mode]
    }
  },
  methods: {
    displayValue(key) {
      const value = this.record[key]
      if (key === 'status') return value === 1 ? '启用' : '禁用'
      return value === '' || value == null ? '—' : value
    },
    async open(mode, id) {
      if (this.loading || this.saving) return
      this.mode = mode
      this.record = {}
      this.form = editableFields()
      this.visible = true
      if (mode === 'add') {
        this.$nextTick(() => this.$refs.form.clearValidate())
        return
      }
      this.loading = true
      try {
        this.record = await getInfo(id)
        this.form = editableFields(this.record)
      } catch (error) {
        this.visible = false
      } finally {
        this.loading = false
      }
    },
    async save() {
      if (this.mode === 'view' || this.saving || this.loading || !this.visible) return
      this.saving = true
      try {
        await this.$refs.form.validate()
        if (this.mode === 'add') await add(this.form)
        else await edit({ ...this.form, id: this.record.id })
        this.visible = false
        this.$mySuccessNotify(this.mode === 'add' ? '新增成功' : '修改成功')
        this.$emit('saved', this.mode)
      } catch (error) {
        // 校验或请求失败时，保留输入内容，错误由表单或请求拦截器提示。
      } finally {
        this.saving = false
      }
    }
  }
}
</script>

<style scoped>
.loading { height: 180px; }
.el-input-number { width: 100%; }
.details {
  display: grid;
  grid-template-columns: 110px minmax(0, 1fr);
  margin: 0;
  max-height: 58vh;
  overflow-y: auto;
}
.details dt, .details dd {
  margin: 0;
  padding: 9px 14px;
  border-bottom: 1px solid #ebeef5;
  line-height: 1.5;
}
.details dt { color: #606266; background: #f5f7fa; }
.details dd { color: #303133; overflow-wrap: anywhere; white-space: pre-wrap; }
</style>
