<template>
  <el-dialog :visible.sync="dialog" :close-on-click-modal="false" :title="isAdd ? '新增菜单' : '编辑菜单'" append-to-body width="600px" @close="cancel">
    <el-form ref="form" :inline="true" :model="form" :rules="rules" size="small" label-width="80px">
      <el-form-item label="菜单类型">
        <el-radio-group v-model="form.type" size="mini" style="width: 178px" @change="$refs.form.clearValidate()">
          <el-radio-button label="0">目录</el-radio-button>
          <el-radio-button label="1">菜单</el-radio-button>
          <el-radio-button label="2">按钮</el-radio-button>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="菜单图标">
        <el-popover
          placement="bottom-start"
          width="460"
          trigger="click"
          @show="$refs['iconSelect'].reset()">
          <IconSelect ref="iconSelect" @selected="selected" />
          <el-input slot="reference" v-model="form.icon" style="width: 460px;" placeholder="点击选择图标" clearable>
            <svg-icon v-if="form.icon" slot="prefix" :icon-class="form.icon" class="el-input__icon" style="height: 32px;width: 16px;" />
            <i v-else slot="prefix" class="el-icon-search el-input__icon"/>
          </el-input>
        </el-popover>
      </el-form-item>
      <el-form-item v-if="form.type.toString() === '2'" label="按钮名称" prop="name">
        <el-input v-model="form.name" style="width: 460px;" placeholder="按钮名称"/>
      </el-form-item>
      <el-form-item v-else label="菜单标题" prop="name">
        <el-input v-model="form.name" style="width: 460px;" placeholder="菜单标题"/>
      </el-form-item>
      <el-form-item v-if="form.type.toString() !== '0'" label="权限标识" >
        <el-input v-model="form.permission" placeholder="权限标识" style="width: 460px;"/>
      </el-form-item>

      <el-form-item v-if="form.type.toString() === '2'" label="路由地址" prop="btnPath">
        <el-input v-model="form.path" placeholder="路由地址(打开tab时填写)" style="width: 460px;"/>
      </el-form-item>
      <el-form-item v-if="form.type.toString() === '2'" label="组件名称" prop="btnComponentName">
        <el-input v-model="form.componentName" style="width: 178px;" placeholder="匹配组件内Name字段(打开tab时填写)"/>
      </el-form-item>
      <el-form-item v-if="form.type.toString() === '2'" label="组件路径" prop="btnComponent">
        <el-input v-model="form.component" style="width: 190px;" placeholder="组件路径(打开tab时填写)"/>
      </el-form-item>

      <el-form-item v-if="form.type.toString() !== '2'" label="路由地址" prop="path">
        <el-input v-model="form.path" placeholder="路由地址" style="width: 460px;"/>
      </el-form-item>
      <el-form-item v-if="form.type.toString() === '1'" label="自定表单" prop="formDefName">
        <el-select v-model="formDefName" placeholder="请选择" style="width: 460px;" @change="selectFormDefId">
          <el-option v-for="item in formDefData" :key="item.name" :label="item.name" :value="item.name" />
        </el-select>
      </el-form-item>
      <el-form-item v-if="form.type.toString() === '1'" label="组件名称" prop="componentName">
        <el-input v-model="form.componentName" style="width: 178px;" placeholder="匹配组件内Name字段"/>
      </el-form-item>
      <el-form-item v-if="form.type.toString() === '1'" label="组件路径" prop="component">
        <el-input v-model="form.component" style="width: 190px;" placeholder="组件路径"/>
      </el-form-item>
      <el-form-item label="上级类目" prop="pid">
        <treeselect v-model="form.pid" :options="menus" style="width: 460px;" placeholder="选择上级菜单" />
      </el-form-item>
      <el-form-item v-if="form.type.toString() === '1'" label="菜单缓存">
        <el-radio-group v-model="form.cache" size="mini">
          <el-radio-button label="true">是</el-radio-button>
          <el-radio-button label="false">否</el-radio-button>
        </el-radio-group>
      </el-form-item>
      <el-form-item v-if="form.type.toString() !== '2'" label="菜单可见">
        <el-radio-group v-model="form.hidden" size="mini">
          <el-radio-button label="false">是</el-radio-button>
          <el-radio-button label="true">否</el-radio-button>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="菜单排序" prop="sortBy">
        <el-input-number v-model.number="form.sortBy" :min="0" :max="999" controls-position="right" style="width: 100px;"/>
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button :loading="loading" type="primary" size="small" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit, getMenusTree } from '@/api/menu'
import Treeselect from '@riophae/vue-treeselect'
import IconSelect from '@/components/IconSelect'
import '@riophae/vue-treeselect/dist/vue-treeselect.css'
export default {
  components: { Treeselect, IconSelect },
  props: {
    isAdd: {
      type: Boolean,
      required: true
    },
    sup_this: {
      type: Object,
      default: null
    }
  },
  data() {
    return {
      loading: false, dialog: false, menus: [], formDefData: [], formDefName: '',
      form: { name: '', formDefId: '', sortBy: 999, path: '', component: '', componentName: '', isFrame: '0', pid: 0, icon: '', cache: false, hidden: false, type: 0, permission: '' },
      rules: {
        name: [
          { required: true, message: '请输入菜单标题', trigger: 'blur' }
        ],
        btnName: [
          { required: true, message: '请输入按钮名称', trigger: 'blur' }
        ],
        componentName: [
          { required: true, message: '请输入组件名', trigger: 'blur' }
        ],
        component: [
          { required: true, message: '请输入组件路径', trigger: 'blur' }
        ],
        sortBy: [
          { required: true, message: '请输入序号', trigger: 'blur', type: 'number' }
        ],
        path: [
          { required: true, message: '请输入路由地址', trigger: 'blur' }
        ],
        pid: [
          { required: true, message: '请选择上传菜单', trigger: 'blur', type: 'number' }
        ]
      }
    }
  },
  methods: {
    cancel() {
      this.resetForm()
    },
    // 自定义表单id
    selectFormDefId(data) {
      const selectId = this.formDefData.find(item => item.name === data)
      if (selectId) {
        this.form.formDefId = selectId.id
        this.form.path = `/formData/list/${selectId.id}`
        this.form.component = 'wf/formData/index'
      }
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
        this.$notify({
          title: '添加成功',
          type: 'success',
          duration: 2500
        })
        this.loading = false
        this.$parent.$parent.init()
      }).catch(err => {
        this.loading = false
        this.$notify({
          title: err.message || '添加失败',
          type: 'error',
          duration: 2500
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
      this.$nextTick(() => {
        this.$refs.form.clearValidate()
        // this.$refs['form'].resetFields()
      })
      // this.$refs['form'].resetFields()
      this.form = { name: '', sortBy: 999, path: '', component: '', componentName: '', isFrame: '0', pid: 0, icon: '', cache: false, hidden: false, type: 0, permission: '' }
    },
    selected(name) {
      this.form.icon = name
    },
    getMenus() {
      getMenusTree().then(res => {
        this.menus = []
        const menus = { id: 0, label: '顶级菜单', children: [] }
        menus.children = res

        this.menus.push(menus)

        console.log('>>>>>', JSON.stringify(this.menus))
      })
    }
  }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
  /deep/ .el-input-number .el-input__inner {
    text-align: left;
  }
</style>
