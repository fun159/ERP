<template>
  <div>
    <el-button size="mini" type="primary" icon="el-icon-edit" @click="to"/>
    <eForm ref="form" :sup_this="sup_this" :is-add="false"/>
  </div>
</template>
<script>
import eForm from './form'
export default {
  components: { eForm },
  props: {
    data: {
      type: Object,
      required: true
    },
    sup_this: {
      type: Object,
      required: true
    },
    formDefData: {
      type: Array,
      required: true
    }
  },
  methods: {
    to() {
      const _this = this.$refs.form
      _this.getMenus()
      console.log('menu >>>>', this.data)
      _this.formDefData = this.formDefData
      _this.form = { id: this.data.id, component: this.data.component, name: this.data.name, sortBy: this.data.sortBy, pid: this.data.pid, path: this.data.path, isFrame: this.data.isFrame.toString(), icon: this.data.icon, componentName: this.data.componentName, cache: this.data.cache, hidden: this.data.hidden, type: this.data.type, permission: this.data.permission }
      _this.dialog = true
    }
  }
}
</script>

<style scoped>
  div{
    display: inline-block;
    margin-right: 3px;
  }
</style>
