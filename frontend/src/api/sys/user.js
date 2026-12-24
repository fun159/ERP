import request from '@/utils/request'

export function userList(params) {
  return request({
    url: 'adminapi/user/userList',
    method: 'get',
    params
  })
}
