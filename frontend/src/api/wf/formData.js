import request from '@/utils/request'

export function list(params) {
  return request({
    url: 'adminapi/formData/formDataList',
    method: 'get',
    params
  })
}

export function del(id) {
  return request({
    url: `adminapi/formData/delete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/formData/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function formData(formDataId) {
  return request({
    url: 'adminapi/formData/formData',
    method: 'get',
    params: { formDataId }
  })
}

export function add(data) {
  return request({
    url: 'adminapi/formData/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/formData/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}
