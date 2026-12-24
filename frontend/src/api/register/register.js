import request from '@/utils/request'

export function pullRegister(phone, smsCode, password, delegate, name, addressDetail, provinceName, cityName, countyName) {
  return request({
    url: '/adminapi/tenant/register',
    method: 'post',
    data: {
      phone,
      smsCode,
      password,
      delegate,
      name,
      addressDetail,
      provinceName,
      cityName,
      countyName
    }
  })
}
