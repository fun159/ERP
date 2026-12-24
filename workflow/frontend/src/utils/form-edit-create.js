import store from '@/store'

const formEditCreate = {
  data() {
    return {
      loading: true
    }
  },
  methods: {
    checkUserInfo() {
      const token = this.$route.query.token
      const loadingService = this.$loading({
        lock: true,
        text: 'Loading',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })
      if (!token) {
        this.$router.push({ path: '/error' })
      } else {
        store.dispatch('user/getInfo', token)
        store.subscribe((mutation, state) => {
          if (mutation.type === 'user/SET_USER') {
            this.loading = false
            this.afterCheckUserInfo()
            loadingService.close()
          } else if (mutation.type === 'user/SET_TOKEN_CHECK_RESULT') {
            loadingService.close()
            this.$router.push({ path: '/error' })
          }
        })
      }
    },
    afterCheckUserInfo() {

    }
  }
}

export default formEditCreate
