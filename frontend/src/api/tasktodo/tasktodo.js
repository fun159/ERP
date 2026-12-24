import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/taskTodo/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/taskTodo/delete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/taskTodo/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/taskTodo/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/taskTodo/taskTodoList',
    method: 'get',
    params
  })
}

export function info(params) {
  return request({
    url: 'adminapi/taskTodo/taskTodoInfo',
    method: 'get',
    params
  })
}
