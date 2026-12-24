<template>
  <div>
    <div v-if="loading" />
    <form-editor v-else :form-bean.sync="formBean" />
  </div>
</template>

<script>
import FormEditor from '@/components/FormBuilder/Editor'
import { getForm } from '@/api/form'
import formEditCreate from '@/utils/form-edit-create'

export default {
  name: 'CreateForm',
  components: { FormEditor },
  mixins: [formEditCreate],
  data() {
    return {
      formBean: {}
    }
  },
  computed: {
  },
  mounted() {
    this.checkUserInfo()
  },
  created() {
  },
  methods: {
    async getFormData() {
      const res = await getForm(this.$route.params.id)
      this.formBean = res.data
      const itemList = JSON.parse(this.formBean.metadata)
      const formAttr = JSON.parse(this.formBean.formAttr)
      this.$store.commit('formDesign/changeItemList', itemList)
      this.$store.commit('formDesign/updateFormAttr', formAttr)
    },
    afterCheckUserInfo() {
      this.getFormData()
    }
  }
}
</script>

<style scoped>

</style>
