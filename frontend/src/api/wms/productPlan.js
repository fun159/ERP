import request from '@/utils/request'

export function add(data) {
  return request({
    url: 'adminapi/productPlan/add',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function getInboundRequest(itemId) {
  return request({
    url: 'adminapi/productPlan/inboundRequest',
    method: 'get',
    params: { itemId }
  })
}

export function requestInbound(data) {
  return request({
    url: 'adminapi/productPlan/inboundRequest',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function getProductionResult(itemId) {
  return request({
    url: 'adminapi/productPlan/productionResult',
    method: 'get',
    params: { itemId }
  })
}

export function saveProductionResult(data) {
  return request({
    url: 'adminapi/productPlan/productionResult',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function genPlanDetail(data) {
  return request({
    url: 'adminapi/productPlan/genPlanDetail',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function pickMaterial(data) {
  return request({
    url: 'adminapi/productPlan/pickMaterial',
    method: 'post',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function del(id) {
  return request({
    url: `adminapi/productPlan/delete`,
    params: { id },
    method: 'delete'
  })
}

export function logicalDelete(id) {
  return request({
    url: `adminapi/productPlan/logicalDelete`,
    params: { id },
    method: 'delete'
  })
}

export function batchDelete(ids) {
  return request({
    url: `adminapi/productPlan/batchDelete`,
    data: ids,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function edit(data) {
  return request({
    url: 'adminapi/productPlan/edit',
    method: 'put',
    headers: { 'Content-Type': 'application/json' },
    data
  })
}

export function list(params) {
  return request({
    url: 'adminapi/productPlan/productPlanList',
    method: 'get',
    params
  })
}

export function waitForInboundList(params) {
  return request({
    url: 'adminapi/productPlan/waitForInboundList',
    method: 'get',
    params
  })
}

export function waitForOutboundList(params) {
  return request({
    url: 'adminapi/productPlan/waitForOutboundList',
    method: 'get',
    params
  })
}

export function printInfo(params) {
  return request({
    url: 'adminapi/productPlan/productPlanPrint',
    method: 'get',
    params
  })
}

export function info(params) {
  return request({
    url: 'adminapi/productPlan/productPlanInfo',
    method: 'get',
    params
  })
}

export function code(params) {
  return request({
    url: 'adminapi/productPlan/productPlanCode',
    method: 'get',
    params
  })
}

export function inbound(productInboundDto) {
  return request({
    url: `adminapi/productPlan/inbound`,
    data: productInboundDto,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}

export function outbound(productOutboundDto) {
  return request({
    url: `adminapi/productPlan/outbound`,
    data: productOutboundDto,
    headers: { 'Content-Type': 'application/json' },
    method: 'post'
  })
}
