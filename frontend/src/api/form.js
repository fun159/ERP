import request from '@/utils/request'

const wfUrl = process.env.WF_BASE_API

export function queryForm(data) {
  return request({
    url: `${wfUrl}/forms/list`,
    method: 'post',
    data
  })
}

export function getForm(id) {
  return request({
    url: `${wfUrl}/forms/` + id,
    method: 'get'
  })
}

export function saveForm(data) {
  return request({
    url: `${wfUrl}/forms/create`,
    method: 'post',
    data
  })
}

export function deleteForm(id) {
  return request({
    url: `${wfUrl}/forms/${id}`,
    method: 'delete'
  })
}

export function queryUser(tenantId, name) {
  return request({
    url: `${wfUrl}/forms/${tenantId}/user/list`,
    method: 'post',
    data: {
      searchText: name
    }
  })
}

export function queryRole(tenantId, name) {
  return request({
    url: `${wfUrl}/forms/${tenantId}/role/list`,
    method: 'post',
    data: {
      searchText: name
    }
  })
}

export function queryOrganization(tenantId) {
  return request({
    url: `${wfUrl}/forms/${tenantId}/organization/list`,
    method: 'post'
  })
}

export function queryOrganizationUser(tenantId, deptCode) {
  return request({
    url: `${wfUrl}/forms/${tenantId}/organization/user/list`,
    method: 'post',
    data: {
      deptCode: deptCode
    }
  })
}

export function saveFormData(data) {
  return request({
    url: `${wfUrl}/form/data/create`,
    method: 'post',
    data
  })
}

export function getFormData(id) {
  return request({
    url: `${wfUrl}/form/data/${id}`,
    method: 'get'
  })
}

export function filterFormData(tenantId, formId, filterData) {
  return request({
    url: `${wfUrl}/form/data/list/filter/${tenantId}/${formId}`,
    method: 'post',
    data: filterData
  })
}

export function uploadImg(token, file) {
  return request({
    url: `${wfUrl}/api/file/upload?token=` + token,
    method: 'post',
    data: {
      file: file
    }
  })
}
