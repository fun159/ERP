/**
 *
 * 公共过滤器定义, 每个vue组件都可以直接使用
 */

const myFilters = {
  // 订单状态
  orderStatus(value) {
    const tempObject = {
      '-1': '草稿',
      '200': '待付款',
      '201': '待商户发货',
      '300': '商户已发货',
      '401': '平台已收货',
      '402': '平台已入库',
      '403': '平台已发货',
      '500': '完成',
      '101': '订单已取消',
      '601': '退货中',
      '602': '已退货'
    }

    return tempObject[value] || '未知'
  },

  // 付款状态
  payStatus(value) {
    const tempObject = {
      '0': '未收款',
      '1': '已收款'
    }

    return tempObject[value] || '未知'
  },

  // 支付方式
  paymentType(value) {
    const tempObject = {
      '1': '货到付款',
      '2': '微信付款'
    }

    return tempObject[value] || '未知'
  },

  // 配送方式
  deliveryType(value) {
    const tempObject = {
      '1': '送货上门',
      '2': '自提货物'
    }

    return tempObject[value] || '未知'
  },

  // 取消类型
  cancelType(value) {
    const tempObject = {
      '1': '超时取消',
      '2': '用户取消'
    }

    return tempObject[value] || '未知'
  },
  // 订单类型
  orderType(value) {
    const tempObject = {
      '1': '购物车',
      '2': '普通',
      '3': '秒杀',
      '4': '团购'
    }

    return tempObject[value] || '未知'
  },

  // 是否合并
  isMerge(value) {
    const tempObject = {
      '0': '普通订单',
      '1': '合并订单'
    }

    return tempObject[value] || '未知'
  },

  // 发货状态
  shippingStatus(value) {
    const tempObject = {
      '0': '未发货',
      '1': '已发货',
      '2': '已收货',
      '3': '退货'
    }

    return tempObject[value] || '未知'
  },

  moneyFormat(s) {
    if (/[^0-9\.]/.test(s)) return ''
    s = s + ''
    s = s.replace(/^(\d*)$/, '$1.')
    s = (s + '00').replace(/(\d*\.\d\d)\d*/, '$1')
    s = s.replace('.', ',')
    var re = /(\d)(\d{3},)/
    while (re.test(s)) { s = s.replace(re, '$1,$2') }
    s = s.replace(/,(\d\d)$/, '.$1')
    return s.replace(/^\./, '0.')
  },

  // 数字价格转换成人民币大小写
  chinaCost(numberVal) {
    const numberValue = String(Math.round(numberVal * 100)) // 数字金额
    let chineseValue = '' // 转换后的汉字金额
    const String1 = '零壹贰叁肆伍陆柒捌玖' // 汉字数字
    let String2 = '万仟佰拾亿仟佰拾万仟佰拾元角分' // 对应单位
    const len = numberValue.length // numberValue 的字符串长度
    let Ch1 // 数字的汉语读法
    let Ch2 // 数字位的汉字读法
    let nZero = 0 // 用来计算连续的零值的个数
    let String3 // 指定位置的数值
    if (len > 15) {
      return ''
    }
    if (numberValue === 0) {
      chineseValue = '零元整'
      return chineseValue
    }
    String2 = String2.substr(String2.length - len, len) // 取出对应位数的STRING2的值
    for (let i = 0; i < len; i++) {
      String3 = parseInt(numberValue.substr(i, 1), 10) // 取出需转换的某一位的值
      if (i !== (len - 3) && i !== (len - 7) && i !== (len - 11) && i !== (len - 15)) {
        if (String3 === 0) {
          Ch1 = ''
          Ch2 = ''
          nZero = nZero + 1
        } else if (String3 !== 0 && nZero !== 0) {
          Ch1 = '零' + String1.substr(String3, 1)
          Ch2 = String2.substr(i, 1)
          nZero = 0
        } else {
          Ch1 = String1.substr(String3, 1)
          Ch2 = String2.substr(i, 1)
          nZero = 0
        }
      } else { // 该位是万亿，亿，万，元位等关键位
        if (String3 !== 0 && nZero !== 0) {
          Ch1 = '零' + String1.substr(String3, 1)
          Ch2 = String2.substr(i, 1)
          nZero = 0
        } else if (String3 !== 0 && nZero === 0) {
          Ch1 = String1.substr(String3, 1)
          Ch2 = String2.substr(i, 1)
          nZero = 0
        } else if (String3 === 0 && nZero >= 3) {
          Ch1 = ''
          Ch2 = ''
          nZero = nZero + 1
        } else {
          Ch1 = ''
          Ch2 = String2.substr(i, 1)
          nZero = nZero + 1
        }
        if (i === (len - 11) || i === (len - 3)) { // 如果该位是亿位或元位，则必须写上
          Ch2 = String2.substr(i, 1)
        }
      }
      chineseValue = chineseValue + Ch1 + Ch2
    }
    if (String3 === 0) { // 最后一位（分）为0时，加上“整”
      chineseValue = chineseValue + '整'
    }
    return chineseValue
  }
}

export default myFilters
