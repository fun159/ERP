var QQV = (rule, value, callback) => {
  if (value === '') {
    callback(new Error('输入QQ号'))
  } else if (/^[1-9][0-9]{4,10}$/.test(value)) {
    callback()
  } else {
    callback(new Error('输入正确的QQ号'))
  }
}

// 类似金钱,首位不为0,最多2位小数
export function checkNumPot2(rule, value, callback) {
  const reg = /(^[1-9]([0-9]+)?(\.[0-9]{1,2})?$)|(^(0){1}$)|(^[0-9]\.[0-9]([0-9])?$)/
  if (value && !reg.test(value)) {
    return callback(new Error('请填写数字,最多2位小数'))
  } else {
    callback()
  }
}

// 身份证
export function checkIdNum(rule, value, callback) {
  const reg = /(^\d{15}$)|(^\d{18}$)|(^\d{17}(\d|X|x)$)/

  if (value && !reg.test(value)) {
    return callback(new Error('证件号码不正确'))
  } else {
    callback()
  }
}

// 整数
export function checkInterNum(rule, value, callback) {
  const reg = /^[0-9]*[1-9][0-9]*$/
  if (value && !reg.test(value)) {
    return callback(new Error('请输入整数'))
  } else {
    callback()
  }
}

export function checkPasswordStrong(rule, value, callback) {
  if (!value) {
    return callback(new Error('请输入密码'))
  }

  if ((/\d/.test(value)) && ((/[a-z]/.test(value)) || (/[A-Z]/.test(value))) && (/\W/.test(value)) && value.length >= 6) {
    return callback()
  } else {
    return callback(new Error('密码需要由字母、数字、特殊字符组成，且不能小于6位'))
  }
}

export default {
  QQ: [{ validator: QQV, trigger: 'blur' }],
  phone: [{ pattern: /^1[34578]\d{9}$/, message: '请填写正确的手机号', trigger: 'blur' }],
  numPot2: [{ validator: checkNumPot2, trigger: 'blur' }],
  integerNum: [{ validator: checkInterNum, trigger: 'blur' }],
  passwordStrong: [{ validator: checkPasswordStrong, trigger: 'blur' }]
}
