import request from '@/utils/request'

export function generator(data, tableName, flag) {
  return request({
    url: 'adminapi/generator/genCode',
    data: { ...data, tableName, ...flag },
    method: 'post'
  })
}
export function refresh(tableName) {
  return request({
    url: 'adminapi/generator/refresh',
    data: { tableName },
    method: 'post'
  })
}
