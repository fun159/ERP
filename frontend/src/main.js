import Vue from 'vue'

import 'normalize.css/normalize.css' // A modern alternative to CSS resets
import ElementUI from 'element-ui'
import 'element-ui/lib/theme-chalk/index.css'
import '@/styles/index.scss' // global css
import locale from 'element-ui/lib/locale/lang/zh-CN' // lang i18n
import mavonEditor from 'mavon-editor'
import '@/utils/directives'

import '@/utils/myDialog'

// 全局utils
import myUtils from '@/utils/myUtils'

Vue.prototype.$myUtils = myUtils

// 全局过滤器定义开始
import myFilters from '@/utils/myFilters'

Object.keys(myFilters).forEach(key => {
  Vue.filter(key, myFilters[key])
})

// 全局过滤器定义结束

// 注册监听WS事件
window.addEventListener('onmessageWS', (e) => {
  const data = e && e.detail.data
  console.log('接收到的消息》》》', data)
})

Vue.prototype.$mySuccessNotify = function(content) {
  this.$notify({
    title: content,
    type: 'success',
    duration: 2500
  })
}

Vue.prototype.$myErrorNotify = function(content) {
  this.$notify({
    title: content,
    type: 'error',
    duration: 2500
  })
}

Vue.prototype.$myWarningNotify = function(content) {
  this.$notify({
    title: content,
    type: 'warning',
    duration: 2500
  })
}

Vue.prototype.$myInfoNotify = function(content) {
  this.$notify({
    title: content,
    type: 'info',
    duration: 2500
  })
}

import App from './App'
import router from './router/routers'
import permission from './components/permission'
import superTenant from './components/superTenant'
import store from './store'

import '@/icons' // icon
import './router/index' // permission control

Vue.use(mavonEditor)
Vue.use(permission)
Vue.use(superTenant)
Vue.use(ElementUI, { locale })

// 打印
import Print from '@/utils/print'
Vue.use(Print)

import '../theme/1F7AF9.css'
Vue.config.productionTip = false
require('babel-polyfill')

// import BaiduMap from 'vue-baidu-map'
// Vue.use(BaiduMap, {
//   ak: 'MEjQ36WHKhUUGBF4GAMGzGD3sQINDOzN'
// })

new Vue({
  el: '#app',
  router,
  store,
  render: h => h(App)
})
