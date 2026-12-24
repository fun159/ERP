import { login, getInfo } from '@/api/login'
import { getAll as getAllRoles } from '@/api/role'
import { deptList } from '@/api/sys/dept'
import { findByDeptId } from '@/api/user'
import { getToken, setToken, removeToken } from '@/utils/auth'

import { createSocket } from '@sven0706/websocket'

import common from '@/utils/common'

function buildTree(parent, nodes) {
  const children = nodes.filter(n => n.pid === parent.id).map(o => ({ id: o.id, code: o.code, label: o.label, type: 'org' }))
  if (children.length > 0) {
    parent.children = children
    for (const child of children) {
      buildTree(child, nodes)
    }
  }
}

function walkOrgTreeQueryUser(commit, levelNodes) {
  if (levelNodes && levelNodes.length > 0) {
    for (const node of levelNodes) {
      if (node.type === 'org') {
        findByDeptId({ deptCode: node.code }).then(response => {
          const users = response.map(o => ({ id: o.id, label: o.userName, type: 'user' }))
          commit('SET_ORGANIZATION_USER_LIST', { orgId: node.id, users: users })
        })
        walkOrgTreeQueryUser(commit, node.children)
      }
    }
  }
}
function walkOrgTreeSetUser(levelNodes, orgId, users) {
  if (levelNodes && levelNodes.length > 0) {
    for (const node of levelNodes) {
      if (node.type === 'org') {
        if (node.id === orgId) {
          if (node.children) {
            node.children = node.children.concat(users)
          } else {
            node.children = users
          }
        } else {
          walkOrgTreeSetUser(node.children, orgId, users)
        }
      }
    }
  }
}
const user = {
  state: {
    token: getToken(),
    user: {},
    roles: [],
    // 第一次加载菜单时用到
    loadMenus: false,
    // 工作流选择角色,用户，组织
    roleList: [],
    organizationList: [],
    userList: []

  },

  mutations: {
    SET_TOKEN: (state, token) => {
      state.token = token
    },
    SET_USER: (state, user) => {
      state.user = user
    },
    SET_ROLES: (state, roles) => {
      state.roles = roles
    },
    SET_LOAD_MENUS: (state, loadMenus) => {
      state.loadMenus = loadMenus
    },
    SET_USER_LIST: (state, list) => {
      state.userList = list
    },
    SET_ROLE_LIST: (state, list) => {
      state.roleList = list
    },
    SET_ORGANIZATION_LIST: (state, list) => {
      state.organizationList = list
    },
    SET_ORGANIZATION_USER_LIST: (state, payload) => {
      walkOrgTreeSetUser(state.userList, payload.orgId, payload.users)
    }
  },

  actions: {
    // 登录
    Login({ commit }, userInfo) {
      const userName = userInfo.userName
      const password = userInfo.password
      const rememberMe = userInfo.rememberMe
      const uuid = userInfo.uuid
      const validateCode = userInfo.code
      return new Promise((resolve, reject) => {
        login(userName, password, uuid, validateCode).then(res => {
          console.log('>>>>>', res)
          setToken(res.token, rememberMe)
          commit('SET_TOKEN', res.token)
          setUserInfo(res.user, commit)
          // 第一次加载菜单时用到， 具体见 src 目录下的 permission.js
          commit('SET_LOAD_MENUS', true)

          try {
            createSocket(`${process.env.WS_API}/api/ws/${res.user.id}`)
          } catch (e) {
            console.log('ws失败', e)
          }

          resolve()
        }).catch(error => {
          reject(error)
        })
      })
    },

    // 获取用户信息
    GetInfo({ commit }) {
      return new Promise((resolve, reject) => {
        getInfo().then(res => {
          setUserInfo(res, commit)
          resolve(res)
        }).catch(error => {
          reject(error)
        })
      })
    },

    // 登出
    LogOut({ commit }) {
      return new Promise((resolve, reject) => {
        commit('SET_TOKEN', '')
        commit('SET_ROLES', [])
        removeToken()
        resolve()
      })
    },

    updateLoadMenus({ commit }) {
      return new Promise((resolve, reject) => {
        commit('SET_LOAD_MENUS', false)
      })
    },

    wfInitOrg({ commit }) {
      getAllRoles().then(res => {
        commit('SET_ROLE_LIST', res.map(o => ({ id: o.id, label: o.name })))
      })
      deptList().then(res => {
        if (res) {
          const firstLevel = res.filter(a => a.pid === 0).map(o => ({ id: o.id, code: o.code, label: o.label, type: 'org' }))
          for (const f of firstLevel) {
            buildTree(f, res)
          }
          commit('SET_ORGANIZATION_LIST', firstLevel)
          commit('SET_USER_LIST', common.deepClone(firstLevel))
          walkOrgTreeQueryUser(commit, firstLevel)
        }
      })
    }
  }
}

export const setUserInfo = (res, commit) => {
  // 如果没有任何权限，则赋予一个默认的权限，避免请求死循环
  if (res.roles.length === 0) {
    commit('SET_ROLES', ['ROLE_SYSTEM_DEFAULT'])
  } else {
    commit('SET_ROLES', res.roles)
  }
  commit('SET_USER', res)
}

export default user
