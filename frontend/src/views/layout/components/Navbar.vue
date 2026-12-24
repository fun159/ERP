<template>
  <div class="navbar">
    <!--隐藏/显示左侧菜单栏-->
    <hamburger :toggle-click="toggleSideBar" :is-active="sidebar.opened" class="hamburger-container"/>
    <!--面包屑-->
    <div class="right-menu">
      <template v-if="device!=='mobile'">
        <el-tooltip content="全屏" effect="dark" placement="bottom" style="margin-top: 15px;">
          <screenfull class="screenfull right-menu-item"/>
        </el-tooltip>
      </template>
      <div class="line" style="height: 40px;width:1px;background-color:#DDDDDD;margin-top: 3px;margin-right: -24px; "/>
      <el-dropdown class="avatar-container right-menu-item" placement="top-start" trigger="click" style="width: 170px;cursor: pointer;">
        <div class="avatar-wrapper">
          <span>{{ user.realName }}</span>({{ user.userName }})<i class="el-icon-arrow-down" />
        </div>
        <el-dropdown-menu slot="dropdown" style="width: 160px;text-align: center" >
          <span style="display:block;" @click="show = true">
            <el-dropdown-item >
              布局设置
            </el-dropdown-item>
          </span>
          <router-link to="/user/center">
            <el-dropdown-item divided>
              个人中心
            </el-dropdown-item>
          </router-link>
          <span style="display:block;" @click="open">
            <el-dropdown-item divided>
              退出登录
            </el-dropdown-item>
          </span>
        </el-dropdown-menu>
      </el-dropdown>
    </div>
  </div>
</template>

<script>
import { mapGetters } from 'vuex'
import Breadcrumb from '@/components/Breadcrumb'
import Hamburger from '@/components/Hamburger'
import Screenfull from '@/components/Screenfull'

export default {
  components: {
    Breadcrumb,
    Hamburger,
    Screenfull
  },
  data() {
    return {
      dialogVisible: false
    }
  },
  computed: {
    ...mapGetters([
      'sidebar',
      'user',
      'device'
    ]),
    show: {
      get() {
        return this.$store.state.settings.showRightPanel
      },
      set(val) {
        this.$store.dispatch('changeSetting', {
          key: 'showRightPanel',
          value: val
        })
      }
    }
  },
  methods: {
    open() {
      this.$confirm('确定注销并退出系统吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.logout()
      })
    },
    toggleSideBar() {
      this.$store.dispatch('ToggleSideBar')
    },
    logout() {
      this.dialogVisible = false
      this.$store.dispatch('LogOut').then(() => {
        location.reload() // 为了重新实例化vue-router对象 避免bug
      })
    }
  }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
  .navbar {
    height: 50px;
    line-height: 50px;
    border-radius: 0px !important;

    .hamburger-container {
      line-height: 58px;
      height: 50px;
      float: left;
      padding: 0 10px;
    }

    .breadcrumb-container {
      float: left;
    }

    .errLog-container {
      display: inline-block;
      vertical-align: top;
    }

    .right-menu {
      float: right;
      display: flex;
      justify-content: space-between;
      height: 50px;
      width: 220px;

      &:focus {
        outline: none;
      }

      .right-menu-item {
        display: inline-block;
      }
      .icons{
        margin-right: -10px;
        width: 231px;
        height: 40px;
        display: inline-block;
        border: 1px solid red;
      }

      .screenfull {
        height: 20px;
      }

      .international {
        vertical-align: top;
      }

      .theme-switch {
        vertical-align: 15px;
      }

      .avatar-container {
        height: 50px;

        .avatar-wrapper {
          height: 100%;
          width: 100%;
          text-align: center;
          font-size: 15px;
          color: #1F7AF9;

          .user-avatar {
            cursor: pointer;
            width: 40px;
            height: 40px;
            border-radius: 10px;
          }

          .el-icon-caret-bottom {
            cursor: pointer;
            text-align: center;
            width:  20px;
            height: 20px;
            line-height: 10px;
            /*border: 1px solid red;*/
          }
        }
      }
    }
  }
</style>
