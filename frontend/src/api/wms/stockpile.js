import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/stockpile/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/stockpile/delete`,
    params: { id },
    method: 'delete'
  })
}

export function logicalDelete(id) {
  return request({
    url: `adminapi/stockpile/logicalDelete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/stockpile/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/stockpile/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/stockpile/stockpileList',
    method: 'get',
    params
  })
}

export function getStockBySkuSn(params) {
  return request({
    url: 'adminapi/stockpile/getStockBySkuSn',
    method: 'get',
    params
  })
}

export function editStock(data) {
  return request({
    url: 'adminapi/stockpile/editByStock',
    method: 'put',
    data
  })
}
