import { get } from '@/api/dictDetail'

export default {
  data() {
    return {
      dicts: [],
      dict: {}
    }
  },
  methods: {
    async getDict(name) {
      return new Promise((resolve, reject) => {
        get(name).then(res => {
          this.dicts = res.list
          this.$set(this.dict, name, res.list)
          resolve(res)
        }).catch(err => {
          reject(err)
        })
      })
    }
  }
}
