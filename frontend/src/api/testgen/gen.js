import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/gen/add',
    method: 'post',
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/gen/delete`,
    params: { id },
    method: 'delete'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/gen/edit',
    method: 'put',
    data
  })
}
