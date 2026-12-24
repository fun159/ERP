<template>
  <el-form-item
    :label="item.title"
    :prop="item.key"
    :label-width="item.options.isLabelWidth ? item.options.labelWidth + 'px' : '100px'"
    @click.native="activeCell"
  >
    <div
      class="el-table el-table--fit el-table--border el-table--enable-row-hover el-table--enable-row-transition drag-table"
    >
      <div style="width: 50px" class="column">
        <div class="header cell">
          #
        </div>
        <div class="content cell">
          1
        </div>
      </div>
      <draggable
        :list="item.cols"
        :group="{ name: 'form-design', put: checkCanPut}"
        class="dragArea"
        @change="log"
      >
        <sub-table-col
          v-for="(c, j) in item.cols"
          :key="j"
          :item="c"
          :parent-item="item"
          :row-form-value="rowFormValue"
        />
      </draggable>
    </div>
  </el-form-item>
</template>

<script>
import draggable from 'vuedraggable'
import SubTableCol from '@/components/FormBuilder/Editor/MiddlePanel/SubTableCol'

export default {
  name: 'SubTable',
  components: {
    draggable,
    SubTableCol
  },
  props: {
    item: {
      type: Object,
      required: true
    }
  },
  data() {
    return {
      rowFormValue: {}
    }
  },
  created() {
    this.initFormData(this.item.cols)
  },
  mounted() {
    this.initFormData(this.item.cols)
  },
  methods: {
    log: function(evt) {
      if (evt.added) {
        const item = evt.added.element
        if (!this.rowFormValue[item.key]) {
          this.initItemData(item)
        }
        this.$store.commit('formDesign/updateItem', this.item)
      }
      if (evt.moved) {
        this.$store.commit('formDesign/updateItem', this.item)
      }
    },
    activeCell() {
      this.$store.commit('formDesign/updateActiveKey', this.item.key)
    },
    checkCanPut(to, from) {
      return true
    },
    initFormData(itemList) {
      for (const item of itemList) {
        this.initItemData(item)
      }
    },
    initItemData(item) {
      if (!this.rowFormValue[item.key]) {
        if (item.type === 'subtable' || item.type === 'checkbox' || item.type === 'file' || item.type === 'img' ||
          item.type === 'role' || item.type === 'user' || item.type === 'organization') {
          this.$set(this.rowFormValue, item.key, [])
        } else if (item.type === 'slider') {
          this.$set(this.rowFormValue, item.key, item.options.range[0])
        } else if (item.type === 'switch') {
          this.$set(this.rowFormValue, item.key, false)
        } else if (item.type === 'rate') {
          this.$set(this.rowFormValue, item.key, 0)
        } else {
          this.$set(this.rowFormValue, item.key, '')
        }
      }
    }
  }
}
</script>

<style scoped>
  .col {
    min-height: 50px;
    outline: 1px dashed;
  }

  .bottom-area {
    width: 100%;
    height: 25px;
  }

  .dragArea {
    width: 100%;
    outline: 1px dashed #ccc;
    background: #fff;
    -webkit-box-flex: 1;
    -ms-flex: 1;
    flex: 1;
    margin: 0 1px;
    overflow: auto;
    position: relative;
    display: flex;
  }

  .drag-table {
    min-height: 50px;
    background: #fff;
    display: flex;
    justify-content: flex-start;
  }

  .cell {
    padding: 12px 10px;
    min-width: 0;
    box-sizing: border-box;
    text-overflow: ellipsis;
    vertical-align: middle;
    position: relative;
    text-align: left;
    height: 60px;

    border-right: 1px solid #ebeef5;
    border-bottom: 1px solid #ebeef5;
  }
</style>
