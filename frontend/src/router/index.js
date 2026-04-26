import { createRouter, createWebHistory } from 'vue-router'
import { userApi } from '@/api/user'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('@/views/Home.vue'),
    meta: { title: '首页' }
  },
  {
    path: '/cars',
    name: 'Cars',
    component: () => import('@/views/Cars.vue'),
    meta: { title: '车辆列表' }
  },
  {
    path: '/car/:id',
    name: 'CarDetail',
    component: () => import('@/views/CarDetail.vue'),
    meta: { title: '车辆详情' }
  },
  {
    path: '/brands',
    name: 'Brands',
    component: () => import('@/views/Brands.vue'),
    meta: { title: '品牌列表' }
  },
  {
    path: '/brand/:id',
    name: 'BrandCars',
    component: () => import('@/views/BrandCars.vue'),
    meta: { title: '品牌车辆' }
  },
  {
    path: '/series/:id',
    name: 'SeriesCars',
    component: () => import('@/views/SeriesCars.vue'),
    meta: { title: '系列车辆' }
  },
  {
    path: '/about',
    name: 'About',
    component: () => import('@/views/About.vue'),
    meta: { title: '关于我们' }
  },
  {
    path: '/user/login',
    name: 'UserLogin',
    component: () => import('@/views/user/Login.vue'),
    meta: { title: '用户登录', guest: true }
  },
  {
    path: '/user/register',
    name: 'UserRegister',
    component: () => import('@/views/user/Register.vue'),
    meta: { title: '用户注册', guest: true }
  },
  {
    path: '/user/profile',
    name: 'UserProfile',
    component: () => import('@/views/user/Profile.vue'),
    meta: { title: '个人中心', requiresAuth: true }
  },
  {
    path: '/user/favorites',
    name: 'UserFavorites',
    component: () => import('@/views/user/Favorites.vue'),
    meta: { title: '我的收藏', requiresAuth: true }
  },
  {
    path: '/user/history',
    name: 'UserHistory',
    component: () => import('@/views/user/History.vue'),
    meta: { title: '浏览历史' }
  },
  {
    path: '/user/compare',
    name: 'UserCompare',
    component: () => import('@/views/user/Compare.vue'),
    meta: { title: '车辆对比' }
  },
  {
    path: '/admin/login',
    name: 'AdminLogin',
    component: () => import('@/views/admin/Login.vue'),
    meta: { title: '管理员登录', guest: true }
  },
  {
    path: '/admin',
    name: 'AdminIndex',
    component: () => import('@/views/admin/Index.vue'),
    meta: { title: '管理后台', requiresAdmin: true },
    redirect: '/admin/car/list',
    children: [
      {
        path: 'car/list',
        name: 'AdminCarList',
        component: () => import('@/views/admin/car/List.vue'),
        meta: { title: '车辆管理', requiresAdmin: true }
      },
      {
        path: 'car/add',
        name: 'AdminCarAdd',
        component: () => import('@/views/admin/car/Add.vue'),
        meta: { title: '添加车辆', requiresAdmin: true }
      },
      {
        path: 'car/edit/:id',
        name: 'AdminCarEdit',
        component: () => import('@/views/admin/car/Edit.vue'),
        meta: { title: '编辑车辆', requiresAdmin: true }
      },
      {
        path: 'brand/list',
        name: 'AdminBrandList',
        component: () => import('@/views/admin/brand/List.vue'),
        meta: { title: '品牌管理', requiresAdmin: true }
      },
      {
        path: 'brand/add',
        name: 'AdminBrandAdd',
        component: () => import('@/views/admin/brand/Add.vue'),
        meta: { title: '添加品牌', requiresAdmin: true }
      },
      {
        path: 'brand/edit/:id',
        name: 'AdminBrandEdit',
        component: () => import('@/views/admin/brand/Edit.vue'),
        meta: { title: '编辑品牌', requiresAdmin: true }
      },
      {
        path: 'series/list',
        name: 'AdminSeriesList',
        component: () => import('@/views/admin/series/List.vue'),
        meta: { title: '系列管理', requiresAdmin: true }
      },
      {
        path: 'series/add',
        name: 'AdminSeriesAdd',
        component: () => import('@/views/admin/series/Add.vue'),
        meta: { title: '添加系列', requiresAdmin: true }
      },
      {
        path: 'series/edit/:id',
        name: 'AdminSeriesEdit',
        component: () => import('@/views/admin/series/Edit.vue'),
        meta: { title: '编辑系列', requiresAdmin: true }
      },
      {
        path: 'user/list',
        name: 'AdminUserList',
        component: () => import('@/views/admin/user/List.vue'),
        meta: { title: '用户管理', requiresAdmin: true }
      },
      {
        path: 'admin/list',
        name: 'AdminAdminList',
        component: () => import('@/views/admin/admin/List.vue'),
        meta: { title: '管理员管理', requiresAdmin: true }
      },
      {
        path: 'admin/add',
        name: 'AdminAdminAdd',
        component: () => import('@/views/admin/admin/Add.vue'),
        meta: { title: '添加管理员', requiresAdmin: true }
      },
      {
        path: 'admin/edit/:id',
        name: 'AdminAdminEdit',
        component: () => import('@/views/admin/admin/Edit.vue'),
        meta: { title: '编辑管理员', requiresAdmin: true }
      },
      {
        path: 'dictionary/list',
        name: 'AdminDictionaryList',
        component: () => import('@/views/admin/dictionary/List.vue'),
        meta: { title: '数据字典', requiresAdmin: true }
      },
      {
        path: 'dictionary/add',
        name: 'AdminDictionaryAdd',
        component: () => import('@/views/admin/dictionary/Add.vue'),
        meta: { title: '添加字典', requiresAdmin: true }
      },
      {
        path: 'dictionary/edit/:id',
        name: 'AdminDictionaryEdit',
        component: () => import('@/views/admin/dictionary/Edit.vue'),
        meta: { title: '编辑字典', requiresAdmin: true }
      },
      {
        path: 'favorite/list',
        name: 'AdminFavoriteList',
        component: () => import('@/views/admin/favorite/List.vue'),
        meta: { title: '收藏管理', requiresAdmin: true }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach(async (to, from, next) => {
  document.title = to.meta.title ? `${to.meta.title} - 汇易车` : '汇易车'
  
  const requiresAuth = to.matched.some(record => record.meta.requiresAuth)
  const requiresAdmin = to.matched.some(record => record.meta.requiresAdmin)
  
  if (requiresAuth) {
    try {
      const response = await userApi.getCurrentUser()
      if (response.data.code !== 200) {
        next('/user/login')
        return
      }
    } catch {
      next('/user/login')
      return
    }
  }
  
  if (requiresAdmin) {
    try {
      const response = await fetch('/api/admin/current', { credentials: 'include' })
      const data = await response.json()
      if (data.code !== 200) {
        next('/admin/login')
        return
      }
    } catch {
      next('/admin/login')
      return
    }
  }
  
  next()
})

export default router
