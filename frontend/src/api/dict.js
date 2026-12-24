import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/dict/add',
    method: 'post',
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/dict/delete`,
    params: { id },
    method: 'delete'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/dict/edit',
    method: 'put',
    data
  })
}

export function list(params) {
  return request({
    url: `adminapi/dict/dictList`,
    params,
    method: 'get'
  })
}
