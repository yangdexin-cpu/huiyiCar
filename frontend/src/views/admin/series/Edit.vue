<template>
  <AdminLayout>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>编辑车系</h2>
      <router-link to="/admin/series/list" class="btn btn-outline-secondary">返回列表</router-link>
    </div>

    <div v-if="loading" class="text-center py-5">
      <div class="spinner-border" role="status">
        <span class="visually-hidden">加载中...</span>
      </div>
    </div>

    <template v-else-if="seriesData">
      <div class="card">
        <div class="card-body">
          <div v-if="message" :class="['alert', isSuccess ? 'alert-success' : 'alert-danger']">
            {{ message }}
          </div>

          <form @submit.prevent="handleSubmit">
            <div class="row">
              <div class="col-md-6 mb-3">
                <label class="form-label">所属品牌 <span class="text-danger">*</span></label>
                <select v-model="form.brandId" class="form-select" required>
                  <option :value="null">请选择品牌</option>
                  <option v-for="b in brands" :key="b.brandId" :value="b.brandId">
                    {{ b.brandName }}
                  </option>
                </select>
              </div>
              <div class="col-md-6 mb-3">
                <label class="form-label">车系名称 <span class="text-danger">*</span></label>
                <input type="text" v-model="form.seriesName" class="form-control" required placeholder="请输入车系名称">
              </div>
            </div>

            <div class="mb-3">
              <label class="form-label">车系描述</label>
              <textarea v-model="form.seriesDesc" class="form-control" rows="3" placeholder="请输入车系描述（选填）"></textarea>
            </div>

            <div class="d-flex gap-2">
              <button type="submit" class="btn btn-primary" :disabled="saving">
                <span v-if="saving" class="spinner-border spinner-border-sm me-2"></span>
                保存
              </button>
              <router-link to="/admin/series/list" class="btn btn-outline-secondary">取消</router-link>
            </div>
          </form>
        </div>
      </div>
    </template>

    <div v-else class="text-center py-5">
      <i class="bi bi-exclamation-circle fs-1 text-muted mb-3"></i>
      <p class="text-muted">车系不存在或已删除</p>
      <router-link to="/admin/series/list" class="btn btn-primary">返回列表</router-link>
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
const seriesData = ref(null)
const brands = ref([])

const form = reactive({
  brandId: null,
  seriesName: '',
  seriesDesc: ''
})

onMounted(async () => {
  const seriesId = route.params.id
  if (!seriesId) {
    loading.value = false
    return
  }

  try {
    const brandRes = await fetch('/api/admin/brand/all', { credentials: 'include' })
    const brandData = await brandRes.json()
    if (brandData.code === 200) {
      brands.value = brandData.data || []
    }

    const response = await fetch(`/api/admin/series/detail/${seriesId}`, { credentials: 'include' })
    const data = await response.json()
    
    if (data.code === 200 && data.data && data.data.series) {
      seriesData.value = data.data.series
      form.brandId = seriesData.value.brandId
      form.seriesName = seriesData.value.seriesName
      form.seriesDesc = seriesData.value.seriesDesc || ''
    } else if (data.code === 401) {
      router.push('/admin/login')
    }
  } catch (e) {
    console.error('加载车系详情失败', e)
  } finally {
    loading.value = false
  }
})

const handleSubmit = async () => {
  if (!form.brandId || !form.seriesName.trim()) {
    message.value = '请选择品牌并输入车系名称'
    isSuccess.value = false
    return
  }

  saving.value = true
  message.value = ''

  try {
    const formData = new URLSearchParams()
    formData.append('seriesId', route.params.id)
    formData.append('brandId', form.brandId)
    formData.append('seriesName', form.seriesName)
    if (form.seriesDesc) formData.append('seriesDesc', form.seriesDesc)

    const response = await fetch('/api/admin/series/update', {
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
        router.push('/admin/series/list')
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
