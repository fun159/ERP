import Vue from 'vue'
import App from './App.vue'
import 'normalize.css/normalize.css'
import router from './router'
import store from './store'
import Element from 'element-ui'
import './styles/element-variables.scss'
import '@/styles/index.scss' // global css

Vue.config.productionTip = false
Vue.use(Element)

new Vue({
  router,
  store,
  render: (h) => h(App)
}).$mount('#app')
