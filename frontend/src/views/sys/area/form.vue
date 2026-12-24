<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看area' :(isAdd ? '新增area' : '编辑area')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="父id" prop="pid">
        <el-input-number v-model="form.pid" :readonly="isReadOnly" :min="1" :max="99999" label="父id" controls-position="right" style="width: 185px;" />
      </el-form-item>
      <el-form-item label="简称" prop="shortname">
        <el-input v-model="form.shortname" :readonly="isReadOnly" placeholder="简称" maxlength="20" />
      </el-form-item>
      <el-form-item label="名称" prop="name">
        <el-input v-model="form.name" :readonly="isReadOnly" placeholder="名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="全称" prop="mergerName">
        <el-input v-model="form.mergerName" :readonly="isReadOnly" placeholder="全称" maxlength="20" />
      </el-form-item>
      <el-form-item label="层级" prop="level">
        <el-select v-model="form.level" placeholder="请选择" >
          <el-option
            v-for="item in dict['area_level']"
            :key="item.label"
            :label="item.label"
            :value="parseInt(item.value)"/>
        </el-select>
      </el-form-item>
      <el-form-item label="拼音" prop="pinyin">
        <el-input v-model="form.pinyin" :readonly="isReadOnly" placeholder="拼音" maxlength="20" />
      </el-form-item>
      <el-form-item label="长途区号" prop="code">
        <el-input v-model="form.code" :readonly="isReadOnly" placeholder="长途区号" maxlength="20" />
      </el-form-item>
      <el-form-item label="邮编" prop="zipCode">
        <el-input v-model="form.zipCode" :readonly="isReadOnly" placeholder="邮编" maxlength="20" />
      </el-form-item>
      <el-form-item label="首字母" prop="first">
        <el-input v-model="form.first" :readonly="isReadOnly" placeholder="首字母" maxlength="20" />
      </el-form-item>
      <el-form-item label="经度" prop="lng">
        <el-input v-model="form.lng" :readonly="isReadOnly" placeholder="经度" maxlength="20" />
      </el-form-item>
      <el-form-item label="纬度" prop="lat">
        <el-input v-model="form.lat" :readonly="isReadOnly" placeholder="纬度" maxlength="20" />
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" size="small" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/sys/area'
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
      loading: false, dialog: false,
      rules: {
        name: [
          { required: true, message: '请输入名称', trigger: 'blur' }
        ]
      },

      form: {
        id: '',
        pid: '',
        shortname: '',
        name: '',
        mergerName: '',
        level: '',
        pinyin: '',
        code: '',
        zipCode: '',
        first: '',
        lng: '',
        lat: ''
      }
    }
  },
  methods: {
    cancel() {
      this.resetForm()
    },
    doSubmit() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.loading = true
          if (!this.form.id) {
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
        pid: '',
        shortname: '',
        name: '',
        mergerName: '',
        level: '',
        pinyin: '',
        code: '',
        zipCode: '',
        first: '',
        lng: '',
        lat: ''
      }
    }
  }
}
</script>

<style scoped>

</style>
