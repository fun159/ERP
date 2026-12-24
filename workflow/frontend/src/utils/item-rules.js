export default {
  input: function(item) {
    const rules = []
    if (item.options.required) {
      rules.push({
        'required': true,
        'message': '必须填写',
        trigger: 'blur'
      })
    }
    if (item.options.dataType) {
      let pattern
      let patternInfo
      if (item.options.dataType === 'number') {
        pattern = '^-?\\d*(\\.\\d+)?$'
        patternInfo = '请输入数字'
      } else if (item.options.dataType === 'integer') {
        pattern = '^-?\\d+$'
        patternInfo = '请输入整数'
      } else if (item.options.dataType === 'float') {
        pattern = '^-?\\d*\\.\\d+$'
        patternInfo = '请输入浮点数'
      } else if (item.options.dataType === 'url') {
        patternInfo = '请输入正确的链接'
      } else if (item.options.dataType === 'email') {
        patternInfo = '请输入正确的邮箱地址'
      }
      if (pattern) {
        rules.push({
          'pattern': pattern,
          'message': '格式不匹配, ' + patternInfo,
          trigger: 'blur'
        })
      } else {
        rules.push({
          'type': item.options.dataType,
          'message': '格式不匹配, ' + patternInfo,
          trigger: 'blur'
        })
      }
    }
    if (item.options.regEx) {
      rules.push({
        'pattern': item.options.regEx,
        'message': '格式不匹配',
        trigger: 'blur'
      })
    }
    return rules
  },
  textarea: function(item) {
    const rules = []
    if (item.options.required) {
      rules.push({
        'required': true,
        'message': '必须填写',
        trigger: 'blur'
      })
    }
    if (item.options.regEx) {
      rules.push({
        'pattern': item.options.regEx,
        'message': '格式不匹配',
        trigger: 'blur'
      })
    }
    if (item.options.maxlength > 0) {
      rules.push(
        { min: 0, max: item.options.maxlength, message: '最多请输入' + item.options.maxlength + '个字符', trigger: 'blur' }
      )
    }
    return rules
  },
  '_': function(item) {
    const rules = []
    if (item.options.required) {
      rules.push({
        'required': true,
        'message': '必须填写',
        trigger: 'blur'
      })
    }
    return rules
  }
}
