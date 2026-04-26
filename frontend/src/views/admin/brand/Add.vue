<template>
  <AdminLayout>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>添加品牌</h2>
      <router-link to="/admin/brand/list" class="btn btn-outline-secondary">返回列表</router-link>
    </div>

    <div class="card">
      <div class="card-body">
        <div v-if="message" :class="['alert', isSuccess ? 'alert-success' : 'alert-danger']">
          {{ message }}
        </div>

        <form @submit.prevent="handleSubmit">
          <div class="mb-3">
            <label class="form-label">品牌名称 <span class="text-danger">*</span></label>
            <input type="text" v-model="form.brandName" class="form-control" required placeholder="请输入品牌名称">
          </div>

          <div class="mb-3">
            <label class="form-label">品牌 Logo</label>
            <input type="file" class="form-control" accept="image/*" @change="handleFileChange">
            <small class="text-muted">支持 jpg、png、webp 格式</small>
          </div>

          <div v-if="previewUrl" class="mb-3">
            <label class="form-label">预览</label>
            <div>
              <img :src="previewUrl" style="width: 120px; height: 80px; object-fit: contain; border: 1px solid #ddd; padding: 5px; border-radius: 4px;">
            </div>
          </div>

          <div class="d-flex gap-2">
            <button type="submit" class="btn btn-primary" :disabled="loading">
              <span v-if="loading" class="spinner-border spinner-border-sm me-2"></span>
              保存
            </button>
            <router-link to="/admin/brand/list" class="btn btn-outline-secondary">取消</router-link>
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
const selectedFile = ref(null)
const previewUrl = ref('')

const form = reactive({
  brandName: ''
})

const handleFileChange = (e) => {
  const file = e.target.files[0]
  if (file) {
    selectedFile.value = file
    const reader = new FileReader()
    reader.onload = (e) => {
      previewUrl.value = e.target.result
    }
    reader.readAsDataURL(file)
  }
}

const handleSubmit = async () => {
  if (!form.brandName.trim()) {
    message.value = '请输入品牌名称'
    isSuccess.value = false
    return
  }

  loading.value = true
  message.value = ''

  try {
    const formData = new FormData()
    formData.append('brandName', form.brandName)
    if (selectedFile.value) {
      formData.append('logoFile', selectedFile.value)
    }

    const response = await fetch('/api/admin/brand/add', {
      method: 'POST',
      credentials: 'include',
      body: formData
    })

    const data = await response.json()
    
    if (data.code === 200) {
      message.value = '添加成功，即将跳转到列表页...'
      isSuccess.value = true
      setTimeout(() => {
        router.push('/admin/brand/list')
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
