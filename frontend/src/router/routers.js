import Vue from 'vue'
import Router from 'vue-router'

Vue.use(Router)

/* Layout */
import Layout from '../views/layout/Layout'

/**
* hidden: true                   if `hidden:true` will not show in the sidebar(default is false)
* alwaysShow: true               if set true, will always show the root menu, whatever its child routes length
*                                if not set alwaysShow, only more than one route under the children
*                                it will becomes nested mode, otherwise not show the root menu
* redirect: noredirect           if `redirect:noredirect` will no redirect in the breadcrumb
* name:'router-name'             the name is used by <keep-alive> (must set!!!)
* meta : {
    title: 'title'               the name show in submenu and breadcrumb (recommend set)
    icon: 'svg-name'             the icon show in the sidebar,
  }
**/

export const constantRouterMap = [
  { path: '/login',
    meta: { title: '登录', noCache: true },
    component: () => import('@/views/login/index'),
    hidden: true
  },
  {
    path: '/404',
    component: () => import('@/views/errorPage/404'),
    hidden: true
  },
  {
    path: '/401',
    component: () => import('@/views/errorPage/401'),
    hidden: true
  },
  {
    path: '/purchasePrint',
    component: () => import('@/views/print/purchasePrint/index'),
    hidden: true
  },
  {
    path: '/salesPrint',
    component: () => import('@/views/print/salesPrint/index'),
    hidden: true
  },
  {
    path: '/receiptPrint',
    component: () => import('@/views/print/receiptPrint/index'),
    hidden: true
  },
  {
    path: '/pickingPrint',
    component: () => import('@/views/print/pickingPrint/index'),
    hidden: true
  },
  {
    path: '/printBarCode',
    component: () => import('@/views/wms/spu/printBarCode'),
    hidden: true
  },
  // {
  //   path: '/capitalAccountLog',
  //   component: () => import('@/views/maindata/capitalAccountLog'),
  //   redirect: 'noredirect',
  //   hidden: true
  // },
  {
    path: '/redirect',
    component: Layout,
    hidden: true,
    children: [
      {
        path: '/redirect/:path*',
        component: () => import('@/views/redirect/index')
      }
    ]
  },
  {
    path: '/',
    component: Layout,
    redirect: 'dashboard',
    hidden: true,
    children: [
      {
        path: 'dashboard',
        component: () => import('@/views/dashboard/index'),
        name: '首页',
        meta: { title: '首页', icon: 'index', noCache: true, affix: true }
      }
    ]
  },
  {
    path: '/user',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'center',
        component: () => import('@/views/system/user/center'),
        name: '个人中心',
        meta: { title: '个人中心', icon: 'user' }
      }
    ]
  },
  {
    path: '/capitalAccountLog',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'index',
        component: () => import('@/views/maindata//capitalAccountLog/index'),
        name: '变更记录',
        meta: { title: '变更记录', icon: 'user' }
      }
    ]
  },
  {
    path: '/spu',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'addSpu',
        component: () => import('@/views/wms/spu/addSpu'),
        name: '商品详情',
        meta: { title: '商品详情', icon: 'user' }
      }
    ]
  },
  {
    path: '/productConfig',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'detail',
        component: () => import('@/views/wms/productConfig/detail'),
        name: '配方详情',
        meta: { title: '配方详情', icon: 'user' }
      }
    ]
  },
  {
    path: '/stockpileLog',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'index',
        component: () => import('@/views/wms//stockpileLog/index'),
        name: '库存记录',
        meta: { title: '库存记录', icon: 'user' }
      }
    ]
  },
  {
    path: '/contract',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'addContract',
        component: () => import('@/views/contract/contract/addContract'),
        name: '合同详情',
        meta: { title: '合同详情', icon: 'user' }
      }
    ]
  },
  {
    path: '/productPlan',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'addProductPlan',
        component: () => import('@/views/wms/productPlan/addProductPlan'),
        name: '生产详情',
        meta: { title: '生产详情', icon: 'user' }
      }
    ]
  },
  {
    path: '/wf',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'formDefInfo',
        component: () => import('@/views/wf/formDef/info'),
        name: '表单定义',
        meta: { title: '表单定义', icon: 'user' }
      }
    ]
  },
  {
    path: '/receivable',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'details',
        component: () => import('@/views/wms/receivable/details'),
        name: '应收详情',
        meta: { title: '应收详情', icon: 'user' }
      }
    ]
  },
  {
    path: '/copeWith',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'details',
        component: () => import('@/views/wms/copeWith/details'),
        name: '应付详情',
        meta: { title: '应付详情', icon: 'user' }
      }
    ]
  },
  {
    path: '/formData',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'list/:formDefId',
        component: () => import('@/views/wf/formData/index'),
        name: '表单数据',
        meta: { title: '表单数据', icon: 'user' }
      }
    ]
  },
  {
    path: '/salesOrderSelf',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'salesOrderInfo',
        component: () => import('@/views/wms/salesOrder/info'),
        name: '销售详情',
        meta: { title: '销售详情', icon: 'user' }
      }
    ]
  },
  {
    path: '/purchaseOrderSelf',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'purchaseOrderInfo',
        component: () => import('@/views/wms/purchaseOrder/info'),
        name: '采购详情',
        meta: { title: '采购详情', icon: 'user' }
      }
    ]
  },
  {
    path: '/contractRent',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'info',
        component: () => import('@/views/contract/contractRent/info'),
        name: '租金管理详情',
        meta: { title: '租金管理详情', icon: 'user' }
      }
    ]
  },
  {
    path: '/allocation',
    component: Layout,
    hidden: true,
    redirect: 'noredirect',
    children: [
      {
        path: 'info',
        component: () => import('@/views/wms/allocation/info'),
        name: '调拨详情',
        meta: { title: '调拨详情', icon: 'user' }
      }
    ]
  }
]

export default new Router({
  mode: 'history',
  scrollBehavior: () => ({ y: 0 }),
  routes: constantRouterMap
})
