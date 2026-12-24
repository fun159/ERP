<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看生产计划' :(isAdd ? '新增生产计划' : '编辑生产计划')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-form-item label="生产单号" prop="orderSn">
        <el-input v-model="form.orderSn" :readonly="isReadOnly" placeholder="生产单号" maxlength="20" />
      </el-form-item>
      <el-form-item label="生产员id" prop="producerId">
        <el-input v-model="form.producerId" :readonly="isReadOnly" placeholder="生产员id" maxlength="20" />
      </el-form-item>
      <el-form-item label="生产员姓名" prop="producer">
        <el-input v-model="form.producer" :readonly="isReadOnly" placeholder="生产员姓名" maxlength="20" />
      </el-form-item>
      <el-form-item label="计划时间" prop="planTime">
        <el-date-picker
          v-model="form.planTime"
          :readonly="isReadOnly"
          type="date"
          placeholder="计划时间"
          format="yyyy-MM-dd"
          value-format="yyyy-MM-dd HH:mm:ss"
          style="width: 185px;"/>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="form.status" placeholder="请选择" >
          <el-option
            v-for="item in dict['YES_NO']"
            :key="item.label"
            :label="item.label"
            :value="parseInt(item.value)"/>
        </el-select>
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="form.remark" :readonly="isReadOnly" placeholder="备注" maxlength="20" />
      </el-form-item>
      <el-form-item label="排序" prop="sortBy">
        <el-input-number v-model="form.sortBy" :readonly="isReadOnly" :min="1" :max="99999" label="排序" controls-position="right" style="width: 185px;" />
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" size="small" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/wms/productPlan'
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
        orderSn: [
          { required: true, message: '请输入生产单号', trigger: 'blur' }
        ],
        producerId: [
          { required: true, message: '请输入生产员id', trigger: 'blur' }
        ],
        producer: [
          { required: true, message: '请输入生产员姓名', trigger: 'blur' }
        ],
        planTime: [
          { required: true, message: '请输入计划时间', trigger: 'blur' }
        ],
        sortBy: [
          { required: true, message: '请输入排序', trigger: 'blur' }
        ]
      },

      form: {
        id: '',
        orderSn: '',
        producerId: '',
        producer: '',
        planTime: '',
        status: 0,
        remark: '',
        sortBy: 99,
        firstPinyin: '',
        fullPinyin: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: '',
        deptId: ''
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
        orderSn: '',
        producerId: '',
        producer: '',
        planTime: '',
        status: 0,
        remark: '',
        sortBy: 99,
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
