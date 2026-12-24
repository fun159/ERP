<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看仓库' :(isAdd ? '新增仓库' : '编辑仓库')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="仓库名称" prop="name">
        <el-input v-model="form.name" :readonly="isReadOnly" placeholder="名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="负责人" prop="handler">
        <el-input v-model="form.handler" :readonly="isReadOnly" placeholder="负责人" maxlength="20" />
      </el-form-item>
      <el-form-item label="电话" prop="phone">
        <el-input v-model="form.phone" :readonly="isReadOnly" placeholder="电话" maxlength="20" />
      </el-form-item>
      <el-form-item label="排序" prop="sortBy">
        <el-input-number v-model="form.sortBy" :readonly="isReadOnly" :min="1" :max="99999" label="排序" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="地址" prop="address">
        <el-input v-model="form.address" :readonly="isReadOnly" type="textarea" placeholder="地址" maxlength="20" style="width: 480px"/>
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="form.remark" :readonly="isReadOnly" type="textarea" placeholder="备注" maxlength="50" show-word-limit style="width: 480px"/>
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
      <el-form-item label="是否启用" prop="sortBy">
        <el-switch v-model="form.status" :active-value="1" :inactive-value="0" active-color="#13ce66" inactive-color="#ff4949"/>
      </el-form-item>
      <!-- <el-form-item>
        <el-autocomplete
                v-model="form.customerName"
                :fetch-suggestions="querySearch"
                clearable
                class="inline-input"
                placeholder="请输入内容"
                @select="handleSelect">
                <template slot-scope="{ item }">
                  <div class="name">{{ item.name }}</div>
                </template>
              </el-autocomplete>
      </el-form-item> -->
      <el-form-item label="绑定人员" prop="salesId">
        <el-select v-model="form.storehouseUserList" :disabled="isReadOnly" multiple clearable filterable placeholder="请选择" style="width: 185px;" @removeTag="change" @change="change">
          <el-option v-for="item in userListData" :key="item.id" :label="item.realName" :value="item.id"/>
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
import { add, edit } from '@/api/maindata/storehouse'
import { userList } from '@/api/sys/user'

export default {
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
      loading: false, dialog: false, userListData: [], selectFlag: true,
      rules: {
        name: [
          { required: true, message: '请输入仓库名称', trigger: 'blur' }
        ],
        address: [
          { required: true, message: '请输入地址', trigger: 'blur' }
        ]
      },

      form: {
        id: '',
        name: '',
        handler: '',
        phone: '',
        address: '',
        status: 1,
        remark: '',
        sortBy: 99,
        isDeleted: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: '',
        deptId: '',
        storehouseUserList: []
      }
    }
  },
  created() {
    this.getUserList()
  },
  methods: {
    change() {
      this.selectFlag = !this.selectFlag
    },
    cancel() {
      this.resetForm()
    },
    getUserList() {
      userList({ page: 1, size: 1000 }).then(res => {
        this.userListData = res.list
      }).catch(err => {
        console.log(err)
      })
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
      this.form = {
        id: '',
        name: '',
        handler: '',
        phone: '',
        address: '',
        status: 0,
        remark: '',
        sortBy: 99,
        isDeleted: '',
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: '',
        deptId: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
