import request from '@/utils/request'

export function salesSummary() {
  return request({
    url: 'adminapi/report/salesSummary',
    method: 'get'
  })
}

export function salesReport(params) {
  return request({
    url: 'adminapi/report/salesReport',
    method: 'get',
    params
  })
}
