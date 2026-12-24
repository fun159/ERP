import store from '@/store'

/**
 * @param {Array} value
 * @returns {Boolean}
 * @example see @/views/auth/directive.vue
 */
export default function isSuperTenant() {
  const user = store.getters && store.getters.user
  return user && user.tenantId === 1
}
