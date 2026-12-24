import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/capitalAccountLog/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/capitalAccountLog/delete`,
    params: { id },
    method: 'delete'
  })
}

export function logicalDelete(id) {
  return request({
    url: `adminapi/capitalAccountLog/logicalDelete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/capitalAccountLog/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/capitalAccountLog/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/capitalAccountLog/capitalAccountLogList',
    method: 'get',
    params
  })
}
