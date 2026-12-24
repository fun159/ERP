<template>
  <el-dialog :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" class="abow_dialog" width="40%" center title="单位">
    <span>选择单位:</span>
    <div class="unit-right">
      <div v-for="(tag,index) in unitData" :key="index" class="unit-item" @click="chooseUnit(tag.name)">
        <el-tag :closable="showEdit" color="#fff" @close="deleteUnit(tag)">
          {{ tag.name }}
        </el-tag>
      </div>
    </div>

    <div v-if="showEdit" class="unit-content add-content">
      <div class="unit-text" style="margin-top: 0;margin-right: 7px;display: inline-block;width:99px" @click="showEdit = false">
        新增单位<span v-if="!showEdit" style="font-size: 15px;color: green;margin-top: 3px;"> 》</span>
      </div>
      <el-input v-model="unitTxt" clearable maxlength="10" @keyup.enter.native="addUnit"/>
      <div class="uint-add" style="margin-left: 10px">
        <el-button type="warning" size="small" @click="addUnit">添加单位</el-button>
      </div>
    </div>
    <div v-else class="unit-content unit-edit">
      <div class="unit-text edit-text" @click="showEdit = true">
        单位管理<span style="font-size: 15px;color: green;margin-top: 3px;"> 》</span>
      </div>
    </div>
    <div class="btn-content" style="text-align: center;margin-top: 20px;">
      <el-button v-if="showEdit" type="primary" size="mini" @click="confirm">保存新增的单位</el-button>
      <el-button type="info" size="mini" @click="cancel">取消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { list, batch, del } from '@/api/maindata/unit'
export default {
  name: 'Index',
  props: {
    sup_this: {
      type: Object,
      default: null
    }
  },
  data() {
    return {
      dialog: false, unitData: [], showEdit: false, unitTxt: '', addcompony: false
    }
  },
  created() {
    this.getUntiList()
  },
  methods: {
    getUntiList() {
      list({ page: 1, size: 1000 }).then(res => {
        this.unitData = res.list
      })
    },
    chooseUnit(unitName) {
      this.sup_this.form.goodsUnit = unitName
      this.dialog = false
    },
    addUnit() {
      if (!this.unitTxt) {
        this.$notify({
          title: '请输入单位',
          type: 'error',
          duration: 2500
        })
        return
      }
      if (this.unitData.findIndex(e => e.name === this.unitTxt.trim()) > -1) {
        this.$notify({
          title: '单位已存在',
          type: 'error',
          duration: 2500
        })
        return
      }
      this.unitData.push({
        name: this.unitTxt
      })
      this.unitTxt = ''
    },
    deleteUnit(tag) {
      this.unitData.splice(this.unitData.indexOf(tag), 1)
      del(tag.id).then(res => {
        this.$message.error('已经删除该单位')
      })
    },
    cancel() {
      this.dialog = false
      this.showEdit = false
    },
    confirm() {
      if (!this.showEdit) {
        return
      }
      const unitArr = []
      this.unitData.map(item => {
        unitArr.push(item.name)
      })
      batch(unitArr).then(res => {
        this.$notify({
          title: '修改单位成功',
          type: 'success',
          duration: 2000
        })
        console.log(this.unitData)
        this.dialog = false
        this.showEdit = false
        this.getUntiList()
      }).catch(err => {
        this.$notify({
          title: err.message || '修改单位失败',
          type: 'error',
          duration: 2000
        })
        this.dialog = false
      })
    }
  }
}
</script>

<style scoped lang="scss">
  .abow_dialog {
    min-height: 300px;
  }
  .wrapper /deep/ .el-dialog {
    min-height: 70vh !important;
  }
  .unit-right {
    display: flex;
    flex-wrap: wrap;

  .unit-item {
    padding: 5px;
    cursor: pointer;
  }
  }
  .add-content {
   display: flex;
   justify-content: space-between;
    align-items: center;
  }
  .unit-text {
    cursor: pointer;
  }
  .unit-content {
    margin-top: 10px;
  }
</style>
