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
      todoNotification: null,
      todoCount: 0
    }
  },
  created() {
    window.addEventListener('onmessageWS', this.notifyTodo)
  },
  beforeDestroy() {
    window.removeEventListener('onmessageWS', this.notifyTodo)
    if (this.todoNotification) this.todoNotification.close()
  },
  methods: {
    notifyTodo(event) {
      let todo
      try {
        todo = JSON.parse(event.detail.data)
      } catch (error) {
        return
      }
      if (!todo || !todo.url) return

      const count = this.todoCount + 1
      if (this.todoNotification) this.todoNotification.close()
      this.todoCount = count
      const notification = this.$notify({
        title: count === 1 ? '您有一条新的待办，点击查看' : `您有 ${count} 条新的待办，点击查看`,
        type: 'success',
        duration: 4000,
        onClick: () => {
          const route = count === 1 ? '/' + todo.url + '&isReadOnly=true' : '/'
          this.$router.push(route).catch(() => {})
          notification.close()
        },
        onClose: () => {
          if (this.todoNotification === notification) {
            this.todoNotification = null
            this.todoCount = 0
          }
        }
      })
      this.todoNotification = notification
      this.$nextTick(() => {
        const playback = this.$refs.audio.play()
        if (playback) playback.catch(() => {})
      })
    },
    reload() {
      this.isRouterAlive = false
      this.$nextTick(function() {
        this.isRouterAlive = true
      })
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
