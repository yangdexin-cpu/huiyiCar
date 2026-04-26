<template>
  <AdminLayout>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>编辑管理员</h2>
      <router-link to="/admin/admin/list" class="btn btn-outline-secondary">返回列表</router-link>
    </div>

    <div v-if="loading" class="text-center py-5">
      <div class="spinner-border" role="status">
        <span class="visually-hidden">加载中...</span>
      </div>
    </div>

    <template v-else-if="admin">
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
                <label class="form-label">新密码 <span class="text-muted">(留空则不修改)</span></label>
                <input type="password" v-model="form.password" class="form-control" placeholder="请输入新密码（选填）">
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
              <button type="submit" class="btn btn-primary" :disabled="saving">
                <span v-if="saving" class="spinner-border spinner-border-sm me-2"></span>
                保存
              </button>
              <router-link to="/admin/admin/list" class="btn btn-outline-secondary">取消</router-link>
            </div>
          </form>
        </div>
      </div>
    </template>

    <div v-else class="text-center py-5">
      <i class="bi bi-exclamation-circle fs-1 text-muted mb-3"></i>
      <p class="text-muted">管理员不存在或已删除</p>
      <router-link to="/admin/admin/list" class="btn btn-primary">返回列表</router-link>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import AdminLayout from '@/components/AdminLayout.vue'

const route = useRoute()
const router = useRouter()
const loading = ref(true)
const saving = ref(false)
const message = ref('')
const isSuccess = ref(false)
const admin = ref(null)

const form = reactive({
  username: '',
  password: '',
  name: '',
  phone: ''
})

onMounted(async () => {
  const adminId = route.params.id
  if (!adminId) {
    loading.value = false
    return
  }

  try {
    const response = await fetch(`/api/admin/admin/detail/${adminId}`, { credentials: 'include' })
    const data = await response.json()
    
    if (data.code === 200 && data.data) {
      admin.value = data.data
      form.username = admin.value.username
      form.name = admin.value.name
      form.phone = admin.value.phone || ''
    } else if (data.code === 401) {
      router.push('/admin/login')
    }
  } catch (e) {
    console.error('加载管理员详情失败', e)
  } finally {
    loading.value = false
  }
})

const handleSubmit = async () => {
  if (!form.username.trim() || !form.name.trim()) {
    message.value = '请填写必填项'
    isSuccess.value = false
    return
  }

  saving.value = true
  message.value = ''

  try {
    const formData = new URLSearchParams()
    formData.append('id', route.params.id)
    formData.append('username', form.username)
    formData.append('name', form.name)
    if (form.password) formData.append('password', form.password)
    if (form.phone) formData.append('phone', form.phone)

    const response = await fetch('/api/admin/admin/update', {
      method: 'POST',
      credentials: 'include',
      headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
      body: formData
    })

    const data = await response.json()
    
    if (data.code === 200) {
      message.value = '保存成功，即将跳转到列表页...'
      isSuccess.value = true
      setTimeout(() => {
        router.push('/admin/admin/list')
      }, 1500)
    } else {
      message.value = data.message || '保存失败'
      isSuccess.value = false
    }
  } catch (e) {
    message.value = '保存失败，请检查网络连接'
    isSuccess.value = false
  } finally {
    saving.value = false
  }
}
</script>
