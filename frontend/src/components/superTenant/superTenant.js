import store from '@/store'

export default {
  inserted(el, binding, vnode) {
    let { value } = binding
    if (value === false || value === 'false' || value === '0' || value === 'n' || value === 'N' || value === 'NO' || value === 'no') {
      value = false
    } else {
      value = true
    }

    const user = store.getters && store.getters.user

    const isSuper = user && user.tenantId === 1
    if ((!isSuper && value) || (isSuper && !value)) {
      el.parentNode && el.parentNode.removeChild(el)
    }
  }
}
