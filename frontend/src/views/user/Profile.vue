<template>
  <div>
    <Navbar />
    <main class="container my-4">
      <h2 class="mb-4">个人中心</h2>
      <div v-if="loading" class="text-center py-5">
        <div class="spinner-border" role="status">
          <span class="visually-hidden">加载中...</span>
        </div>
      </div>
      <template v-else-if="user">
        <div class="row">
          <div class="col-md-4">
            <div class="card">
              <div class="card-body text-center">
                <img :src="user.avatar || 'data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMTIwIiBoZWlnaHQ9IjEyMCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48Y2lyY2xlIGN4PSI2MCIgY3k9IjYwIiByPSI2MCIgZmlsbD0iIzY2N2VlYSIvPjxjaXJjbGUgY3g9IjYwIiBjeT0iNTAiIHI9IjIwIiBmaWxsPSJ3aGl0ZSIvPjxlbGxpcHNlIGN4PSI2MCIgY3k9IjEwNSIgcng9IjM1IiByeT0iMjUiIGZpbGw9IndoaXRlIi8+PC9zdmc+'" 
                     class="rounded-circle mb-3" style="width: 120px; height: 120px; object-fit: cover;">
                <h5 class="card-title">{{ user.nickname }}</h5>
                <p class="text-muted">{{ user.phone }}</p>
              </div>
            </div>
          </div>
          <div class="col-md-8">
            <div class="card">
              <div class="card-body">
                <h5 class="card-title mb-4">编辑信息</h5>
                <div v-if="message" :class="['alert', isSuccess ? 'alert-success' : 'alert-danger']">
                  {{ message }}
                </div>
                <form @submit.prevent="updateProfile">
                  <div class="mb-3">
                    <label class="form-label">昵称</label>
                    <input type="text" v-model="form.nickname" class="form-control">
                  </div>
                  <div class="mb-3">
                    <label class="form-label">新密码（留空则不修改）</label>
                    <input type="password" v-model="form.password" class="form-control">
                  </div>
                  <div v-if="form.password" class="mb-3">
                    <label class="form-label">旧密码</label>
                    <input type="password" v-model="form.oldPassword" class="form-control">
                  </div>
                  <button type="submit" class="btn btn-primary" :disabled="loading">保存</button>
                </form>
              </div>
            </div>
          </div>
        </div>
      </template>
    </main>
    <Footer />
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import Navbar from '@/components/Navbar.vue'
import Footer from '@/components/Footer.vue'
import { userApi } from '@/api/user'

const loading = ref(true)
const user = ref(null)
const message = ref('')
const isSuccess = ref(false)

const form = reactive({
  nickname: '',
  password: '',
  oldPassword: ''
})

onMounted(async () => {
  try {
    const response = await userApi.getCurrentUser()
    if (response.data.code === 200) {
      user.value = response.data.data
      form.nickname = user.value.nickname || ''
    }
  } catch (e) {
    console.error('加载用户信息失败', e)
  } finally {
    loading.value = false
  }
})

const updateProfile = async () => {
  try {
    const response = await userApi.updateProfile(form)
    if (response.data.code === 200) {
      message.value = '更新成功'
      isSuccess.value = true
      user.value = response.data.data
    } else {
      message.value = response.data.message || '更新失败'
      isSuccess.value = false
    }
  } catch (e) {
    message.value = '更新失败'
    isSuccess.value = false
  }
  setTimeout(() => {
    message.value = ''
  }, 3000)
}
</script>
