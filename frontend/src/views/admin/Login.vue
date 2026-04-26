<template>
  <div>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
      <div class="container">
        <span class="navbar-brand">汇易车 - 管理后台</span>
      </div>
    </nav>
    
    <div class="container mt-5">
      <div class="row justify-content-center">
        <div class="col-md-4">
          <h2 class="text-center mb-4">管理员登录</h2>
          <div v-if="errorMessage" class="alert alert-danger">{{ errorMessage }}</div>
          <form @submit.prevent="handleLogin">
            <div class="mb-3">
              <label class="form-label">用户名</label>
              <input type="text" v-model="username" class="form-control" required>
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
            <router-link to="/">返回用户端</router-link>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const username = ref('')
const password = ref('')
const loading = ref(false)
const errorMessage = ref('')

const handleLogin = async () => {
  if (!username.value || !password.value) {
    errorMessage.value = '请填写用户名和密码'
    return
  }
  
  loading.value = true
  errorMessage.value = ''
  
  try {
    const form = new URLSearchParams()
    form.append('username', username.value)
    form.append('password', password.value)
    
    const response = await fetch('/api/admin/login', {
      method: 'POST',
      credentials: 'include',
      body: form
    })
    
    const data = await response.json()
    if (data.code === 200) {
      router.push('/admin/car/list')
    } else {
      errorMessage.value = data.message || '登录失败'
    }
  } catch (e) {
    errorMessage.value = '登录失败，请检查网络连接'
    console.error('登录失败', e)
  } finally {
    loading.value = false
  }
}
</script>
