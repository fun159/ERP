import request from '@/utils/request'

export function list(params) {
  return request({
    url: 'adminapi/accountPayable/accountPayableList',
    method: 'get',
    params
  })
}

export function info(params) {
  return request({
    url: 'adminapi/accountPayableDetail/accountPayableDetailList',
    method: 'get',
    params
  })
}

export function adjust(adjustData) {
  return request({
    url: `adminapi/accountPayableDetail/adjust`,
    data: adjustData,
    method: 'post'
  })
}
