export default {
  initFormData(vueInstance, itemList, formData) {
    if (itemList && itemList.length > 0) {
      for (const item of itemList) {
        if (!formData[item.key]) {
          if (item.type === 'subtable' || item.type === 'checkbox' || item.type === 'file' || item.type === 'img' ||
            item.type === 'role' || item.type === 'user' || item.type === 'organization') {
            vueInstance.$set(formData, item.key, [])
          } else {
            vueInstance.$set(formData, item.key, item.options.defaultValue || '')
          }
        }
      }
    }
  }
}
