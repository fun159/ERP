import request from '@/utils/request'

export function get(dictName) {
  const params = {
    dictName,
    page: 1,
    size: 9999
  }
  return request({
    url: 'adminapi/dictDetail/dictDetailList',
    method: 'get',
    params
  })
}

export function add(data) {
  return request({
    url: 'adminapi/dictDetail/add',
    method: 'post',
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/dictDetail/delete`,
    params: { id },
    method: 'delete'
  })
}

export function edit(data) {
  return request({
    url: `adminapi/dictDetail/edit`,
    method: 'put',
    data
  })
}
