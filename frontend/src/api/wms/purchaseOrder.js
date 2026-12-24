import request from '@/utils/request'

export function add(data, approvalDraft = false) {
  return request({
    url: 'adminapi/purchaseOrder/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    params: approvalDraft ? { approvalDraft: true } : undefined,
    data
  })
}

export function startPurchaseApproval(id) {
  return request({
    url: 'adminapi/purchaseOrder/purchaseApproval/start',
    method: 'post',
    params: { id }
  })
}

export function approvePurchaseOrder({ id, approvalComment, taskInstanceId }) {
  return request({
    url: 'adminapi/purchaseOrder/purchaseApproval/approve',
    method: 'post',
    params: { id, approvalComment, taskInstanceId }
  })
}

export function del(id) {
  return request({
    url: `adminapi/purchaseOrder/delete`,
    params: { id },
    method: 'delete'
  })
}

export function audit({ id, approvalComment, isAgreed, taskInstanceId }) {
  return request({
    url: `adminapi/purchaseOrder/audit`,
    data: { id, isAgreed, approvalComment, taskInstanceId },
    method: 'post'
  })
}

export function checkMaterial({ id, approvalComment, isAgreed, taskInstanceId }) {
  return request({
    url: `adminapi/purchaseOrder/checkMaterial`,
    data: { id, isAgreed, approvalComment, taskInstanceId },
    method: 'post'
  })
}

export function logicalDelete(id) {
  return request({
    url: `adminapi/purchaseOrder/logicalDelete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/purchaseOrder/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/purchaseOrder/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/purchaseOrder/purchaseOrderList',
    method: 'get',
    params
  })
}

export function code(params) {
  return request({
    url: 'adminapi/purchaseOrder/purchaseOrderSn',
    method: 'get',
    params
  })
}
export function waitForInboundList(params) {
  return request({
    url: 'adminapi/purchaseOrder/waitForInboundList',
    method: 'get',
    params
  })
}

export function inbound(purchaseInboundDto) {
  return request({
    url: `adminapi/purchaseOrder/inbound`,
    data: purchaseInboundDto,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function pay(paymentReqDto) {
  return request({
    url: `adminapi/purchaseOrder/pay`,
    data: paymentReqDto,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function info(id) {
  return request({
    url: 'adminapi/purchaseOrder/purchaseOrderInfo',
    method: 'get',
    params: { id }
  })
}
