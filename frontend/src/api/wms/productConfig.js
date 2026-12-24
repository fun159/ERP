import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/productConfig/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/productConfig/delete`,
    params: { id },
    method: 'delete'
  })
}

export function logicalDelete(id) {
  return request({
    url: `adminapi/productConfig/logicalDelete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/productConfig/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/productConfig/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/productConfig/productConfigList',
    method: 'get',
    params
  })
}

export function info(params) {
  return request({
    url: 'adminapi/productConfig/productConfigInfo',
    method: 'get',
    params
  })
}
