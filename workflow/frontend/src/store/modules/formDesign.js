import common from '@/utils/common'
import formBuilderUtil from '@/utils/form-builder'

export default {
  namespaced: true,
  state: {
    showType: '',
    activeKey: '',
    itemList: [],
    businessBuilder: false,
    activeItem: { options: { }, dateTimeTypeOptions: [] },
    formAttr: {
      align: 'left',
      size: 'medium',
      labelWidth: '100px'
    },
    rules: {}
  },
  mutations: {
    updateActiveKey(state, value) {
      state.activeKey = value
      const item = formBuilderUtil.findItemByKey(state.itemList, value)
      state.activeItem = item != null ? item : { options: {}}
      state.showType = item != null ? item.type : ''
    },
    updateItem(state, value) {
      const item = formBuilderUtil.findItemByKey(state.itemList, value.key)
      if (item != null) {
        Object.assign(item, value)
      }
    },
    changeItemList(state, value) {
      state.itemList = [...value]
    },
    copyOneItem(state, itemKey) {
      const index = state.itemList.findIndex(a => a.key === itemKey)
      const indexItem = formBuilderUtil.cloneItem(state.itemList[index])

      if (index >= 0) {
        state.itemList.splice(index + 1, 0, indexItem)
        state.activeKey = indexItem.key
        state.showType = indexItem.type
        state.activeItem = indexItem
      }
    },
    updateFormAttr(state, value) {
      state.formAttr = value
    },
    deleteOneItem(state, itemKey) {
      const index = state.itemList.findIndex(a => a.key === itemKey)
      if (index >= 0) {
        state.itemList.splice(index, 1)
        state.activeKey = ''
        state.showType = ''
        state.activeItem = null
      }
    },
    updateFormList(state, value) {
      state.formList = value
      value.forEach(element => {
        if (element.type !== 'grid') {
          state.rules[element.key] = [{ required: element.options.required, message: '必填项不能为空', trigger: 'blur' }]
        } else {
          element.cols.forEach(element2 => {
            element2.list.forEach(element3 => {
              if (element3.type !== 'grid') { state.rules[element3.key] = [{ required: element3.options.required, message: '必填项不能为空', trigger: 'blur' }] }
            })
          })
        }
      })
    },
    updateActiveItem(state, value) {
      state.activeForm = value
      state.activeKey = value.key
      state.showType = value.type
    },
    updateBusinessBuilder(state, value) {
      state.businessBuilder = value
    }
  },
  actions: {
    setFormList({ commit }, value) {
      window.localStorage.formList = JSON.stringify(value)
      commit('updateFormList', value)
    },
    addFormList({ commit, state }, form) {
      console.log('addFormList')
      // let newFormList = JSON.parse(window.localStorage.formList).push(form);

      const newFormList = common.deepClone(state.formList)
      newFormList.push(form)
      window.localStorage.formList = JSON.stringify(newFormList)
      commit('updateFormList', newFormList)
    },
    removeFormList({ commit }, key) {
      const newFormList = JSON.parse(window.localStorage.formList)
      let delIndex = -1
      for (let i = 0; i < newFormList.length; i++) {
        const element = newFormList[i]

        if (element.key === key) {
          delIndex = i
        }
      }
      if (delIndex !== -1) {
        newFormList.splice(delIndex, 1)
      } else {
        console.warn('未找到此表单key', key)
      }
      window.localStorage.formList = JSON.stringify(newFormList)
      commit('updateFormList', newFormList)
    }
  },
  getters: {
    getFormRules(state) {
      const rules = {}
      state.formList.forEach(element => {
        rules[element.key] = [{ required: element.options.required, message: '必填项不能为空', trigger: 'blur' }]
      })
      return rules
    }
  }
}
