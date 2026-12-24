import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/unit/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/unit/delete`,
    params: { id },
    method: 'delete'
  })
}

export function logicalDelete(id) {
  return request({
    url: `adminapi/unit/logicalDelete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/unit/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/unit/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/unit/unitList',
    method: 'get',
    params
  })
}

export function batch(data) {
  return request({
    url: '/adminapi/unit/batchCreate',
    method: 'post',
    headers: {
      'Content-Type': 'application/json'
    },
    data
  })
}
