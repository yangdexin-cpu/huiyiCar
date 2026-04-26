<template>
  <div>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
      <div class="container">
        <router-link class="navbar-brand" to="/">汇易车</router-link>
      </div>
    </nav>
    
    <div class="container mt-5">
      <div class="row justify-content-center">
        <div class="col-md-4">
          <h2 class="text-center mb-4">用户登录</h2>
          <div v-if="errorMessage" class="alert alert-danger">{{ errorMessage }}</div>
          <form @submit.prevent="handleLogin">
            <div class="mb-3">
              <label class="form-label">手机号</label>
              <input type="text" v-model="phone" class="form-control" required>
            </div>
            <div class="mb-3">
              <label class="form-label">密码</label>
              <input type="password" v-model="password" class="form-control" required>
            </div>
            <button type="submit" class="btn btn-primary w-100" :disabled="loading">
              <span v-if="loading" class="spinner-border spinner-border-sm me-2"></span>
              登录
            </button>
          </form>
          <div class="text-center mt-3">
            <router-link to="/user/register">还没有账号？立即注册</router-link>
          </div>
          <div class="text-center mt-2">
            <router-link to="/">返回首页</router-link>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { userApi } from '@/api/user'

const router = useRouter()
const route = useRoute()
const phone = ref('')
const password = ref('')
const loading = ref(false)
const errorMessage = ref('')

const handleLogin = async () => {
  if (!phone.value || !password.value) {
    errorMessage.value = '请填写手机号和密码'
    return
  }
  
  loading.value = true
  errorMessage.value = ''
  
  try {
    const response = await userApi.login(phone.value, password.value)
    if (response.data.code === 200) {
      const redirect = route.query.redirect || '/'
      router.push(redirect)
    } else {
      errorMessage.value = response.data.message || '登录失败'
    }
  } catch (e) {
    errorMessage.value = '登录失败，请检查网络连接'
    console.error('登录失败', e)
  } finally {
    loading.value = false
  }
}
</script>
