const INPUT_METADATA = {
  title: '单行文本',
  code: '',
  type: 'input',
  icon: 'danhangwenben',
  value: '',
  options: {
    isShowInRow: true,
    query: {
      enabled: false,
      con: 'like',
      cons: [
        { value: 'like', label: '像' },
        { value: 'eq', label: '等于' }
      ]
    },
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    defaultValue: '',
    required: false,
    disabled: false,
    visible: true,
    dataType: 'string',
    placeholder: '',
    regEx: '',
    option: [
      {
        value: 'string',
        label: '字符串'
      },
      {
        value: 'number',
        label: '数字'
      },
      {
        value: 'integer',
        label: '整数'
      },
      {
        value: 'float',
        label: '浮点数'
      },
      {
        value: 'url',
        label: 'URL地址'
      },
      {
        value: 'email',
        label: '邮箱地址'
      }
    ]
  },
  key: '',
  rules: []
}

const TEXTAREA_METADATA = {
  title: '多行文本',
  type: 'textarea',
  code: '',
  icon: 'duohangwenben',
  value: '',
  options: {
    isShowInRow: true,
    query: {
      enabled: false,
      con: 'like',
      cons: [
        { value: 'like', label: '像' },
        { value: 'eq', label: '等于' }
      ]
    },
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    defaultValue: '',
    required: false,
    disabled: false,
    placeholder: '',
    regEx: '',
    option: [],
    maxlength: 100
  },
  key: ''
}

const RATE_METADATA = {
  title: '评分',
  type: 'rate',
  icon: 'rate',
  value: 0,
  code: '',
  options: {
    isShowInRow: true,
    query: {
      enabled: false,
      con: 'eq',
      cons: [
        { value: 'eq', label: '等于' }
      ]
    },
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    defaultValue: 0,
    required: false,
    disabled: false,
    option: []
  },
  key: ''
}

const COLOR_PICKER_METADATA = {
  title: '颜色选择器',
  type: 'colorPicker',
  icon: 'colorPicker',
  value: '',
  code: '',
  options: {
    isShowInRow: true,
    width: '100%',
    defaultValue: '0',
    required: false,
    labelWidth: 100,
    isLabelWidth: false,
    option: []
  },
  key: ''
}

const SLIDER_METADATA = {
  title: '滑块',
  type: 'slider',
  icon: 'slider',
  value: 1,
  code: '',
  options: {
    isShowInRow: true,
    query: {
      enabled: false,
      con: 'eq',
      cons: [
        { value: 'eq', label: '等于' }
      ]
    },
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    defaultValue: 0,
    required: false,
    disabled: false,
    range: [1, 100],
    option: []
  },
  key: ''
}

const ITEM_TEXT_METADATA = {
  title: '文字',
  type: 'itemText',
  icon: 'text',
  value: '',
  code: '',
  options: {
    isShowInRow: true,
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    required: false,
    disabled: false,
    option: []
  },
  key: ''
}

const NUMBER_METADATA = {
  title: '计数器',
  type: 'number',
  code: '',
  icon: 'jishubiaoqian',
  value: 0,
  options: {
    isShowInRow: true,
    query: {
      enabled: false,
      con: 'eq',
      cons: [
        { value: 'eq', label: '等于' }
      ]
    },
    width: '120px',
    labelWidth: 100,
    isLabelWidth: false,
    min: 0,
    max: 100,
    defaultValue: 0,
    required: false,
    disabled: false,
    option: []
  },
  key: ''
}

const RADIO_METADATA = {
  title: '单选框组',
  type: 'radio',
  code: '',
  icon: 'danxuankuang',
  value: '',
  options: {
    isShowInRow: true,
    query: {
      enabled: false,
      con: 'eq',
      cons: [
        { value: 'eq', label: '等于' }
      ]
    },
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    required: false,
    disabled: false,
    defaultValue: '',
    option: [
      {
        value: '值1',
        label: '选项1'
      },
      {
        value: '值2',
        label: '选项2'
      },
      {
        value: '值3',
        label: '选项3'
      }
    ]
  },
  key: ''
}

const CHECKBOX_METADATA = {
  title: '多选框组',
  type: 'checkbox',
  code: '',
  icon: 'duoxuankuang1',
  value: [],
  options: {
    isShowInRow: true,
    query: {
      enabled: false,
      con: 'in',
      cons: [
        { value: 'in', label: '包括' }
      ]
    },
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    required: false,
    disabled: false,
    option: [
      {
        value: '值1',
        label: '选项1'
      },
      {
        value: '值2',
        label: '选项2'
      },
      {
        value: '值3',
        label: '选项3'
      }
    ]
  },
  key: ''
}

const DATE_TIME_METADATA = {
  title: '时间选择器',
  type: 'datetime',
  code: '',
  icon: 'shijianxuanzeqi',
  value: '',
  options: {
    isShowInRow: true,
    query: {
      enabled: false,
      con: 'eq',
      cons: [
        { value: 'btn', label: '区间' },
        { value: 'eq', label: '等于' }
      ]
    },
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    format: ['date', 'yyyy-MM-dd'],
    defaultValue: '',
    required: false,
    disabled: false,
    placeholder: '',
    option: []
  },
  key: '',
  dateTimeTypeOptions: [
    {
      value: 'year',
      label: '年',
      children: [
        {
          value: 'yyyy',
          label: 'yyyy'
        },
        {
          value: 'yyyy年',
          label: 'yyyy年'
        }
      ]
    },
    {
      value: 'month',
      label: '年月',
      children: [
        {
          value: 'yyyy-MM',
          label: 'yyyy-MM'
        },
        {
          value: 'yyyy/MM',
          label: 'yyyy/MM'
        },
        {
          value: 'yyyy年MM月',
          label: 'yyyy年MM月'
        }
      ]
    },
    {
      value: 'date',
      label: '年月日',
      children: [
        {
          value: 'yyyy-MM-dd',
          label: 'yyyy-MM-dd'
        },
        {
          value: 'yyyy/MM/dd',
          label: 'yyyy/MM/dd'
        },
        {
          value: 'yyyy年MM月dd日',
          label: 'yyyy年MM月dd日'
        }
      ]
    },
    {
      value: 'hm',
      label: '时分',
      children: [
        {
          value: 'HH:mm',
          label: 'HH:mm'
        },
        {
          value: 'HH时mm分',
          label: 'HH时mm分'
        }
      ]
    },
    {
      value: 'hms',
      label: '时分秒',
      children: [
        {
          value: 'HH:mm:ss',
          label: 'HH:mm:ss'
        },
        {
          value: 'HH时mm分ss秒',
          label: 'HH时mm分ss秒'
        }
      ]
    },
    {
      value: 'datetime',
      label: '年月日时分',
      children: [
        {
          value: 'yyyy-MM-dd HH:mm',
          label: 'yyyy-MM-dd HH:mm'
        },
        {
          value: 'yyyy/MM/dd HH:mm',
          label: 'yyyy/MM/dd HH:mm'
        },
        {
          value: 'yyyy年MM月dd日 HH时mm分',
          label: 'yyyy年MM月dd日 HH时mm分'
        }
      ]
    },
    {
      value: 'datetime',
      label: '年月日时分秒',
      children: [
        {
          value: 'yyyy-MM-dd HH:mm:ss',
          label: 'yyyy-MM-dd HH:mm:ss'
        },
        {
          value: 'yyyy/MM/dd HH:mm:ss',
          label: 'yyyy/MM/dd HH:mm:ss'
        },
        {
          value: 'yyyy年MM月dd日 HH时mm分ss秒',
          label: 'yyyy年MM月dd日 HH时mm分ss秒'
        }
      ]
    }
  ]
}

const SELECT_METADATA = {
  title: '下拉选择框',
  type: 'select',
  code: '',
  icon: 'xialaxuanze',
  value: '',
  options: {
    isShowInRow: true,
    query: {
      enabled: false,
      con: 'eq',
      cons: [
        { value: 'eq', label: '等于' }
      ]
    },
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    defaultValue: '',
    required: false,
    disabled: false,
    placeholder: '',
    option: [
      {
        value: '值1',
        label: '选项1'
      },
      {
        value: '值2',
        label: '选项2'
      },
      {
        value: '值3',
        label: '选项3'
      }
    ]
  },
  key: ''
}

const SWITCH_METADATA = {
  title: '开关',
  type: 'switch',
  code: '',
  icon: 'kaiguan',
  value: false,
  options: {
    isShowInRow: true,
    query: {
      enabled: false,
      con: 'eq',
      cons: [
        { value: 'eq', label: '等于' }
      ]
    },
    labelWidth: 100,
    isLabelWidth: false,
    defaultValue: false,
    required: false,
    disabled: false,
    option: []
  },
  key: ''
}

const RED_TITLE_METADATA = {
  title: '红头',
  type: 'redTitle',
  icon: 'redtitle',
  value: '',
  options: {
    width: '100%',
    fontSize: 25,
    textColor: '#ff0000',
    option: []
  },
  key: ''
}

const BASE_ITEMS = [INPUT_METADATA, TEXTAREA_METADATA, RATE_METADATA, COLOR_PICKER_METADATA, SLIDER_METADATA,
  ITEM_TEXT_METADATA, NUMBER_METADATA, RADIO_METADATA, CHECKBOX_METADATA, DATE_TIME_METADATA, SELECT_METADATA,
  SWITCH_METADATA, RED_TITLE_METADATA]

const FILE_METADATA = {
  title: '文件',
  type: 'file',
  code: '',
  icon: 'file',
  value: [],
  options: {
    isShowInRow: true,
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    required: false,
    disabled: false,
    limit: 1,
    option: []
  },
  key: ''
}

const IMG_METADATA = {
  title: '图片',
  type: 'img',
  code: '',
  icon: 'img',
  value: [],
  options: {
    isShowInRow: true,
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    required: false,
    disabled: false,
    limit: 1,
    tip: '',
    option: []
  },
  key: ''
}

const HTML_METADATA = {
  title: 'HTML',
  type: 'html',
  code: '',
  icon: 'html',
  value: '',
  options: {
    isShowInRow: true,
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    defaultValue: '',
    required: false,
    disabled: false,
    option: []
  },
  key: ''
}

const SUB_TABLE_METADATA = {
  title: '子表单',
  type: 'subtable',
  code: '',
  icon: 'subtable',
  value: [],
  cols: [],
  options: {
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    required: false,
    disabled: false,
    option: []
  },
  key: ''
}

const SENIOR_ITEMS = [FILE_METADATA, IMG_METADATA, HTML_METADATA, SUB_TABLE_METADATA]

const GRID_METADATA = {
  title: '栅格布局',
  type: 'grid',
  icon: 'ai211',
  value: [],
  cols: [
    {
      span: 12,
      list: []
    },
    {
      span: 12,
      list: []
    }
  ],
  key: '',
  options: {
    option: []
  }
}

const LAYOUT_ITEMS = [GRID_METADATA]

const ORGANIZATION_METADATA = {
  title: '组织选择器',
  type: 'organization',
  icon: 'organization',
  value: [],
  options: {
    isShowInRow: true,
    query: {
      enabled: false,
      con: 'in',
      cons: [
        { value: 'in', label: '包括' }
      ]
    },
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    required: false,
    disabled: false,
    option: []
  },
  key: ''
}

const USER_METADATA = {
  title: '人员选择器',
  type: 'user',
  icon: 'user',
  value: [],
  options: {
    isShowInRow: true,
    query: {
      enabled: false,
      con: 'in',
      cons: [
        { value: 'in', label: '包括' }
      ]
    },
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    required: false,
    disabled: false,
    option: []
  },
  key: ''
}

const ROLE_METADATA = {
  title: '角色选择器',
  type: 'role',
  icon: 'role',
  value: [],
  options: {
    isShowInRow: true,
    query: {
      enabled: false,
      con: 'in',
      cons: [
        { value: 'in', label: '包括' }
      ]
    },
    width: '100%',
    labelWidth: 100,
    isLabelWidth: false,
    required: false,
    disabled: false,
    option: []
  },
  key: ''
}

const ELSE_ITEMS = [ORGANIZATION_METADATA, USER_METADATA, ROLE_METADATA]

export { BASE_ITEMS, SENIOR_ITEMS, LAYOUT_ITEMS, ELSE_ITEMS }
