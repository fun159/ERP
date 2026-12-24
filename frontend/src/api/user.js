import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/user/add',
    headers: { 'Content-Type': 'application/json' },
    method: 'post',
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/user/delete`,
    params: { id },
    method: 'delete'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/user/edit',
    headers: { 'Content-Type': 'application/json' },
    method: 'put',
    data
  })
}

export function validPass(password) {
  const data = {
    password
  }
  return request({
    url: 'adminapi/user/validPass/',
    method: 'post',
    data
  })
}

export function updatePass(newPassword, oldPassword) {
  const data = {
    newPassword, oldPassword
  }
  return request({
    url: 'adminapi/user/updatePass/',
    method: 'post',
    data
  })
}

export function updateEmail(code, data) {
  return request({
    url: `adminapi/user/updateEmail?code=${code}`,
    method: 'post',
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/user/userList',
    method: 'get',
    params
  })
}

export function findByDeptId(params) {
  return request({
    url: 'adminapi/user/findByDeptId',
    method: 'get',
    params
  })
}

