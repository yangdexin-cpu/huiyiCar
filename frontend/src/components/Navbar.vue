<template>
  <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
      <router-link class="navbar-brand" to="/">汇易车</router-link>
      <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
        <span class="navbar-toggler-icon"></span>
      </button>
      <div class="collapse navbar-collapse" id="navbarNav">
        <ul class="navbar-nav me-auto">
          <li class="nav-item">
            <router-link class="nav-link" :class="{ active: $route.name === 'Home' }" to="/">首页</router-link>
          </li>
          <li class="nav-item">
            <router-link class="nav-link" :class="{ active: $route.name === 'Cars' }" to="/cars">车辆列表</router-link>
          </li>
          <li class="nav-item">
            <router-link class="nav-link" :class="{ active: $route.name === 'About' }" to="/about">关于我们</router-link>
          </li>
        </ul>
        <ul class="navbar-nav" v-if="currentUser">
          <li class="nav-item">
            <router-link class="nav-link" :class="{ active: $route.name === 'UserProfile' }" to="/user/profile">个人中心</router-link>
          </li>
          <li class="nav-item">
            <router-link class="nav-link" :class="{ active: $route.name === 'UserFavorites' }" to="/user/favorites">我的收藏</router-link>
          </li>
          <li class="nav-item">
            <router-link class="nav-link" :class="{ active: $route.name === 'UserHistory' }" to="/user/history">浏览历史</router-link>
          </li>
          <li class="nav-item">
            <router-link class="nav-link" :class="{ active: $route.name === 'UserCompare' }" to="/user/compare">车辆对比</router-link>
          </li>
          <li class="nav-item">
            <a class="nav-link" href="#" @click.prevent="logout">退出</a>
          </li>
        </ul>
        <ul class="navbar-nav" v-else>
          <li class="nav-item">
            <router-link class="nav-link" :class="{ active: $route.name === 'UserLogin' }" to="/user/login">登录</router-link>
          </li>
          <li class="nav-item">
            <router-link class="nav-link" :class="{ active: $route.name === 'UserRegister' }" to="/user/register">注册</router-link>
          </li>
        </ul>
      </div>
    </div>
  </nav>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { userApi } from '@/api/user'

const router = useRouter()
const currentUser = ref(null)

onMounted(async () => {
  try {
    const response = await userApi.getCurrentUser()
    if (response.data.code === 200) {
      currentUser.value = response.data.data
    }
  } catch (e) {
    console.log('未登录')
  }
})

const logout = async () => {
  try {
    await userApi.logout()
    currentUser.value = null
    router.push('/')
  } catch (e) {
    console.error('退出失败', e)
  }
}
</script>
