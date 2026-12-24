import request from '@/utils/request'

// 获取所有的权限树
export function getPermissionTree() {
  return request({
    url: 'adminapi/permission/tree',
    method: 'get'
  })
}

export function add(data) {
  return request({
    url: 'adminapi/permission/add',
    method: 'post',
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/permission/delete`,
    params: { id },
    method: 'delete'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/permission/edit',
    method: 'put',
    data
  })
}
