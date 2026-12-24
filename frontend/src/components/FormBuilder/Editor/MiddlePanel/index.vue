<template>
  <div class="main">
    <el-form
      ref="form"
      :label-position="formAttr.align"
      :label-width="formAttr.labelWidth"
      :size="formAttr.size"
      :class="{'dragArea-empty':itemList.length > 0}"
      :model="builderFormData"
    >
      <draggable
        v-model="itemList"
        :group="{name: 'form-design'}"
        class="dragArea dragArea-empty"
        ghost-class="ghost-class"
        @change="log"
      >
        <cell
          v-for="(item, i) in itemList"
          :key="i"
          :item="item"
          :form-attr="formAttr"
          :form-value="builderFormData"
        />
      </draggable>
    </el-form>
  </div>
</template>

<script>
import Cell from '@/components/FormBuilder/Editor/MiddlePanel/Cell.vue'
import draggable from 'vuedraggable'

export default {
  name: 'MiddlePanel',
  components: {
    Cell,
    draggable
  },
  filters: {
    labelWidth(value) {
      return `${value}px`
    }
  },
  props: {
  },
  data() {
    return {
      builderFormData: {}
    }
  },
  computed: {
    formRules: function() {
      return this.$store.state.formDesign.rules
    },
    itemList: {
      get() {
        const itemList = this.$store.state.formDesign.itemList
        this.initFormData(itemList)
        return itemList
      },
      set(value) {
        this.initFormData(value)
        this.$store.commit('formDesign/changeItemList', value)
      }
    },
    formAttr() {
      return this.$store.state.formDesign.formAttr
    }
  },
  created() {
    this.initFormData(this.itemList)
  },
  mounted() {
    this.initFormData(this.itemList)
  },
  methods: {
    log: function(evt) {
      if (evt.added) {
        const item = evt.added.element
        if (!this.builderFormData[item.key]) {
          this.initItemData(item)
        }
        this.$store.commit('formDesign/updateActiveKey', item.key)
      }
      if (evt.moved) {
        const item = evt.moved.element
        this.$store.commit('formDesign/updateActiveKey', item.key)
      }
    },
    initFormData(itemList) {
      for (const item of itemList) {
        this.initItemData(item)
      }
    },
    initItemData(item) {
      if (!this.builderFormData[item.key]) {
        if (item.type === 'subtable' || item.type === 'checkbox' || item.type === 'file' || item.type === 'img' ||
          item.type === 'role' || item.type === 'user' || item.type === 'organization') {
          this.$set(this.builderFormData, item.key, [])
        } else if (item.type === 'slider') {
          this.$set(this.builderFormData, item.key, item.options.range[0])
        } else if (item.type === 'switch') {
          this.$set(this.builderFormData, item.key, false)
        } else if (item.type === 'rate') {
          this.$set(this.builderFormData, item.key, 0)
        } else {
          this.$set(this.builderFormData, item.key, '')
        }
      }
    }
  }
}
</script>

<style lang="css" scoped>
  .main {
    width: 100%;
    height: 100%;
    min-height: 500px;
  }
  .dragArea-empty {
    min-height: 500px;
    margin-bottom: 100px;
  }
</style>
<style>
  .ghost-class {
    width: 100% !important;
  }
</style>
