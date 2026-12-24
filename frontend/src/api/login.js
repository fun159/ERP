import request from '@/utils/request'

export function login(userName, password, uuid, validateCode) {
  return request({
    url: '/adminapi/security/auth/login',
    method: 'post',
    data: {
      userName,
      password,
      uuid,
      validateCode
    }
  })
}

export function getInfo() {
  return request({
    url: 'adminapi/security/auth/userInfo',
    method: 'get'
  })
}

export function getCodeImg() {
  return request({
    url: 'adminapi/security/auth/code',
    method: 'get'
  })
}
