<template>
  <AdminLayout>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>添加管理员</h2>
      <router-link to="/admin/admin/list" class="btn btn-outline-secondary">返回列表</router-link>
    </div>

    <div class="card">
      <div class="card-body">
        <div v-if="message" :class="['alert', isSuccess ? 'alert-success' : 'alert-danger']">
          {{ message }}
        </div>

        <form @submit.prevent="handleSubmit">
          <div class="row">
            <div class="col-md-6 mb-3">
              <label class="form-label">用户名 <span class="text-danger">*</span></label>
              <input type="text" v-model="form.username" class="form-control" required placeholder="请输入登录用户名">
            </div>
            <div class="col-md-6 mb-3">
              <label class="form-label">密码 <span class="text-danger">*</span></label>
              <input type="password" v-model="form.password" class="form-control" required placeholder="请输入密码">
            </div>
          </div>

          <div class="row">
            <div class="col-md-6 mb-3">
              <label class="form-label">姓名 <span class="text-danger">*</span></label>
              <input type="text" v-model="form.name" class="form-control" required placeholder="请输入姓名">
            </div>
            <div class="col-md-6 mb-3">
              <label class="form-label">手机号</label>
              <input type="tel" v-model="form.phone" class="form-control" placeholder="请输入手机号（选填）">
            </div>
          </div>

          <div class="d-flex gap-2">
            <button type="submit" class="btn btn-primary" :disabled="loading">
              <span v-if="loading" class="spinner-border spinner-border-sm me-2"></span>
              保存
            </button>
            <router-link to="/admin/admin/list" class="btn btn-outline-secondary">取消</router-link>
          </div>
        </form>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import AdminLayout from '@/components/AdminLayout.vue'

const router = useRouter()
const loading = ref(false)
const message = ref('')
const isSuccess = ref(false)

const form = reactive({
  username: '',
  password: '',
  name: '',
  phone: ''
})

const handleSubmit = async () => {
  if (!form.username.trim() || !form.password.trim() || !form.name.trim()) {
    message.value = '请填写必填项'
    isSuccess.value = false
    return
  }

  loading.value = true
  message.value = ''

  try {
    const formData = new URLSearchParams()
    formData.append('username', form.username)
    formData.append('password', form.password)
    formData.append('name', form.name)
    if (form.phone) formData.append('phone', form.phone)

    const response = await fetch('/api/admin/admin/add', {
      method: 'POST',
      credentials: 'include',
      headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
      body: formData
    })

    const data = await response.json()
    
    if (data.code === 200) {
      message.value = '添加成功，即将跳转到列表页...'
      isSuccess.value = true
      setTimeout(() => {
        router.push('/admin/admin/list')
      }, 1500)
    } else {
      message.value = data.message || '添加失败'
      isSuccess.value = false
    }
  } catch (e) {
    message.value = '添加失败，请检查网络连接'
    isSuccess.value = false
  } finally {
    loading.value = false
  }
}
</script>
