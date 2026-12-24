<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看类目' :(isAdd ? '新增类目' : '编辑类目')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="类目名称" prop="name" >
        <el-input v-model="form.name" :readonly="isReadOnly" placeholder="类目名称" maxlength="20" style="width: 470px;"/>
      </el-form-item>
      <el-form-item v-if="depts !== 0" label="上级类目" prop="pid">
        <treeselect ref="treeselect" v-model="form.pid" :options.sync="depts" style="width: 470px;" placeholder="选择上级部门" no-options-text="暂无选项"/>
      </el-form-item>
      <el-form-item v-if="!form.pid" style="margin-bottom: 10px;" label="销售人员">
        <el-select v-model="form.userIds" style="width: 480px;" multiple placeholder="请指定销售人员">
          <el-option
            v-for="(item, index) in users"
            :key="index"
            :label="item.realName"
            :value="item.id"/>
        </el-select>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit, tree } from '@/api/maindata/category'
import { list as listUser } from '@/api/user'
import Treeselect from '@riophae/vue-treeselect'
import '@riophae/vue-treeselect/dist/vue-treeselect.css'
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
    }},

  data() {
    return {
      depts: [],
      users: [],
      loading: false, dialog: false,
      rules: {
        name: [
          { required: true, message: '请输入类目名称', trigger: 'blur' }
        ]
      },
      form: {
        id: '',
        code: '',
        pid: null,
        name: '',
        isDeleted: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: '',
        deptId: '',
        userIds: []
      }
    }
  },
  created() {
    this.getDepts()
    this.getUsers()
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
        this.$parent.init()
        this.getDepts()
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
        this.getDepts()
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
        pid: null,
        name: '',
        isDeleted: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: '',
        deptId: '',
        userIds: []
      }
    },
    getDepts() {
      tree({ page: 1, size: 1000 }).then(res => {
        this.depts = res.list.map(item => (this.$myUtils.deleteNullChildren(item)))
        console.log(this.depts)
      })
    },
    getUsers() {
      listUser({ page: 1, size: 1000 }).then(res => {
        this.users = res.list
      })
    }
  }
}
</script>

<style scoped>

</style>
