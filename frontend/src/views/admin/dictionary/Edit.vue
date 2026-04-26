<template>
  <AdminLayout>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>编辑字典</h2>
      <router-link to="/admin/dictionary/list" class="btn btn-outline-secondary">返回列表</router-link>
    </div>

    <div v-if="loading" class="text-center py-5">
      <div class="spinner-border" role="status">
        <span class="visually-hidden">加载中...</span>
      </div>
    </div>

    <template v-else-if="dictionary">
      <div class="card">
        <div class="card-body">
          <div v-if="message" :class="['alert', isSuccess ? 'alert-success' : 'alert-danger']">
            {{ message }}
          </div>

          <form @submit.prevent="handleSubmit">
            <div class="row">
              <div class="col-md-6 mb-3">
                <label class="form-label">类型 <span class="text-danger">*</span></label>
                <input type="text" v-model="form.type" class="form-control" required placeholder="如：car_condition、gearbox">
              </div>
              <div class="col-md-6 mb-3">
                <label class="form-label">标签 <span class="text-danger">*</span></label>
                <input type="text" v-model="form.label" class="form-control" required placeholder="显示名称">
              </div>
            </div>

            <div class="row">
              <div class="col-md-6 mb-3">
                <label class="form-label">值 <span class="text-danger">*</span></label>
                <input type="text" v-model="form.value" class="form-control" required placeholder="存储值">
              </div>
              <div class="col-md-6 mb-3">
                <label class="form-label">排序</label>
                <input type="number" v-model.number="form.sort" class="form-control" min="0" placeholder="数字越小越靠前">
              </div>
            </div>

            <div class="d-flex gap-2">
              <button type="submit" class="btn btn-primary" :disabled="saving">
                <span v-if="saving" class="spinner-border spinner-border-sm me-2"></span>
                保存
              </button>
              <router-link to="/admin/dictionary/list" class="btn btn-outline-secondary">取消</router-link>
            </div>
          </form>
        </div>
      </div>
    </template>

    <div v-else class="text-center py-5">
      <i class="bi bi-exclamation-circle fs-1 text-muted mb-3"></i>
      <p class="text-muted">字典项不存在或已删除</p>
      <router-link to="/admin/dictionary/list" class="btn btn-primary">返回列表</router-link>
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
const dictionary = ref(null)

const form = reactive({
  type: '',
  label: '',
  value: '',
  sort: 0
})

onMounted(async () => {
  const dictId = route.params.id
  if (!dictId) {
    loading.value = false
    return
  }

  try {
    const response = await fetch(`/api/admin/dictionary/detail/${dictId}`, { credentials: 'include' })
    const data = await response.json()
    
    if (data.code === 200 && data.data) {
      dictionary.value = data.data
      form.type = dictionary.value.type
      form.label = dictionary.value.label
      form.value = dictionary.value.value
      form.sort = dictionary.value.sort || 0
    } else if (data.code === 401) {
      router.push('/admin/login')
    }
  } catch (e) {
    console.error('加载字典详情失败', e)
  } finally {
    loading.value = false
  }
})

const handleSubmit = async () => {
  if (!form.type.trim() || !form.label.trim() || !form.value.trim()) {
    message.value = '请填写必填项'
    isSuccess.value = false
    return
  }

  saving.value = true
  message.value = ''

  try {
    const formData = new URLSearchParams()
    formData.append('id', route.params.id)
    formData.append('type', form.type)
    formData.append('label', form.label)
    formData.append('value', form.value)
    formData.append('sort', form.sort)

    const response = await fetch('/api/admin/dictionary/update', {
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
        router.push('/admin/dictionary/list')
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
