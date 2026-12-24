<template>
  <div>
    <el-button size="mini" type="primary" icon="el-icon-edit" @click="to"/>
    <eForm ref="form" :sup_this="sup_this" :is-add="false" :dicts="dicts"/>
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
    // index.vue 的this 可用于刷新数据
    sup_this: {
      type: Object,
      required: true
    },
    dicts: {
      type: Array,
      required: true
    }
  },
  methods: {
    to() {
      const _this = this.$refs.form
      _this.getRoles()
      _this.getDepts()
      _this.form = { id: this.data.id, userName: this.data.userName,
        phone: this.data.phone, email: this.data.email,
        isEnabled: this.data.isEnabled.toString(), roleIds: [], realName: this.data.realName,
        sortBy: this.data.sortBy, deptId: this.data.deptId }
      this.data.roles.forEach(function(data, index) {
        _this.form.roleIds.push(data.id)
      })
      _this.dialog = true
    }
  }
}
</script>

<style scoped>
  div{display: inline-block;margin-right: 3px;}
</style>
