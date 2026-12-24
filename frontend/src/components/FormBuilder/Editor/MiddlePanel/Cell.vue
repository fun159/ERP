<template>
  <div :class="{'cell-active': activating}" class="cell">
    <div>
      <red-title
        v-if="item.type === 'redTitle'"
        :item="item"
        @click.native="activeCell"
      />
      <sub-table
        v-if="item.type === 'subtable'"
        :item="item"
        @click.native="activeCell"
      />
      <grid-layout
        v-if="item.type === 'grid'"
        :item="item"
        :form-value="formValue"
        @click.native="activeCell"
      />
      <form-input-item
        v-if="item.type !== 'redTitle' && item.type !== 'subtable' && item.type !== 'grid'"
        :item="item"
        :form-value="formValue"
        :active-cell="activeCell"
      />
    </div>
    <i
      v-show="activating && item.type !== 'grid' && item.type !== 'subtable'"
      class="action-copy"
      title="复制"
      @click="copyForm"
    />
    <i
      v-show="activating"
      class="action-delete"
      title="删除"
      @click="deleteForm"
    />
  </div>
</template>

<script>
import FormInputItem from '@/components/CustomForm/FormInputItem'
import GridLayout from '@/components/FormBuilder/Editor/MiddlePanel/GridLayout'
import SubTable from '@/components/FormBuilder/Editor/MiddlePanel/SubTable'
import RedTitle from '@/components/FormBuilder/Editor/MiddlePanel/RedTitle'

export default {
  name: 'Cell',
  components: {
    GridLayout,
    FormInputItem,
    SubTable,
    RedTitle
  },
  props: {
    formValue: {
      type: Object,
      default: function() {
        return {}
      }
    },
    item: {
      type: Object,
      default: function() {
        return {
        }
      }
    }
  },
  data() {
    return {
    }
  },
  computed: {
    activating: function() {
      return this.item.key === this.$store.state.formDesign.activeKey
    }
  },
  methods: {
    copyForm() {
      this.$store.commit(
        'formDesign/copyOneItem',
        this.item.key
      )
    },
    deleteForm() {
      this.$store.commit(
        'formDesign/deleteOneItem',
        this.item.key
      )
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
