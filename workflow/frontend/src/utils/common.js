const STORAGE_USER_KEY = 'STORAGE_USER_KEY'

export default {
  // 获取
  getLocal(key = STORAGE_USER_KEY) {
    // console.log('get local operation')
    return JSON.parse(window.localStorage.getItem(key))
  },
  // 设置用
  setLocal(res, key = STORAGE_USER_KEY, isSaveOldData = false) {
    // 第三个参数是true的话,会增加数据而不是重新设置,res必须是数组
    if (isSaveOldData) {
      if (this.getLocal(key)) {
        const oldData = this.getLocal(key)
        return window.localStorage.setItem(key, JSON.stringify(oldData.concat(res)))
      }
    }
    return window.localStorage.setItem(key, JSON.stringify(res))
  },
  deepClone(obj) {
    let o
    if (typeof obj === 'object') {
      if (obj === null) {
        o = null
      } else {
        if (obj instanceof Array) {
          o = []
          for (let i = 0, len = obj.length; i < len; i++) {
            o.push(this.deepClone(obj[i]))
          }
        } else {
          o = {}
          for (const j in obj) {
            o[j] = this.deepClone(obj[j])
          }
        }
      }
    } else {
      o = obj
    }
    return o
  },
  getGuid() {
    function S4() {
      return (((1 + Math.random()) * 0x10000) | 0).toString(16).substring(1)
    }
    return (S4() + S4() + '-' + S4() + '-' + S4() + '-' + S4() + '-' + S4() + S4() + S4())
  },
  getGuid2() {
    function S4() {
      return (((1 + Math.random()) * 0x10000) | 0).toString(16).substring(1)
    }
    return S4() + S4()
  },
  isEmpty(value) {
    let result = false
    if (value == null) {
      result = true
    }
    if (typeof value === 'string' && (value.replace(/\s+/g, '') === '' || value === '')) {
      result = true
    }
    if (typeof value === 'object' && value instanceof Array && value.length === 0) {
      result = true
    }
    return result
  },
  formatTime(time) {
    //   格式：yyyy-MM-dd hh:mm:ss
    const date = new Date(Number(time))
    const Y = date.getFullYear() + '-'
    const M = (date.getMonth() + 1 < 10 ? '0' + (date.getMonth() + 1) : date.getMonth() + 1) + '-'
    const D = date.getDate() < 10 ? '0' + date.getDate() + ' ' : date.getDate() + ' '
    const h = date.getHours() < 10 ? '0' + date.getHours() + ':' : date.getHours() + ':'
    const m = date.getMinutes() < 10 ? '0' + date.getMinutes() + ':' : date.getMinutes() + ':'
    const s = date.getSeconds() < 10 ? '0' + date.getSeconds() : date.getSeconds()
    return Y + M + D + h + m + s
  },
  formatTime2(time) {
    //   格式：yyyy-MM-dd hh:mm:ss
    const date = new Date(Number(time))
    const Y = date.getFullYear() + '-'
    const M = (date.getMonth() + 1 < 10 ? '0' + (date.getMonth() + 1) : date.getMonth() + 1) + '-'
    const D = date.getDate() < 10 ? '0' + date.getDate() + ' ' : date.getDate() + ' '
    const h = date.getHours() < 10 ? '0' + date.getHours() + ':' : date.getHours() + ':'
    const m = date.getMinutes() < 10 ? '0' + date.getMinutes() : date.getMinutes()
    return Y + M + D + h + m
  },
  formatDate(time) {
    //   格式：yyyy-MM-dd
    const date = new Date(Number(time))
    const Y = date.getFullYear() + '-'
    const M = (date.getMonth() + 1 < 10 ? '0' + (date.getMonth() + 1) : date.getMonth() + 1) + '-'
    const D = date.getDate() < 10 ? '0' + date.getDate() + ' ' : date.getDate() + ' '
    return Y + M + D
  },
  formatDateCN(time) {
    //   格式：yyyy-MM-dd
    const date = new Date(Number(time))
    const Y = date.getFullYear() + '年'
    const M = (date.getMonth() + 1 < 10 ? '0' + (date.getMonth() + 1) : date.getMonth() + 1) + '月'
    const D = date.getDate() < 10 ? '0' + date.getDate() + '日' : date.getDate() + '日'
    return Y + M + D
  },
  /**
    * 字符串转数组
    * @param {*} value
    * @returns
    */
  stringToArray(value) {
    if (this.isEmpty(value)) return []
    if (typeof value !== 'string') return []
    if (value.indexOf(',') < 0) return [value]
    return value.split(',')
  },
  /**
   * 数组转字符串
   * @param {*} value
   * @returns
   */
  arrayToString(value) {
    if (typeof value === 'object' && value instanceof Array) {
      if (value.length === 0) return ''
      let str = ''
      value.forEach(element => {
        str += element + ','
      })
      return str.substr(0, str.length - 1)
    } else {
      return ''
    }
  },
  isPhone(value) {
    var myreg = /^[1][3,4,5,7,8][0-9]{9}$/
    if (!myreg.test(value)) {
      return false
    } else {
      return true
    }
  },
  isIDCardNo(value) {
    var myreg = /^[1-9]\d{7}((0\d)|(1[0-2]))(([0|1|2]\d)|3[0-1])\d{3}$|^[1-9]\d{5}[1-9]\d{3}((0\d)|(1[0-2]))(([0|1|2]\d)|3[0-1])\d{3}([0-9]|X)$/
    if (!myreg.test(value)) {
      return false
    } else {
      return true
    }
  },
  /**
     * resultFul的返回码判断
     * @param {*} res
     * @returns boolean
     */
  isOk(res) {
    if (this.isEmpty(res.data)) {
      // Modal.warning({
      //     title: '系统提示',
      //     content: "未能获取数据",
      // });
      console.error('接口返回的结果集为空')
      return false
    } else {
      if (res.data.resultCode !== 0) {
        this.$message({
          message: res.data.msg,
          type: 'warning'
        })
        return false
      } else {
        return true
      }
    }
  },
  loading: {
    show() {

    },
    hide() {

    }
  },
  initFormData(vueInstance, items, formData, withDefaultValue) {
    if (items) {
      for (const item of items) {
        this.initItemData(vueInstance, item, formData, withDefaultValue)
      }
    }
  },
  initItemData(vueInstance, item, formData, withDefaultValue) {
    if (!formData[item.key]) {
      if (item.type === 'subtable' || item.type === 'checkbox' || item.type === 'file' || item.type === 'img' ||
        item.type === 'role' || item.type === 'user' || item.type === 'organization') {
        vueInstance.$set(formData, item.key, [])
      } else if (item.type === 'slider') {
        vueInstance.$set(formData, item.key, item.options.range[0])
      } else if (item.type === 'switch') {
        vueInstance.$set(formData, item.key, false)
      } else if (item.type === 'rate') {
        vueInstance.$set(formData, item.key, 0)
      } else {
        vueInstance.$set(formData, item.key, '')
      }
    }
  }
}
