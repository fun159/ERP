<template>
  <el-dialog
    v-dialogDrag
    :append-to-body="true"
    :visible.sync="dialog"
    :close-on-click-modal="false"
    :title="isReadOnly ? '查看租户' :(isAdd ? '新增租户' : '编辑租户')"
    width="1000px"
    @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="编码" prop="code">
        <el-input v-model="form.code" :readonly="isReadOnly" placeholder="编码" maxlength="20" />
      </el-form-item>
      <el-form-item label="名称" prop="name">
        <el-input v-model="form.name" :readonly="isReadOnly" placeholder="名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="手机号" prop="mobile">
        <el-input v-model="form.mobile" :readonly="isReadOnly" placeholder="手机号" maxlength="20" />
      </el-form-item>
      <el-form-item label="登录账号" prop="login">
        <el-input v-model="form.login" :readonly="isReadOnly" placeholder="公司电话" maxlength="20" />
      </el-form-item>
      <el-form-item label="账号密码" prop="password">
        <el-input v-model="form.password" :readonly="isReadOnly" placeholder="公司电话" maxlength="20" />
      </el-form-item>
      <el-form-item label="行业名称" prop="industryId">
        <el-select v-model="form.industryId" placeholder="请选择" style="width: 185px" @change="selectName">
          <el-option
            v-for="item in industryData"
            :key="item.id"
            :label="item.name"
            :value="item.id"/>
        </el-select>
      </el-form-item>
      <el-form-item label="公司电话" prop="companyPhone">
        <el-input v-model="form.companyPhone" :readonly="isReadOnly" placeholder="公司电话" maxlength="20" />
      </el-form-item>
      <el-form-item label="法人代表" prop="delegate">
        <el-input v-model="form.delegate" :readonly="isReadOnly" placeholder="法人" maxlength="20" />
      </el-form-item>
      <el-form-item label="汇款账号" prop="payAccount">
        <el-input v-model="form.payAccount" :readonly="isReadOnly" placeholder="汇款账号" maxlength="20" />
      </el-form-item>
      <el-form-item label="体验账号" prop="payAccount" style="width: 275px">
        <el-radio v-model="form.isExperience" label="0" size="mini">否</el-radio>
        <el-radio v-model="form.isExperience" label="1" size="mini">是</el-radio>
      </el-form-item>
      <el-form-item label="试用账号" prop="payAccount" style="width: 275px">
        <el-radio v-model="form.isTrial" label="0">否</el-radio>
        <el-radio v-model="form.isTrial" label="1">是</el-radio>
      </el-form-item>
      <el-form-item label="续费类型" prop="payAccount">
        <el-radio v-model="form.payType" label="1">按年</el-radio>
        <el-radio v-model="form.payType" label="2">终身</el-radio>
      </el-form-item>
      <el-form-item label="试用时间" prop="expiredAt">
        <el-date-picker
          v-model="form.expiredAt"
          :readonly="isReadOnly"
          type="date"
          placeholder="试用时间"
          format="yyyy-MM-dd"
          value-format="yyyy-MM-dd HH:mm:ss"
          style="width: 185px;"/>
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="form.remark" :readonly="isReadOnly" type="textarea" placeholder="备注" maxlength="50" style="width: 470px"/>
      </el-form-item>
      <el-form-item label="公司logo" prop="logo" style="width: 275px;margin-top: -20px">
        <SingleImageUpload
          :img.sync="form.logo"
          :style-object="{width:'90px',height:'90px'}"/>
      </el-form-item>
      <!--      <el-form-item label="排序" prop="sortBy">-->
      <!--        <el-input-number v-model="form.sortBy" :readonly="isReadOnly" :min="1" :max="99999" label="排序" style="width: 185px;" />-->
      <!--      </el-form-item>-->
      <el-form-item label="地址" prop="address">
        <el-input v-model="form.address" :readonly="isReadOnly" type="textarea" placeholder="地址" maxlength="20" style="width: 470px" />
      </el-form-item>
      <br>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/sys/tenant'
import { list } from '@/api/sys/industry'
import SingleImageUpload from '@/components/Upload/SingleImageUpload'
export default {
  components: { SingleImageUpload },
  props: {
    isReadOnly: {
      type: Boolean,
      default: false
    },
    isAdd: {
      type: Boolean,
      required: true
    },
    sup_this: {
      type: Object,
      default: null
    },
    dict: {
      type: Object,
      required: true
    }
  },

  data() {
    return {
      loading: false, dialog: false, industryData: [],
      rules: {
        name: [
          { required: true, message: '请输入名称', trigger: 'blur' }
        ],
        login: [
          { required: true, message: '请输入账号', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' }
        ],
        industryId: [
          { required: true, message: '请选择行业', trigger: 'change' }
        ]
      },

      form: {
        id: '',
        code: '',
        name: '',
        logo: '',
        industryId: '',
        industryName: '',
        address: '',
        companyPhone: '',
        delegate: '',
        isDeleted: '',
        payAccount: '',
        isExperience: '0',
        isTrial: '0',
        expiredAt: '',
        payType: '1',
        sortBy: 99,
        remark: '',
        mobile: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: ''
      }
    }
  },
  created() {
    this.getIndustryList()
  },
  methods: {
    cancel() {
      this.resetForm()
    },
    doSubmit() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.loading = true
          if (this.isAdd) {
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
        this.$emit('doInit')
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
        this.$emit('doInit')
      }).catch(err => {
        this.loading = false
        this.$myErrorNotify(err.message || '修改失败')
      })
    },
    resetForm() {
      this.dialog = false
      this.$refs['form'].resetFields()
      this.form = {
        id: '',
        code: '',
        name: '',
        logo: '',
        industryId: '',
        industryName: '',
        address: '',
        companyPhone: '',
        delegate: '',
        isDeleted: '',
        payAccount: '',
        isExperience: '0',
        isTrial: '0',
        expiredAt: '',
        payType: '1',
        sortBy: 99,
        remark: '',
        mobile: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: ''
      }
    },
    getIndustryList() {
      list({ page: 1, size: 10 }).then(res => {
        this.industryData = res.list
      }).catch(err => {
        console.log(err)
      })
    },
    selectName(selectedId) {
      const selectedName = this.industryData.find(item => item.id === selectedId)
      if (selectedName) {
        this.form.industryName = selectedName.name
      }
    }
  }
}
</script>

<style scoped>
  .el-form-item /deep/ .el-upload--picture-card {
    width:90px;
    height: 90px;
  }
  .el-form-item /deep/ .el-upload {
    width: 90px;
    height: 90px;
    line-height: 90px;
  }
  .el-form-item /deep/ .avatar {
    width: 90px;
    height: 90px;
    display: block;
  }
</style>
