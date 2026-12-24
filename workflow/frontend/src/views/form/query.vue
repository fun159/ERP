<template>
  <form-query :form-id="this.$route.params.id" :tenant-id="2" :item-list="itemList" />
</template>

<script>
import FormQuery from '@/components/FormQuery/index'
import { getForm } from '@/api/form'
import formEditCreate from '@/utils/form-edit-create'
export default {
  name: 'Query',
  components: { FormQuery },
  mixins: [formEditCreate],
  data() {
    return {
      itemList: []
    }
  },
  mounted() {
    this.checkUserInfo()
  },
  methods: {
    async getFormData() {
      const res = await getForm(this.$route.params.id)
      const formBean = res.data
      const itemList = JSON.parse(formBean.metadata)
      const queryItems = itemList.filter(i => i.options.query && i.options.query.enabled)
      this.itemList = [...queryItems]
    },
    afterCheckUserInfo() {
      this.getFormData()
    }
  }
}
</script>

<style scoped>

</style>
