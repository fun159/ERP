import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/tenant/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/tenant/delete`,
    params: { id },
    method: 'delete'
  })
}

export function logicalDelete(id) {
  return request({
    url: `adminapi/tenant/logicalDelete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/tenant/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/tenant/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function saveOrUpdateMenu(data) {
  return request({
    url: 'adminapi/tenant/saveOrUpdateMenu',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/tenant/tenantList',
    method: 'get',
    params
  })
}
