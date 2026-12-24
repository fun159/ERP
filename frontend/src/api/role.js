import request from '@/utils/request'

// 获取所有的Role
export function getAll() {
  return request({
    url: 'adminapi/role/all',
    method: 'get'
  })
}

export function add(data) {
  return request({
    url: 'adminapi/role/add',
    method: 'post',
    data
  })
}

export function get(id) {
  return request({
    url: 'adminapi/role/get',
    params: { id },
    method: 'get'
  })
}

export function getLevel() {
  return request({
    url: 'adminapi/role/level',
    method: 'get'
  })
}

export function del(id) {
  return request({
    url: 'adminapi/role/delete',
    params: { id },
    method: 'delete'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/role/edit',
    method: 'put',
    data
  })
}

export function editPermission(data) {
  return request({
    url: 'adminapi/role/permission',
    method: 'put',
    data
  })
}

export function editMenu(data) {
  return request({
    url: 'adminapi/role/menu',
    method: 'put',
    data
  })
}
