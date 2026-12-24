import common from '@/utils/common'
import itemRules from '@/utils/item-rules'

export default {
  cloneItem(item) {
    const newItem = common.deepClone(item)
    newItem.key = common.getGuid()
    newItem.code = `code_${common.getGuid2()}`
    return newItem
  },
  findItemByKey(itemList, itemKey) {
    let result = null
    for (const item of itemList) {
      if (item.key === itemKey) {
        result = item
        return result
      } else if (item.type === 'subtable' && item.cols != null && item.cols.length > 0) {
        result = this.findItemByKey(item.cols, itemKey)
        if (result) {
          return result
        }
      } else if (item.type === 'grid' && item.cols != null && item.cols.length > 0) {
        for (const col of item.cols) {
          result = this.findItemByKey(col.list, itemKey)
          if (result) {
            return result
          }
        }
      }
    }
    return result
  },
  buildRules(itemList, rules) {
    for (const item of itemList) {
      if (item.type !== 'redTitle' || item.type !== 'subtable' || item.type !== 'grid') {
        const builder = itemRules[item.type] || itemRules['_']
        if (builder) {
          rules[item.key] = builder(item)
        }
      }
      if (item.type === 'grid' && item.cols != null && item.cols.length > 0) {
        for (const col of item.cols) {
          this.buildRules(col.list, rules)
        }
      }
    }
  }
}
