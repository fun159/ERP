<template>
  <el-form-item
    :key="item.key"
    :label="item.title"
    :prop="item.key"
    :label-width="itemLabelWidth"
    @click.native="activeCell"
  >
    <item :form-value="formValue" :item="item" />
  </el-form-item>
</template>

<script>
import Item from '@/components/CustomForm/Item'
export default {
  name: 'FormInputItem',
  components: {
    Item
  },
  props: {
    item: {
      type: Object,
      required: true
    },
    activeCell: {
      type: Function,
      default: function() {
      }
    },
    formValue: {
      type: Object,
      default: function() {
        return {}
      }
    }
  },
  computed: {
    itemLabelWidth() {
      return this.item.options.isLabelWidth ? this.item.options.labelWidth + 'px' : undefined
    }
  },
  mounted() {
  }
}
</script>

<style scoped>
  .red-bottom {
    width: 100%;
    border-bottom: 2px solid red;
  }

  .hongtou-title {
    color: red;
    text-align: center;
    width: 100%;
  }
</style>
