<template>
  <div id="app">
    <router-view v-if="isRouterAlive"/>
    <audio ref="audio" controls="controls" hidden src="https://myshop-mall.oss-cn-shenzhen.aliyuncs.com/mall/20200731/1556368521e485.mp3"/>
  </div>
</template>

<script>
export default {
  name: 'App',
  provide() {
    return {
      reload: this.reload
    }
  },
  data() {
    return {
      isRouterAlive: true,
      show2: true
    }
  },
  created() {
    // 注册监听WS事件
    window.addEventListener('onmessageWS', (e) => {
      const data = e && e.detail.data
      console.log('接收到的消息》》》', data)
      const dataJson = JSON.parse(data)
      console.log(dataJson)
      const that = this
      this.$notify({
        title: '您有一条新的待办，请点击前往',
        type: 'success',
        onClick: function() {
          that.$router.push('/' + `${dataJson.url}` + '&isReadOnly=true')
          this.close()
        },
        duration: 0
      })
      this.$nextTick(() => {
        this.$refs.audio.currentTime = 0 // 从头开始播放提示音
        this.$refs.audio.play()
      })
      console.log(this.$refs)
    })
  },
  methods: {
    reload() {
      this.isRouterAlive = false
      this.$nextTick(function() {
        this.isRouterAlive = true
      })
    },
    closeNotify() {

    }
  }
}
</script>

<style>
  @import './styles/editor-font.css';
  .orderName {
    white-space:nowrap;
    text-overflow:ellipsis;
    overflow: hidden;
  }
  .transition-box {
    float: right;
    margin-bottom: 10px;
    width: 200px;
    height: 100px;
    border-radius: 4px;
    background-color: #409EFF;
    text-align: center;
    color: #fff;
    padding: 40px 20px;
    box-sizing: border-box;
    margin-right: 20px;
    z-index:99;
  }
</style>
