import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/currencyType/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/currencyType/delete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/currencyType/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/currencyType/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/currencyType/currencyTypeList',
    method: 'get',
    params
  })
}
