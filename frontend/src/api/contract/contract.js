import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/contract/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/contract/delete`,
    params: { id },
    method: 'delete'
  })
}

export function logicalDelete(id) {
  return request({
    url: `adminapi/contract/logicalDelete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/contract/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/contract/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/contract/contractList',
    method: 'get',
    params
  })
}

export function info(params) {
  return request({
    url: 'adminapi/contract/contractInfo',
    method: 'get',
    params
  })
}
