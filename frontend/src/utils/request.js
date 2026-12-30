import axios from 'axios'
import router from '@/router/routers'
import { Notification, MessageBox } from 'element-ui'
import store from '../store'
import { getToken } from '@/utils/auth'
import Config from '@/config'
import Secret from '@/utils/secret'

import qs from 'qs'

// 创建axios实例
const service = axios.create({
  baseURL: process.env.BASE_API, // api 的 base_url
  timeout: Config.timeout // 请求超时时间

  // transformRequest: [function(data) {
  //   return qs.stringify(data)
  // }]

})

// request拦截器
service.interceptors.request.use(
  config => {
    // 调用时间
    const callTimestamp = new Date().getTime()
    config.headers['callTimestamp'] = callTimestamp
    // 来源
    const callSource = Config.clientInfo.callSource
    config.headers['callSource'] = callSource

    const contentType = config.headers['Content-Type'] || ''
    const isForm = ['post', 'put'].includes(config.method.toLowerCase()) &&
      !contentType.startsWith('application/json') && !(config.data instanceof FormData)
    const parameters = {}
    const addParameters = values => {
      values.forEach((value, key) => {
        if (!key.includes('[') && !Object.prototype.hasOwnProperty.call(parameters, key)) {
          parameters[key] = value
        }
      })
    }
    const url = new URL(config.url, window.location.origin)
    addParameters(url.searchParams)
    addParameters(new URLSearchParams(qs.stringify(config.params, { arrayFormat: 'brackets', skipNulls: true })))
    if (isForm) {
      config.data = qs.stringify({ ...config.data }, { skipNulls: true })
      config.headers['Content-Type'] = 'application/x-www-form-urlencoded'
      addParameters(new URLSearchParams(config.data))
    } else if (config.data instanceof FormData) {
      config.data.forEach((value, key) => {
        if (typeof value === 'string') parameters[key] = value
      })
    }

    parameters.callTimestamp = callTimestamp
    parameters.callSource = callSource
    const token = getToken()
    if (token) {
      config.headers['token'] = token
      parameters.token = token
    }
    const sign = Secret.getSign(parameters, Config.clientInfo.secret)
    // 签名
    config.headers['sign'] = sign

    return config
  },
  error => {
    // Do something with request error
    return Promise.reject(error)
  }
)

// response 拦截器
service.interceptors.response.use(
  response => {
    const code = response.status
    if (code < 200 || code > 300) {
      Notification.error({
        title: response.message
      })
      return Promise.reject('error')
    } else {
      if (response.config.responseType === 'blob') {
        return response
      }

      if (response.data.code !== 200) {
        // Shiro 未登录时会跳转到 unauth。权限不足也返回业务码 403，应保留当前会话。
        const responseURL = (response.request && response.request.responseURL) || response.config.url || ''
        const redirectedToLogin = response.data.code === 403 && /\/adminapi\/security\/auth\/unauth(?:[?#]|$)/.test(responseURL)
        if (response.data.code === 55005 || redirectedToLogin) {
          MessageBox.confirm(
            '登录状态已过期，您可以继续留在该页面，或者重新登录',
            '系统提示',
            {
              confirmButtonText: '重新登录',
              cancelButtonText: '取消',
              type: 'warning'
            }
          ).then(() => {
            store.dispatch('LogOut').then(() => {
              location.reload() // 为了重新实例化vue-router对象 避免bug
            })
          })
        } else {
          Notification.error({
            title: response.data.msg || '接口请求错误',
            duration: 2500
          })
        }

        return Promise.reject(new Error(response.data.msg || '接口请求错误'))
      } else {
        return response.data.data
      }
    }
  },
  error => {
    let code = 0
    try {
      code = error.response.data.status
    } catch (e) {
      if (error.toString().indexOf('Error: timeout') !== -1) {
        Notification.error({
          title: '网络请求超时',
          duration: 2500
        })
        return Promise.reject(error)
      }
      if (error.toString().indexOf('Error: Network Error') !== -1) {
        Notification.error({
          title: '网络请求错误',
          duration: 2500
        })
        return Promise.reject(new Error('网络请求错误'))
      }
    }
    if (code === 401) {
      MessageBox.confirm(
        '登录状态已过期，您可以继续留在该页面，或者重新登录',
        '系统提示',
        {
          confirmButtonText: '重新登录',
          cancelButtonText: '取消',
          type: 'warning'
        }
      ).then(() => {
        store.dispatch('LogOut').then(() => {
          location.reload() // 为了重新实例化vue-router对象 避免bug
        })
      })
    } else if (code === 403) {
      router.push({ path: '/401' })
    } else {
      const errorMsg = error.response.data.message
      if (errorMsg !== undefined) {
        Notification.error({
          title: errorMsg,
          duration: 2500
        })
      }
    }
    return Promise.reject(error)
  }
)
export default service
