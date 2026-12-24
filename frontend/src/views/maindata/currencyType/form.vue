<template>
  <el-dialog v-dialogDrag :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" :title="isReadOnly ? '查看币种' :(isAdd ? '新增币种' : '编辑币种')" width="700px" @close="cancel">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="100px">
      <el-form-item label="货币名称" prop="name">
        <el-input v-model="form.name" :readonly="isReadOnly" placeholder="货币名称" maxlength="20" />
      </el-form-item>
      <el-form-item label="货币简写" prop="currencyType">
        <el-input v-model="form.currencyType" :readonly="isReadOnly" placeholder="货币简写" maxlength="20" />
      </el-form-item>
      <el-form-item label="币种标记" prop="currencyFlag">
        <el-input v-model="form.currencyFlag" :readonly="isReadOnly" placeholder="币种标记" maxlength="20" />
      </el-form-item>
      <el-form-item label="汇率" prop="exchangerate">
        <el-input v-model="form.exchangerate" :readonly="isReadOnly" type="number" placeholder="汇率" maxlength="20" />
      </el-form-item>
      <el-form-item label="是否默认币种">
        <el-switch v-model="form.isDefault" :active-value="1" :inactive-value="0" active-color="#13ce66" inactive-color="#ff4949"/>
      </el-form-item>
      <br>
      <el-form-item label="排序" prop="sortBy">
        <el-input-number v-model="form.sortBy" :readonly="isReadOnly" :min="1" :max="99999" label="排序" style="width: 185px;" />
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
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button size="small" @click="cancel">取消</el-button>
      <el-button v-if="!isReadOnly" :loading="loading" type="primary" @click="doSubmit">确认</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { add, edit } from '@/api/maindata/currencyType'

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
          { required: true, message: '请输入货币名称', trigger: 'blur' }
        ]
      },
      form: {
        id: '',
        name: '',
        currencyFlag: '',
        currencyType: '',
        isDefault: 0,
        exchangerate: '',
        sortBy: 99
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
        name: '',
        currencyFlag: '',
        currencyType: '',
        exchangerate: '',
        isDefault: 0,
        sortBy: 99
      }
    }
  }
}
</script>

<style scoped>

</style>
