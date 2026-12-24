import request from '@/utils/request'

export function upload(data) {
  return request({
    url: 'adminapi/sys/upload/upload',
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    data: data
  })
}
