import request from '@/utils/request'

export function getCodeSms(mobile, smsTemplate) {
  return request({
    url: '/api/sms/sendSms',
    method: 'get',
    params: {
      mobile,
      smsTemplate
    }
  })
}
