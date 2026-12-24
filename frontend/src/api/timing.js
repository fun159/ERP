import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/jobs',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: 'adminapi/jobs/' + id,
    method: 'delete'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/jobs',
    headers: { 'Content-Type': 'application/json' },
    method: 'put',
    data
  })
}

export function updateIsPause(id) {
  return request({
    url: 'adminapi/jobs/' + id,
    method: 'put'
  })
}

export function execution(id) {
  return request({
    url: 'adminapi/jobs/exec/' + id,
    method: 'put'
  })
}
