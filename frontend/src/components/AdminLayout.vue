<template>
  <div class="d-flex">
    <div class="sidebar p-3 text-white" style="width: 250px;">
      <h4 class="mb-4">管理后台</h4>
      <ul class="nav flex-column">
        <li class="nav-item">
          <span class="text-uppercase text-muted small">车辆管理</span>
        </li>
        <li class="nav-item">
          <router-link class="nav-link" to="/admin/car/list">
            <i class="bi bi-car-front me-2"></i>车辆管理
          </router-link>
        </li>
        <li class="nav-item">
          <router-link class="nav-link" to="/admin/brand/list">
            <i class="bi bi-tags me-2"></i>品牌管理
          </router-link>
        </li>
        <li class="nav-item">
          <router-link class="nav-link" to="/admin/series/list">
            <i class="bi bi-list-ul me-2"></i>系列管理
          </router-link>
        </li>
        <li class="nav-item mt-3">
          <span class="text-uppercase text-muted small">用户管理</span>
        </li>
        <li class="nav-item">
          <router-link class="nav-link" to="/admin/user/list">
            <i class="bi bi-people me-2"></i>用户管理
          </router-link>
        </li>
        <li class="nav-item">
          <router-link class="nav-link" to="/admin/admin/list">
            <i class="bi bi-person-badge me-2"></i>管理员管理
          </router-link>
        </li>
        <li class="nav-item mt-3">
          <span class="text-uppercase text-muted small">系统管理</span>
        </li>
        <li class="nav-item">
          <router-link class="nav-link" to="/admin/dictionary/list">
            <i class="bi bi-book me-2"></i>数据字典
          </router-link>
        </li>
        <li class="nav-item">
          <router-link class="nav-link" to="/admin/favorite/list">
            <i class="bi bi-heart me-2"></i>收藏管理
          </router-link>
        </li>
      </ul>
      <hr>
      <button class="btn btn-outline-light w-100" @click="logout">
        <i class="bi bi-box-arrow-left me-2"></i>退出登录
      </button>
    </div>
    
    <div class="flex-grow-1 p-4 bg-light" style="min-height: 100vh;">
      <slot />
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'

const router = useRouter()

const logout = async () => {
  try {
    await fetch('/api/admin/logout', { credentials: 'include' })
    router.push('/admin/login')
  } catch (e) {
    console.error('退出失败', e)
    router.push('/admin/login')
  }
}
</script>
