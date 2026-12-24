import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/config/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/config/delete`,
    params: { id },
    method: 'delete'
  })
}

export function logicalDelete(id) {
  return request({
    url: `adminapi/config/logicalDelete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/config/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/config/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/config/configList',
    method: 'get',
    params
  })
}

export function getSpecialConfigDto(params) {
  return request({
    url: 'adminapi/config/getSpecialConfigDto',
    method: 'get',
    params
  })
}

export function getspuAttributeConfigDto(params) {
  return request({
    url: 'adminapi/config/getSpuAttributeConfigDto',
    method: 'get',
    params
  })
}
