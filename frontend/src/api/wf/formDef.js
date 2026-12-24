import request from '@/utils/request'

export function list(params) {
  return request({
    url: 'adminapi/formDef/formDefList',
    method: 'get',
    params
  })
}

export function formMetaList(formDefId) {
  return request({
    url: 'adminapi/formDef/formMetaList',
    method: 'get',
    params: { formDefId }
  })
}

export function getFormDef(formDefId) {
  return request({
    url: 'adminapi/formDef/getFormDef',
    method: 'get',
    params: { formDefId }
  })
}
