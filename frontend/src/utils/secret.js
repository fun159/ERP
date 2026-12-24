import sha1 from 'js-sha1'

const Secret = {
  getGatewayAPISecretKey: (goods, terrace, edition, token = '') =>
    Secret.md5(goods + terrace + edition + token),

  /**
     * 获取sign值
     */
  getSign: (params, secretKey) => {
    const sortedParams = Secret.sortObjectByKey(params)
    let concatStr = Secret.concatParams(sortedParams)
    concatStr = concatStr + secretKey
    return sha1(concatStr)
  },

  /**
     * 排序参数
     */
  sortObjectByKey: params => {
    const sortedObject = {}
    const sortedKeys = Object.keys(params).sort()
    for (const key of sortedKeys) {
      sortedObject[key] = params[key]
    }
    return sortedObject
  },

  /**
     * 拼接参数
     */
  concatParams: params => {
    let concatStr = ''
    for (const key in params) {
      if (params.hasOwnProperty(key)) {
        let element = params[key]
        if (element === undefined || element === null) {
          concatStr += ''
        } else if (element instanceof Array) {
          concatStr += ''
        } else if (element instanceof Object && !(element instanceof Date)) {
          // 对象
          concatStr += ''
        } else {
          if (element === null) {
            element = ''
          }
          if (concatStr) {
            concatStr += ('&' + key + '=' + element)
          } else {
            concatStr += (key + '=' + element)
          }
        }
      }
    }
    return concatStr
  }
}

export default Secret
