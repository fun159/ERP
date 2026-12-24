import request from '@/utils/request'

export function count() {
  return request({
    url: 'adminapi/visits',
    method: 'post'
  })
}

export function get() {
  return request({
    url: 'adminapi/visits',
    method: 'get'
  })
}

export function getChartData() {
  return request({
    url: 'adminapi/visits/chartData',
    method: 'get'
  })
}
