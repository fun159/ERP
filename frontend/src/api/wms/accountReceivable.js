import request from '@/utils/request'

export function list(params) {
  return request({
    url: 'adminapi/accountReceivable/accountReceivableList',
    method: 'get',
    params
  })
}

export function info(params) {
  return request({
    url: 'adminapi/accountReceivableDetail/accountReceivableDetailList',
    method: 'get',
    params
  })
}

export function adjust(adjustData) {
  return request({
    url: `adminapi/accountReceivableDetail/adjust`,
    data: adjustData,
    method: 'post'
  })
}
