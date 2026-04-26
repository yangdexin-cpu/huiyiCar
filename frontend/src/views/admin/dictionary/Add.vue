<template>
  <AdminLayout>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>添加字典</h2>
      <router-link to="/admin/dictionary/list" class="btn btn-outline-secondary">返回列表</router-link>
    </div>

    <div class="card">
      <div class="card-body">
        <div v-if="message" :class="['alert', isSuccess ? 'alert-success' : 'alert-danger']">
          {{ message }}
        </div>

        <div class="alert alert-info mb-4">
          <h6 class="alert-heading">常用类型说明：</h6>
          <ul class="mb-0">
            <li><code>car_condition</code> - 车况（如：准新车、良好、一般）</li>
            <li><code>gearbox</code> - 变速箱（如：手动、自动、手自一体）</li>
            <li><code>drive</code> - 驱动方式（如：前驱、后驱、四驱）</li>
          </ul>
        </div>

        <form @submit.prevent="handleSubmit">
          <div class="row">
            <div class="col-md-6 mb-3">
              <label class="form-label">类型 <span class="text-danger">*</span></label>
              <input type="text" v-model="form.type" class="form-control" required placeholder="如：car_condition、gearbox">
              <small class="text-muted">相同类型的字典项会被分组展示</small>
            </div>
            <div class="col-md-6 mb-3">
              <label class="form-label">标签 <span class="text-danger">*</span></label>
              <input type="text" v-model="form.label" class="form-control" required placeholder="显示名称（如：手动）">
            </div>
          </div>

          <div class="row">
            <div class="col-md-6 mb-3">
              <label class="form-label">值 <span class="text-danger">*</span></label>
              <input type="text" v-model="form.value" class="form-control" required placeholder="存储值（如：manual）">
            </div>
            <div class="col-md-6 mb-3">
              <label class="form-label">排序</label>
              <input type="number" v-model.number="form.sort" class="form-control" min="0" placeholder="数字越小越靠前">
            </div>
          </div>

          <div class="d-flex gap-2">
            <button type="submit" class="btn btn-primary" :disabled="loading">
              <span v-if="loading" class="spinner-border spinner-border-sm me-2"></span>
              保存
            </button>
            <router-link to="/admin/dictionary/list" class="btn btn-outline-secondary">取消</router-link>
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
  type: '',
  label: '',
  value: '',
  sort: 0
})

const handleSubmit = async () => {
  if (!form.type.trim() || !form.label.trim() || !form.value.trim()) {
    message.value = '请填写必填项'
    isSuccess.value = false
    return
  }

  loading.value = true
  message.value = ''

  try {
    const formData = new URLSearchParams()
    formData.append('type', form.type)
    formData.append('label', form.label)
    formData.append('value', form.value)
    formData.append('sort', form.sort)

    const response = await fetch('/api/admin/dictionary/add', {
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
        router.push('/admin/dictionary/list')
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
