import { getInfo } from '@/api/user'
import { queryOrganization, queryRole, queryOrganizationUser } from '@/api/form'
import common from '@/utils/common'

const state = {
  user: null,
  token: null,
  userList: [],
  roleList: [],
  organizationList: [],
  tokenCheckResult: false
}

const mutations = {
  SET_USER: (state, user) => {
    state.user = user
  },
  SET_TOKEN: (state, token) => {
    state.token = token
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
  },
  SET_TOKEN_CHECK_RESULT: (state, checkResult) => {
    state.tokenCheckResult = checkResult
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

function walkOrgTreeQueryUser(commit, tenantId, levelNodes) {
  if (levelNodes && levelNodes.length > 0) {
    for (const node of levelNodes) {
      if (node.type === 'org') {
        queryOrganizationUser(tenantId, node.code).then(response => {
          const users = response.data.map(o => ({ id: o.id, label: o.userName, type: 'user' }))
          commit('SET_ORGANIZATION_USER_LIST', { orgId: node.id, users: users })
        })
        walkOrgTreeQueryUser(commit, tenantId, node.children)
      }
    }
  }
}

function buildTree(parent, nodes) {
  const children = nodes.filter(n => n.pid === parent.id).map(o => ({ id: o.id, code: o.code, label: o.label, type: 'org' }))
  if (children.length > 0) {
    parent.children = children
    for (const child of children) {
      buildTree(child, nodes)
    }
  }
}

const actions = {
  getInfo({ commit, state }, token) {
    return new Promise((resolve, reject) => {
      getInfo(token).then(response => {
        const { data } = response
        if (!data) {
          commit('SET_TOKEN_CHECK_RESULT', false)
          reject('认证失败，请重新登录')
        }
        commit('SET_USER', data)
        commit('SET_TOKEN', token)
        queryOrganization(data.tenantId, '').then(response => {
          if (response.data && response.data.length > 0) {
            const firstLevel = response.data.filter(a => a.pid === 0).map(o => ({ id: o.id, code: o.code, label: o.label, type: 'org' }))
            for (const f of firstLevel) {
              buildTree(f, response.data)
            }
            commit('SET_ORGANIZATION_LIST', firstLevel)
            commit('SET_USER_LIST', common.deepClone(firstLevel))
            walkOrgTreeQueryUser(commit, data.tenantId, firstLevel)
          }
        })
        queryRole(data.tenantId, '').then(response => {
          commit('SET_ROLE_LIST', response.data.map(o => ({ id: o.id, label: o.name })))
        })
        resolve(data.msg)
      }).catch(error => {
        commit('SET_TOKEN_CHECK_RESULT', false)
        reject(error)
      })
    })
  }
}

export default {
  namespaced: true,
  state,
  mutations,
  actions
}
