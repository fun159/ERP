<template>
  <div class="cell" :class="{'cell-active': activating}">
    <div @click.stop="activeCell">
      <el-form-item
        v-show="item.type !== 'title'"
        :label="item.title+`${item.options.required?'（必填）':''}`"
        :prop="item.key"
      >
        <item :item="item" :form-value="formValue" />
      </el-form-item>
    </div>
    <i
      v-show="activating && item.type !== 'grid'"
      class="action-copy"
      title="复制"
      @click="copyItem"
    />
    <i
      v-show="activating"
      class="action-delete"
      title="删除"
      @click="deleteItem"
    />
  </div>
</template>

<script>
import formBuilderUtil from '@/utils/form-builder'
import Item from '@/components/CustomForm/Item'

export default {
  name: 'GridCell',
  components: { Item },
  props: {
    parentCol: {
      type: Object,
      required: true
    },
    item: {
      type: Object,
      required: true
    },
    formValue: {
      type: Object,
      default: function() {
        return {
        }
      }
    }
  },
  computed: {
    formDesign: function() {
      return this.item.key === this.$store.state.formDesign
    },
    activating: function() {
      return this.item.key === this.$store.state.formDesign.activeKey
    }
  },
  methods: {
    copyItem() {
      const index = this.parentCol.list.findIndex(a => a.key === this.item.key)
      const newItem = formBuilderUtil.cloneItem(this.item)
      this.parentCol.list.splice(index + 1, 0, newItem)
      this.$store.commit('formDesign/updateActiveKey', newItem.key)
    },
    deleteItem() {
      const index = this.parentCol.list.findIndex(a => a.key === this.item.key)
      this.parentCol.list.splice(index, 1)
      this.$store.commit('formDesign/updateActiveKey', '')
    },
    activeCell() {
      this.$store.commit('formDesign/updateActiveKey', this.item.key)
    }
  }
}
</script>

<style lang="css" scoped>
.cell {
  background-color: #eee;
  padding: 10px 10px 20px 10px;
  position: relative;
  cursor: move;
}
.cell-active {
  background-color: #b3d8ff;
  border-left: 5px solid #409eff;
}
.el-form-item {
  margin-bottom: 0;
}
.action-copy {
  position: absolute;
  bottom: -15px;
  right: 60px;
  height: 30px;
  width: 30px;
  background-size: 18px 18px;
  background: #ecf5ff url("../../../../assets/img/copy.png") no-repeat center;
  border-radius: 50%;
  cursor: pointer;
  border: 1px solid #409eff;
  z-index: 1;
}
.action-copy:hover {
  background: #409eff url("../../../../assets/img/copy-active.png") no-repeat center;
}
.action-delete {
  position: absolute;
  bottom: -15px;
  right: 15px;
  height: 30px;
  width: 30px;
  background-size: 15px 15px;
  background: #fef0f0 url("../../../../assets/img/delete.png") no-repeat center;
  border-radius: 50%;
  cursor: pointer;
  border: 1px solid #f56c6c;
  z-index: 1;
}
.action-delete:hover {
  background: #f56c6c url("../../../../assets/img/delete-active.png") no-repeat center;
}
</style>
