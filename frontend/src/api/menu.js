import request from '@/utils/request'

// 获取所有的菜单树
export function getMenusTree() {
  return request({
    url: 'adminapi/menu/treeMenuAndBtn',
    method: 'get'
  })
}

export function buildMenus() {
  return request({
    url: 'adminapi/menu/build',
    method: 'get'
  })
}

export function add(data) {
  return request({
    url: 'adminapi/menu/add',
    method: 'post',
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/menu/delete`,
    params: { id },
    method: 'delete'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/menu/edit',
    method: 'put',
    data
  })
}
