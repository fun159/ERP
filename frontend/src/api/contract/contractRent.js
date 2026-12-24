import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/contractRent/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/contractRent/delete`,
    params: { id },
    method: 'delete'
  })
}

export function logicalDelete(id) {
  return request({
    url: `adminapi/contractRent/logicalDelete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/contractRent/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/contractRent/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/contractRent/contractRentList',
    method: 'get',
    params
  })
}

export function sumList(params) {
  return request({
    url: 'adminapi/contractRent/contractRentSum',
    method: 'get',
    params
  })
}

export function info(id) {
  return request({
    url: 'adminapi/contractRent/contractRentInfo',
    method: 'get',
    params: { id }
  })
}
