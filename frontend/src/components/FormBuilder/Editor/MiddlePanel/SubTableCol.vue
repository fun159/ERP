<template>
  <div
    :class="{'column-active': activating}"
    class="column item-column"
    @click.stop="activeSubColumn"
  >
    <div class="header cell">
      {{ item.title }}
    </div>
    <div class="content cell">
      <item :item="item" :form-value="rowFormValue" />
    </div>

    <div v-if="activating" class="widget-view-action">
      <i class="el-icon-copy-document op-icon" @click="copyColumn" />
      <i class="el-icon-delete op-icon" @click="deleteColumn" />
    </div>
  </div>
</template>

<script>
import Item from '@/components/CustomForm/Item'
import formBuilderUtil from '@/utils/form-builder'

export default {
  name: 'SubTableCol',
  components: {
    Item
  },
  props: {
    item: {
      type: Object,
      required: true
    },
    parentItem: {
      type: Object,
      required: true
    },
    rowFormValue: {
      type: Object,
      default: function() {
        return {}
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
    activeSubColumn() {
      this.$store.commit('formDesign/updateActiveKey', this.item.key)
    },
    copyColumn() {
      const index = this.parentItem.cols.findIndex(a => a.key === this.item.key)
      const newItem = formBuilderUtil.cloneItem(this.item)
      this.parentItem.cols.splice(index + 1, 0, newItem)
      this.$store.commit('formDesign/updateActiveKey', newItem.key)
    },
    deleteColumn() {
      const index = this.parentItem.cols.findIndex(a => a.key === this.item.key)
      this.parentItem.cols.splice(index, 1)
      this.$store.commit('formDesign/updateActiveKey', '')
    }
  }
}
</script>

<style scoped>
  .header {
    text-align: center;
  }

  .content {
  }

  .cell {
    padding: 12px 10px;
    min-width: 0;
    box-sizing: border-box;
    text-overflow: ellipsis;
    vertical-align: middle;
    position: relative;
    text-align: left;
    min-height: 60px;

    border-right: 1px solid #ebeef5;
    border-bottom: 1px solid #ebeef5;
  }

  .column-active {
    outline: 1px solid #409eff;
    border: 1px solid #409eff;
    outline-offset: -1px;
  }

  .widget-view-action {
    position: absolute;
    right: 0;
    bottom: 0;
    height: 28px;
    line-height: 28px;
    background: #409eff;
    z-index: 9;
  }

  .op-icon {
    margin: 0 5px;
  }

  .column {
    position: relative;
  }

  .item-column {
    flex-basis: 200px;
    flex-shrink: 0;
  }
</style>
