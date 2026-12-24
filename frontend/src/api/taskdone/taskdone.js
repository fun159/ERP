import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/taskdone/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/taskDone/delete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/taskDone/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/taskDone/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/taskDone/taskDoneList',
    method: 'get',
    params
  })
}

export function info(params) {
  return request({
    url: 'adminapi/taskDone/taskDoneInfo',
    method: 'get',
    params
  })
}

export function approvalCommentList(params) {
  return request({
    url: 'adminapi/taskDone/approvalCommentList',
    method: 'get',
    params
  })
}
