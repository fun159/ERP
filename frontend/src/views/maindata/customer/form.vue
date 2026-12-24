<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看客户' :(isAdd ? '新增客户' : '编辑客户')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="单位名称" prop="name">
        <el-input v-model="form.name" :readonly="isReadOnly" placeholder="名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="联络者" prop="contactPeople">
        <el-input v-model="form.contactPeople" :readonly="isReadOnly" placeholder="联络人" maxlength="20" />
      </el-form-item>
      <el-form-item label="电话" prop="phone">
        <el-input v-model="form.phone" :readonly="isReadOnly" placeholder="电话" maxlength="20" />
      </el-form-item>
      <el-form-item label="微信" prop="weixin">
        <el-input v-model="form.weixin" :readonly="isReadOnly" placeholder="微信" maxlength="20" />
      </el-form-item>
      <el-form-item label="邮箱" prop="email">
        <el-input v-model="form.email" :readonly="isReadOnly" placeholder="邮箱" maxlength="20" />
      </el-form-item>
      <el-form-item label="数期(日)" prop="accountPeriod">
        <el-input v-model="form.accountPeriod" :readonly="isReadOnly" placeholder="数期" maxlength="20" />
      </el-form-item>
      <el-form-item label="排序" prop="sortBy">
        <el-input-number v-model="form.sortBy" :readonly="isReadOnly" :min="1" :max="99999" label="排序" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="授信额" prop="creditAmount">
        <el-input v-model="form.creditAmount" :readonly="isReadOnly" placeholder="授信额" maxlength="20" />
      </el-form-item>
      <el-form-item v-if="isReadOnly" label="创建者" prop="createUserName">
        <el-input v-model="form.createUserName" :readonly="isReadOnly" placeholder="创建人" maxlength="20" />
      </el-form-item>
      <el-form-item v-if="isReadOnly" label="创建时间" prop="createTime">
        <el-input v-model="form.createTime" :readonly="isReadOnly" placeholder="创建时间" maxlength="20" />
      </el-form-item>
      <el-form-item v-if="isReadOnly" label="更新者" prop="updateUserName">
        <el-input v-model="form.updateUserName" :readonly="isReadOnly" placeholder="更新人" maxlength="20" />
      </el-form-item>
      <el-form-item v-if="isReadOnly" label="更新时间" prop="updateTime">
        <el-input v-model="form.updateTime" :readonly="isReadOnly" placeholder="更新时间" maxlength="20" />
      </el-form-item>
      <el-form-item label="客户归属" prop="belong">
        <el-select v-model="form.belong" :disabled="isReadOnly" placeholder="请选择" style="width: 185px;">
          <el-option v-for="(item, index) in belongOptions" :key="index" :label="item.label" :value="item.value"/>
        </el-select>
      </el-form-item>
      <el-form-item v-if="form.belong === 2" label="销售员" prop="salesId">
        <el-select v-model="form.salesId" :disabled="isReadOnly" placeholder="请选择" style="width: 185px;">
          <el-option v-for="item in userListData" :key="item.id" :label="item.realName" :value="item.id"/>
        </el-select>
      </el-form-item>
      <el-form-item v-if="form.belong === 3 && !isReadOnly" label="部门" prop="salesId">
        <treeselect ref="treeselect" v-model="deptId" :options.sync="depts" style="width: 470px;" placeholder="选择上级部门" @input="deptSelect"/>
      </el-form-item>
      <el-form-item v-if="form.belong === 3" label="绑定人员" prop="salesId">
        <el-select ref="userSelectBox" v-model="form.customerUserList" :disabled="isReadOnly" multiple clearable filterable placeholder="请选择" style="width: 470px" @removeTag="change" @change="change">
          <el-option v-for="item in userListData" :key="item.id" :label="item.realName" :value="item.id"/>
        </el-select>
      </el-form-item>
      <br>
      <el-form-item label="是否启用" prop="status">
        <el-switch v-model="form.status" :active-value="1" :inactive-value="0" active-color="#13ce66" inactive-color="#ff4949"/>
      </el-form-item>
      <br>
      <el-form-item label="网址" prop="website">
        <el-input v-model="form.website" :readonly="isReadOnly" type="textarea" placeholder="网址" maxlength="100" style="width: 480px"/>
      </el-form-item>
      <el-form-item label="地址" prop="address">
        <el-input v-model="form.address" :readonly="isReadOnly" type="textarea" placeholder="地址" maxlength="100" style="width: 480px"/>
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="form.remark" :readonly="isReadOnly" type="textarea" placeholder="备注" maxlength="100" show-word-limit style="width: 480px"/>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/maindata/customer'
import { userList } from '@/api/sys/user'
import Treeselect from '@riophae/vue-treeselect'
import '@riophae/vue-treeselect/dist/vue-treeselect.css'
import { tree } from '@/api/sys/dept'
export default {
  components: { Treeselect },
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
      loading: false, dialog: false, userListData: [], selectFlag: true, deptId: null, depts: [],
      rules: {
        name: [
          { required: true, message: '请输入名称', trigger: 'blur' }
        ],
        contactPeople: [
          { required: true, message: '请输入联络人', trigger: 'blur' }
        ],
        phone: [
          { required: true, message: '请输入电话', trigger: 'blur' }
        ]
      },
      belongOptions: [{
        value: 0,
        label: '公司共享'
      }, {
        value: 2,
        label: '仅设置的销售员可见'
      }, {
        value: 3,
        label: '仅设置的绑定人员可见'
      }],
      form: {
        id: '',
        name: '',
        salesId: '',
        belong: 0,
        contactPeople: '',
        phone: '',
        weixin: '',
        email: '',
        website: '',
        creditAmount: '',
        address: '',
        status: 1,
        remark: '',
        level: '',
        type: '',
        sortBy: 99,
        isDeleted: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: '',
        deptId: '',
        customerUserList: [],
        accountPeriod: ''
      }
    }
  },
  created() {
    this.getUserList()
    this.getDepts()
  },
  methods: {
    // belongSelect(e) {
    //   if(e === 3) {
    //     this.getDepts()
    //   }
    // },
    deptSelect(e) {
      // console.log(this.depts)
      // this.$refs['userSelectBox'].blur()
      // this.getUserList()
      this.getUserList().then(res => {
        const selectUserArr = []
        // console.log(this.userListData)
        res.forEach(item => {
          selectUserArr.push(item.id)
        })
        this.form.customerUserList = selectUserArr
      })
    },
    change() {
      this.selectFlag = !this.selectFlag
    },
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
    getUserList() {
      return new Promise(resolve => {
        userList({ page: 1, size: 1000, deptId: this.deptId, sort: 'id desc' }).then(res => {
          this.userListData = res.list
          resolve(res.list)
        }).catch(err => {
          console.log(err)
        })
      })
    },
    getDepts() {
      tree().then(res => {
        this.depts = res.list.map(item => (this.$myUtils.deleteNullChildren(item)))
      })
    },
    doAdd() {
      // console.log("参数", this.form)
      add(this.form).then(res => {
        this.resetForm()
        this.$mySuccessNotify('添加成功')
        this.loading = false
        this.$parent.init()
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
        this.$parent.init()
      }).catch(err => {
        this.loading = false
        this.$myErrorNotify(err.message || '修改失败')
      })
    },
    resetForm() {
      this.dialog = false
      this.$refs['form'].resetFields()
      this.deptId = null
      this.form = {
        id: '',
        name: '',
        contactPeople: '',
        phone: '',
        weixin: '',
        email: '',
        website: '',
        creditAmount: '',
        address: '',
        status: 0,
        remark: '',
        level: '',
        type: '',
        sortBy: 99,
        isDeleted: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: '',
        deptId: '',
        accountPeriod: '',
        customerUserList: []
      }
    }
  }
}
</script>

<style scoped>

</style>
