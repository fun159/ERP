import request from '@/utils/request'

// 本机并行调试时，8890 是原版 ERP，8891 是包含承运商接口的后端。
const baseURL = process.env.NODE_ENV === 'development' && process.env.BASE_API === 'http://127.0.0.1:8890'
  ? 'http://127.0.0.1:8891'
  : process.env.BASE_API
const url = 'adminapi/carrier/'
const headers = { 'Content-Type': 'application/json' }

export function list(params) {
  return request({ baseURL, url: url + 'carrierList', method: 'get', params })
}

export function getInfo(id) {
  return request({ baseURL, url: url + 'getInfo', method: 'get', params: { id }})
}

export function add(data) {
  return request({ baseURL, url: url + 'add', method: 'post', headers, data })
}

export function edit(data) {
  return request({ baseURL, url: url + 'edit', method: 'put', headers, data })
}

export function del(id) {
  return request({ baseURL, url: url + 'delete', method: 'delete', params: { id }})
}

export function batchDelete(ids) {
  return request({ baseURL, url: url + 'batchDelete', method: 'post', headers, data: ids })
}
