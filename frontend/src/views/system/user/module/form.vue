<template>
  <el-dialog :visible.sync="dialog" :close-on-click-modal="false" :title="isAdd ? '新增用户' : '编辑用户'" append-to-body width="750px" @close="cancel">
    <el-form ref="form" :inline="true" :model="form" :rules="rules" size="small" label-width="85px">
      <el-form-item label="登陆账号" prop="userName">
        <el-input v-model="form.userName" />
      </el-form-item>
      <el-form-item label="真实姓名" prop="realName">
        <el-input v-model="form.realName" />
      </el-form-item>
      <el-form-item label="电话" prop="phone">
        <el-input v-model.number="form.phone" />
      </el-form-item>
      <el-form-item label="邮箱" prop="email">
        <el-input v-model="form.email" />
      </el-form-item>
      <el-form-item v-if="form.pid !== 0" label="所属部门" prop="deptId">
        <treeselect ref="treeselect" v-model="form.deptId" :options.sync="depts" style="width: 480px;" placeholder="选择所属部门" />
      </el-form-item>
      <el-form-item style="margin-bottom: 10px;" label="角色">
        <el-select v-model="form.roleIds" style="width: 480px;" multiple placeholder="请选择角色">
          <el-option
            v-for="(item, index) in roles"
            :disabled="level !== 1 && item.level <= level"
            :key="item.name + index"
            :label="item.name"
            :value="item.id"/>
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="isEnabled">
        <el-radio v-for="item in dicts" :key="item.id" v-model="form.isEnabled" :label="item.value">{{ item.label }}</el-radio>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button :loading="loading" type="primary" size="small" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>

import { add, edit } from '@/api/user'
import { getAll } from '@/api/role'
import Treeselect from '@riophae/vue-treeselect'
import '@riophae/vue-treeselect/dist/vue-treeselect.css'
import { tree as deptTree } from '@/api/sys/dept'
export default {
  components: { Treeselect },
  props: {
    isAdd: {
      type: Boolean,
      required: true
    },
    sup_this: {
      type: Object,
      default: null
    },
    dicts: {
      type: Array,
      required: true
    }
  },
  data() {
    return {
      dialog: false, loading: false, form: { userName: '', email: '', isEnabled: '1', phone: null, roleIds: [], realName: '', sortBy: 99 },
      roles: [], style: 'width: 184px', level: 1, depts: [],
      rules: {
        userName: [
          { required: true, message: '请输入用户名', trigger: 'blur' },
          { min: 2, max: 20, message: '长度在 2 到 20 个字符', trigger: 'blur' }
        ],
        email: [
          { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }
        ],
        isEnabled: [
          { required: true, message: '状态不能为空', trigger: 'blur' }
        ],
        deptId: [
          { required: true, message: '请选择所属部门', trigger: 'change' }
        ],
        realName: [
          { required: true, message: '真实姓名不能为空', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    const explorer = navigator.userAgent
    if (explorer.indexOf('Chrome') >= 0) {
      this.style = 'width: 184px'
    } else {
      this.style = 'width: 172px'
    }
  },
  methods: {
    cancel() {
      this.resetForm()
    },
    doSubmit() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          if (this.form.roleIds.length === 0) {
            this.$message({
              message: '角色不能为空',
              type: 'warning'
            })
          } else {
            this.loading = true
            if (this.isAdd) {
              this.doAdd()
            } else this.doEdit()
          }
        } else {
          return false
        }
      })
    },
    doAdd() {
      add(this.form).then(res => {
        this.resetForm()
        this.$notify({
          title: '添加成功',
          message: '默认密码：123456',
          type: 'success',
          duration: 2500
        })
        this.loading = false
        this.sup_this.init()
      }).catch(err => {
        this.loading = false
        this.$message({
          message: err.message || '添加失败',
          type: 'warning'
        })
      })
    },
    doEdit() {
      edit(this.form).then(res => {
        this.resetForm()
        this.$notify({
          title: '修改成功',
          type: 'success',
          duration: 2500
        })
        this.loading = false
        this.sup_this.init()
      }).catch(err => {
        this.loading = false
        this.$notify({
          title: err.message || '修改失败',
          type: 'error',
          duration: 2500
        })
      })
    },
    resetForm() {
      this.dialog = false
      this.$refs['form'].resetFields()

      this.form = { userName: '', email: '', isEnabled: '1', phone: null, roleIds: [], realName: '', sortBy: '' }
    },
    getRoles() {
      getAll().then(res => {
        this.roles = res
      }).catch(err => {
        console.log(err)
      })
    },
    getDepts() {
      deptTree().then(res => {
        this.depts = res.list.map(item => (this.$myUtils.deleteNullChildren(item)))
      })
    }
  }
}
</script>

<style scoped>

</style>
