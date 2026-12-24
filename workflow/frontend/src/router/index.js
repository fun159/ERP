import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {
    path: '/form/create',
    name: '新建表单',
    component: () => import('../views/form/create.vue')
  },
  {
    path: '/form/edit/:id',
    name: '编辑表单',
    component: () => import('../views/form/edit.vue')
  },
  {
    path: '/form/query/:id',
    name: '查询表单',
    component: () => import('../views/form/query.vue')
  },
  {
    path: '/workflow/create',
    name: '新建流程',
    component: () => import('../views/workflow/create.vue')
  },
  {
    path: '/workflow/edit',
    name: '编辑流程',
    component: () => import('../views/workflow/edit.vue')
  },
  {
    path: '/error',
    name: '错误',
    component: () => import('../views/NoRight.vue')
  }
]

const router = new VueRouter({
  routes
})

export default router
