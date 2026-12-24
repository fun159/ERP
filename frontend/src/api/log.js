import request from '@/utils/request'

export function getErrDetail(id) {
  return request({
    url: 'adminapi/adminLog/error',
    params: { id },
    method: 'get'
  })
}
