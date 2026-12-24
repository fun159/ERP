<template>
  <div>
    <div v-if="loading" />
    <form-editor v-else />
  </div>
</template>

<script>
import FormEditor from '@/components/FormBuilder/Editor'
import formEditCreate from '@/utils/form-edit-create'

export default {
  name: 'CreateForm',
  components: { FormEditor },
  mixins: [formEditCreate],
  created() {
  },
  mounted() {
    this.checkUserInfo()
  }
}
</script>

<style scoped>

</style>
