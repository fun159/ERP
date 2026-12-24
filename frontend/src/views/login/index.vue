<template>
  <div class="login">
    <div class="box-main" style="background-color: #fff;">
      <el-form v-show="!register" ref="loginForm" :model="loginForm" :rules="loginRules" style="text-align: center;">
        <h3 class="title">新艺后台管理系统</h3>
        <el-form-item prop="userName" style="width: 70%;margin:20px auto">
          <el-input v-model="loginForm.userName" style="width: 100%;" type="text" auto-complete="off" placeholder="账号" @keyup.enter.native="handleLogin"/>
        </el-form-item>
        <el-form-item prop="password" style="width: 70%;margin:20px auto">
          <el-input v-model="loginForm.password" style="width: 100%;" type="password" auto-complete="off" placeholder="密码" @keyup.enter.native="handleLogin"/>
        </el-form-item>
        <!--<div class="verification">-->
        <div class="code">
          <el-form-item prop="code">
            <el-input v-model="loginForm.code" style="margin-top: 30px;" auto-complete="off" type="text" placeholder="验证码" @keyup.enter.native="handleLogin"/>
          </el-form-item>
          <img v-if="codeUrl" :src="codeUrl" title="点击刷新" alt="点击刷新" @click="getCode" >
        </div>
        <el-button :loading="loading" style="width: 70%" size="medium" type="primary" @click="handleLogin">
          <span v-if="!loading">登 录</span>
          <span v-else>登 录 中...</span>
        </el-button>
      </el-form>
    </div>
    <!-----------------------------------注册-------------------------------------------->
    <el-form
      v-show="register"
      ref="pullRegister"
      :model="pullRegister"
      :rules="regRules"
      style="width: 565px;text-align:center;min-height:88%;margin:-60px auto 0 auto;clear: both;"
      label-position="left"
      label-width="0px"
      class="login-form">
      <h3 class="title">新艺后台管理系统</h3>
      <el-form-item prop="phone" style="width: 379px;height: 40px;margin: auto;">
        <el-input v-model="pullRegister.phone" :autofocus="true" type="text" auto-complete="off" placeholder="请输入手机号码">
          <svg-icon
            slot="prefix"
            icon-class="phoneres"
            class="el-input__icon "
            style="height: 39px;width: 13px;margin-left: 2px;"/>
        </el-input>
      </el-form-item>

      <!--<div class="verification" style="margin-top: 20px;">-->
      <el-form-item prop="smsCode" style="width: 379px;height: 40px;margin:20px auto">
        <el-input v-model="pullRegister.smsCode" type="text" placeholder="验证码" auto-complete="new-password" >
          <svg-icon
            slot="prefix"
            icon-class="password"
            class="el-input__icon"
            style="height: 39px;width: 13px;margin-left: 2px;"/>
          <el-button
            slot="append"
            @click="sendMsg">
            {{ btnName }}
          </el-button>
        </el-input>
      </el-form-item>
      <!--</div>-->
      <el-form-item prop="registerPassword" style="width: 379px;height: 40px;margin:20px auto" >
        <el-input
          v-model="pullRegister.registerPassword"
          type="password"
          auto-complete="new-password"
          placeholder="请输入密码">
          <svg-icon
            slot="prefix"
            icon-class="password"
            class="el-input__icon"
            style="height: 39px;width: 13px;margin-left: 2px;"/>
        </el-input>
      </el-form-item>

      <el-form-item prop="delegate" style="width: 379px;height: 40px;margin:20px auto">
        <el-input
          v-model="pullRegister.delegate"
          type="delegate"
          auto-complete="off"
          placeholder="请输入联系人姓名">
          <svg-icon
            slot="prefix"
            icon-class="password"
            class="el-input__icon"
            style="height: 39px;width: 13px;margin-left: 2px;"/>
        </el-input>
      </el-form-item>

      <el-form-item prop="name" style="width: 379px;height: 40px;margin:20px auto">
        <el-input
          v-model="pullRegister.name"
          auto-complete="off"
          placeholder="请输入公司/店铺名称">
          <svg-icon
            slot="prefix"
            icon-class="password"
            class="el-input__icon"
            style="height: 39px;width: 13px;margin-left: 2px;"/>
        </el-input>
      </el-form-item>

      <el-form-item prop="selectedOptions" style="width: 379px;height: 40px;margin:20px auto">
        <el-cascader
          :options="options"
          v-model="pullRegister.selectedOptions"
          style="width: 379px"
          placeholder="请选择地址"
          size="large"
          clearable
          @change="handleChange"/>
      </el-form-item>
      <el-form-item prop="addressDetail" style="width: 379px;height: 40px;margin:20px auto 0 auto">
        <el-input
          v-model="pullRegister.addressDetail"
          type="addressDetail"
          auto-complete="off"
          placeholder="请输入详细地址">
          <svg-icon
            slot="prefix"
            icon-class="address"
            class="el-input__icon"
            style="height: 39px;width: 13px;margin-left: 2px;"/>
        </el-input>
      </el-form-item>

      <el-form-item style="width:100%; margin-top: 17px;">
        <el-button
          :loading="loading"
          size="medium"
          type="primary"
          style="width:333px;height: 42px;background-color: #1F7AF9;"
          @click="pullReg">
          <span v-if="!loading">注册</span>
          <span v-else>注 册 中...</span>
        </el-button>
      </el-form-item>
      <p class="login-tip" @click="gotoLogin">已有账号&nbsp;&nbsp; <span style="color: #1F7AF9;font-weight:500;">登录</span></p>
    </el-form>
    <div v-show="!register" class="tip">请使用谷歌/firefox/safari浏览器访问</div>
    <div class="weiyiresrve">© 2019 weiyisoft.cn All Rights Reserved.</div>
  </div>
</template>

<script>
import Cookies from 'js-cookie'
import { CodeToText } from 'element-china-area-data'
import { regionDataPlus } from 'element-china-area-data'
import { getCodeImg } from '@/api/login'
import { getCodeSms } from '@/api/sms/sendSms'
import { pullRegister } from '@/api/register/register'
import globalRules from '@/utils/rules'

export default {
  name: 'Login',
  data() {
    return {
      time: 60,
      isDisabled: false,
      btnName: '获取验证码',
      codeUrl: '',
      register: false,
      options: regionDataPlus,

      loginForm: {
        userName: '',
        password: '',
        code: '',
        uuid: ''
      },
      pullRegister: {
        selectedOptions: [],
        phone: '',
        smsCode: '',
        registerPassword: '',
        delegate: '',
        name: '',
        addressDetail: '',
        mobile: '',
        tenantReg: '',
        provinceName: '',
        cityName: '',
        countyName: ''
      },
      loginRules: {
        userName: [{ required: true, trigger: 'blur', message: '用户名不能为空' }],
        password: [{ required: true, trigger: 'blur', message: '密码不能为空' }],
        code: [{ required: true, trigger: 'blur', message: '验证码不能为空' }]
      },
      regRules: {
        phone: [{ required: true, trigger: 'blur', message: '手机号不能为空' }],
        registerPassword: globalRules.passwordStrong,
        delegate: [{ required: true, trigger: 'blur', message: '联系人名称不能为空' }],
        smsCode: [{ required: true, trigger: 'blur', message: '验证码不能为空' }],
        selectedOptions: [{ type: 'array', trigger: 'change', validator: (rule, value, callback) => {
          if (!value || !value.length) {
            return callback(new Error('请选择地址'))
          }
          if (!value[value.length - 1]) {
            return callback(new Error('请选择地址'))
          }

          return callback()
        } }],
        name: [{ required: true, trigger: 'blur', message: '公司名称不能为空' }],
        addressDetail: [{ required: true, trigger: 'blur', message: '详细地址不能为空' }]
      },
      loading: false,
      redirect: undefined
    }
  },
  watch: {
    $route: {
      handler: function(route) {
        this.redirect = route.query && route.query.redirect
      },
      immediate: true
    }
  },
  created() {
    this.getCookie()
    this.getCode()
  },
  methods: {
    getCode() {
      getCodeImg().then(res => {
        this.codeUrl = res.img
        this.loginForm.uuid = res.uuid
      })
    },
    sendMsg() {
      if (!this.pullRegister.phone) {
        this.$notify({
          title: '请先填写手机号',
          type: 'error',
          duration: 2500
        })
        return
      }
      getCodeSms(this.pullRegister.phone, 'tenantReg').then(res => {
        this.isDisabled = true
        const interval = window.setInterval(() => {
          this.btnName = this.time-- + '秒'
          if (this.time < 0) {
            this.btnName = '重新发送'
            this.time = 60
            this.isDisabled = false
            window.clearInterval(interval)
          }
        }, 1000)
      })
    },
    getCookie() {
      const userName = Cookies.get('userName')
      let password = Cookies.get('password')
      password = password === undefined ? this.loginForm.password : password
      this.loginForm = {
        userName: userName === undefined ? this.loginForm.userName : userName,
        password: password
      }
    },
    pullReg() {
      this.$refs.pullRegister.validate(valid => {
        if (!valid) {
          console.log('error submit!!')
          return false
        }
        pullRegister(
          this.pullRegister.phone,
          this.pullRegister.smsCode,
          this.pullRegister.registerPassword,
          this.pullRegister.delegate,
          this.pullRegister.name,
          this.pullRegister.addressDetail,
          this.pullRegister.provinceName,
          this.pullRegister.cityName,
          this.pullRegister.countyName
        ).then(res => {
          this.$alert('账号正在审核', '注册成功', {
            confirmButtonText: '确定',
            callback: action => {
              this.register = false
            }
          })
        })
      })
    },
    handleLogin() {
      this.$refs.loginForm.validate(valid => {
        const user = this.loginForm
        if (valid) {
          this.loading = true
          this.$store.dispatch('Login', user).then(() => {
            this.loading = false
            this.$router.push({ path: '/' })
            // this.$router.push({ path: this.redirect || '/' })
          }).catch(err => {
            this.loading = false
            this.getCode()
          })
        } else {
          console.log('error submit!!')
          return false
        }
      })
    },
    handleChange(value) {
      this.pullRegister.selectedOptions = value
      this.pullRegister.provinceName = CodeToText[value[0]]
      this.pullRegister.cityName = CodeToText[value[1]]
      this.pullRegister.countyName = CodeToText[value[2]]
    },
    gotoRegister() {
      this.$refs.loginForm.clearValidate()
      this.register = true
    },
    gotoLogin() {
      this.$refs.pullRegister.clearValidate()
      this.register = false
    }
  }
}
</script>

<style rel="stylesheet/scss" lang="scss">
  .login {
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    text-align: center;
    height: 100%;
    overflow: hidden;
    background: url('../../assets/login/login_bg@2x.png') no-repeat center;
    background-size: 100% 100%;
    .box-main {
      text-align: center;
      padding: 20px 20px 0 20px;
      width: 40%;
      height: 400px;
      max-width: 512px;
      min-width: 350px;
      .code {
        width: 70%;
        margin: auto;
        margin-top: -20px;
        display: flex;
        justify-content: space-between;
        align-items: center;
      }
      .title {
        color: #1F7AF9;
        font-size: 26px;
      }
    }
  }
  .tip {
    margin-top:50px;
    color: #CDE2FF;
    font-size: 21px;
  }
  .weiyiresrve {
    margin-top: 19px;
    font-size: 15px;
    color: #004F88;
  }
</style>
