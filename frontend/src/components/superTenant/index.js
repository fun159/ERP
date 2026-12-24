import superTenant from './superTenant'

const install = function(Vue) {
  Vue.directive('superTenant', superTenant)
}

if (window.Vue) {
  window['superTenant'] = superTenant
  Vue.use(install); // eslint-disable-line
}

superTenant.install = install
export default superTenant
