<template>
  <el-row>
    <el-col v-for="(col, i) in item.cols" :key="i" :span="col.span" class="col">
      <draggable class="dragArea" ghost-class="ghost" :list="col.list" :group="{ name: 'form-design'}" @change="log">
        <grid-cell
          v-for="(colItem, j) in col.list"
          :key="j"
          :is-grid="true"
          :parent-col="col"
          :item="colItem"
          :form-value="formValue"
        />
      </draggable>
      <div class="bottom-area" />
    </el-col>
  </el-row>
</template>

<script>
import GridCell from '@/components/FormBuilder/Editor/MiddlePanel/GridCell'
import draggable from 'vuedraggable'

export default {
  name: 'GridLayout',
  components: {
    draggable,
    GridCell
  },
  props: {
    item: {
      type: Object,
      default: function() {
        return {
        }
      }
    },
    formValue: {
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
  mounted() {},
  methods: {
    log: function(evt) {
      if (evt.added) {
        this.$store.commit('formDesign/updateItem', this.item)
      }
      if (evt.moved) {
        this.$store.commit('formDesign/updateItem', this.item)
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
  min-height: 50px;
}

</style>
<style>
  .ghost {
    width: 100%;
    background: #0a76a4;
  }
</style>
