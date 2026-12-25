import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/salesOrder/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/salesOrder/delete`,
    params: { id },
    method: 'delete'
  })
}

export function audit({ id, approvalComment, isAgreed }) {
  return request({
    url: `adminapi/salesOrder/audit`,
    data: { id, isAgreed, approvalComment },
    method: 'post'
  })
}

export function salesManagerAudit({ id, approvalComment, isAgreed }) {
  return request({
    url: `adminapi/salesOrder/salesManagerAudit`,
    data: { id, isAgreed, approvalComment },
    method: 'post'
  })
}

export function logicalDelete(id) {
  return request({
    url: `adminapi/salesOrder/logicalDelete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/salesOrder/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/salesOrder/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/salesOrder/salesOrderList',
    method: 'get',
    params
  })
}

export function info(id) {
  return request({
    url: 'adminapi/salesOrder/salesOrderInfo',
    method: 'get',
    params: { id }
  })
}

export function code(params) {
  return request({
    url: 'adminapi/salesOrder/genOrderSn',
    method: 'get',
    params
  })
}

export function waitForOutboundList(params) {
  return request({
    url: 'adminapi/salesOrder/waitForOutboundList',
    method: 'get',
    params
  })
}

export function outbound(SalesOutboundDto) {
  return request({
    url: `adminapi/salesOrder/outbound`,
    data: SalesOutboundDto,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function income(incomeReqDto) {
  return request({
    url: `adminapi/salesOrder/income`,
    data: incomeReqDto,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

// 签收结单
export function sign(id) {
  return request({
    url: `adminapi/salesOrder/sign`,
    params: { id },
    method: 'post'
  })
}

// 关联单据（生产计划、销售出库单）
export function relatedOrders(orderSn) {
  return request({
    url: `adminapi/salesOrder/relatedOrders`,
    params: { orderSn },
    method: 'get'
  })
}

