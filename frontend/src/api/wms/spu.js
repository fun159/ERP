import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/spu/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/spu/delete`,
    params: { id },
    method: 'delete'
  })
}

export function logicalDelete(id) {
  return request({
    url: `adminapi/spu/logicalDelete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/spu/batchDelete`,
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data: ids
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/spu/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/spu/spuList',
    method: 'get',
    params
  })
}

export function info(params) {
  return request({
    url: 'adminapi/spu/spuInfo',
    method: 'get',
    params
  })
}
