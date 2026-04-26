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
          <h2 class="text-center mb-4">用户注册</h2>
          <div v-if="errorMessage" class="alert alert-danger">{{ errorMessage }}</div>
          <div v-if="successMessage" class="alert alert-success">{{ successMessage }}</div>
          <form @submit.prevent="handleRegister">
            <div class="mb-3">
              <label class="form-label">手机号</label>
              <input type="text" v-model="phone" class="form-control" required>
            </div>
            <div class="mb-3">
              <label class="form-label">昵称</label>
              <input type="text" v-model="nickname" class="form-control" required>
            </div>
            <div class="mb-3">
              <label class="form-label">密码</label>
              <input type="password" v-model="password" class="form-control" required>
            </div>
            <div class="mb-3">
              <label class="form-label">确认密码</label>
              <input type="password" v-model="confirmPassword" class="form-control" required>
            </div>
            <button type="submit" class="btn btn-primary w-100" :disabled="loading">
              <span v-if="loading" class="spinner-border spinner-border-sm me-2"></span>
              注册
            </button>
          </form>
          <div class="text-center mt-3">
            <router-link to="/user/login">已有账号？立即登录</router-link>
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
import { useRouter } from 'vue-router'
import { userApi } from '@/api/user'

const router = useRouter()
const phone = ref('')
const nickname = ref('')
const password = ref('')
const confirmPassword = ref('')
const loading = ref(false)
const errorMessage = ref('')
const successMessage = ref('')

const handleRegister = async () => {
  if (!phone.value || !nickname.value || !password.value) {
    errorMessage.value = '请填写所有必填项'
    return
  }
  
  if (password.value !== confirmPassword.value) {
    errorMessage.value = '两次输入的密码不一致'
    return
  }
  
  loading.value = true
  errorMessage.value = ''
  successMessage.value = ''
  
  try {
    const response = await userApi.register(phone.value, password.value, nickname.value)
    if (response.data.code === 200) {
      successMessage.value = '注册成功，即将跳转到登录页...'
      setTimeout(() => {
        router.push('/user/login')
      }, 1500)
    } else {
      errorMessage.value = response.data.message || '注册失败'
    }
  } catch (e) {
    errorMessage.value = '注册失败，请检查网络连接'
    console.error('注册失败', e)
  } finally {
    loading.value = false
  }
}
</script>
