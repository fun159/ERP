import request from '@/utils/request'
/**
 * 导出excel
 * @param {*} url //请求地址
 * @param {*} data //请求数据
 */
export function downFile(url, data) {
  return request({
    url: url,
    method: 'post',
    data,
    responseType: 'blob'
  })
}
