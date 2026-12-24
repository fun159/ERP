<template>
  <elFrame v-if="isEdit" :src="`${formDefEditUrl}/${id}?business=true&token=${token}`"/>
  <elFrame v-else :src="`${formDefApi}?business=true&token=${token}`"/>
</template>
<script>
import { mapGetters } from 'vuex'
import elFrame from '@/components/iframe/index'
import { getToken } from '@/utils/auth'
export default {
  components: { elFrame },
  data() {
    return {
      id: null,
      isEdit: false,
      token: getToken()
    }
  },
  computed: {
    ...mapGetters([
      'formDefApi', 'formDefEditUrl'
    ])
  },
  mounted() {
    const id = this.$route.query.id
    if (id) {
      this.isEdit = true
      this.id = id
    }
  }
}
</script>
