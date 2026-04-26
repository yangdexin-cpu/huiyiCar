<template>
  <AdminLayout>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>编辑品牌</h2>
      <router-link to="/admin/brand/list" class="btn btn-outline-secondary">返回列表</router-link>
    </div>

    <div v-if="loading" class="text-center py-5">
      <div class="spinner-border" role="status">
        <span class="visually-hidden">加载中...</span>
      </div>
    </div>

    <template v-else-if="brand">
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
              <label class="form-label">当前 Logo</label>
              <div v-if="brand.brandLogo">
                <img :src="brand.brandLogo" style="width: 120px; height: 80px; object-fit: contain; border: 1px solid #ddd; padding: 5px; border-radius: 4px;">
              </div>
              <p v-else class="text-muted">暂无 Logo</p>
            </div>

            <div class="mb-3">
              <label class="form-label">更换 Logo</label>
              <input type="file" class="form-control" accept="image/*" @change="handleFileChange">
              <small class="text-muted">支持 jpg、png、webp 格式（留空则不修改）</small>
            </div>

            <div v-if="previewUrl" class="mb-3">
              <label class="form-label">新 Logo 预览</label>
              <div>
                <img :src="previewUrl" style="width: 120px; height: 80px; object-fit: contain; border: 1px solid #ddd; padding: 5px; border-radius: 4px;">
              </div>
            </div>

            <div class="d-flex gap-2">
              <button type="submit" class="btn btn-primary" :disabled="saving">
                <span v-if="saving" class="spinner-border spinner-border-sm me-2"></span>
                保存
              </button>
              <router-link to="/admin/brand/list" class="btn btn-outline-secondary">取消</router-link>
            </div>
          </form>
        </div>
      </div>
    </template>

    <div v-else class="text-center py-5">
      <i class="bi bi-exclamation-circle fs-1 text-muted mb-3"></i>
      <p class="text-muted">品牌不存在或已删除</p>
      <router-link to="/admin/brand/list" class="btn btn-primary">返回列表</router-link>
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
const brand = ref(null)
const selectedFile = ref(null)
const previewUrl = ref('')

const form = reactive({
  brandName: ''
})

onMounted(async () => {
  const brandId = route.params.id
  if (!brandId) {
    loading.value = false
    return
  }

  try {
    const response = await fetch(`/api/admin/brand/detail/${brandId}`, { credentials: 'include' })
    const data = await response.json()
    
    if (data.code === 200 && data.data) {
      brand.value = data.data
      form.brandName = brand.value.brandName
    } else if (data.code === 401) {
      router.push('/admin/login')
    }
  } catch (e) {
    console.error('加载品牌详情失败', e)
  } finally {
    loading.value = false
  }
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

  saving.value = true
  message.value = ''

  try {
    const formData = new FormData()
    formData.append('brandId', route.params.id)
    formData.append('brandName', form.brandName)
    if (selectedFile.value) {
      formData.append('logoFile', selectedFile.value)
    }

    const response = await fetch('/api/admin/brand/update', {
      method: 'POST',
      credentials: 'include',
      body: formData
    })

    const data = await response.json()
    
    if (data.code === 200) {
      message.value = '保存成功，即将跳转到列表页...'
      isSuccess.value = true
      setTimeout(() => {
        router.push('/admin/brand/list')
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
