import request from '@/utils/request'

export function get() {
  return request({
    url: 'adminapi/genConfig',
    method: 'get'
  })
}

export function update(data) {
  return request({
    url: 'adminapi/genConfig',
    data,
    method: 'put'
  })
}
