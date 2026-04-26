<template>
  <AdminLayout>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>数据字典</h2>
      <router-link to="/admin/dictionary/add" class="btn btn-primary">
        <i class="bi bi-plus-circle me-1"></i>添加字典
      </router-link>
    </div>

    <div class="card mb-4">
      <div class="card-body">
        <form @submit.prevent="searchDictionaries" class="row g-3">
          <div class="col-md-8">
            <input type="text" v-model="keyword" class="form-control" placeholder="搜索类型/标签/值">
          </div>
          <div class="col-md-4">
            <button type="submit" class="btn btn-primary me-2">搜索</button>
            <button type="button" class="btn btn-outline-secondary" @click="resetSearch">重置</button>
          </div>
        </form>
      </div>
    </div>

    <div class="card">
      <div class="card-body">
        <div class="table-responsive">
          <table class="table table-hover">
            <thead>
              <tr>
                <th>ID</th>
                <th>类型</th>
                <th>标签</th>
                <th>值</th>
                <th>排序</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="dict in dictionaries" :key="dict.id">
                <td>{{ dict.id }}</td>
                <td>
                  <span class="badge bg-secondary">{{ dict.type }}</span>
                </td>
                <td>{{ dict.label }}</td>
                <td>{{ dict.value }}</td>
                <td>{{ dict.sort }}</td>
                <td>
                  <router-link :to="'/admin/dictionary/edit/' + dict.id" class="btn btn-sm btn-outline-primary me-1">
                    编辑
                  </router-link>
                  <button class="btn btn-sm btn-outline-danger" @click="deleteDictionary(dict)">
                    删除
                  </button>
                </td>
              </tr>
              <tr v-if="dictionaries.length === 0">
                <td colspan="6" class="text-center text-muted py-4">暂无数据</td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import AdminLayout from '@/components/AdminLayout.vue'

const router = useRouter()
const keyword = ref('')
const dictionaries = ref([])

const loadDictionaries = async () => {
  try {
    const params = new URLSearchParams()
    if (keyword.value) params.append('keyword', keyword.value)
    
    const url = keyword.value ? '/api/admin/dictionary/list?' + params.toString() : '/api/admin/dictionary/list'
    const response = await fetch(url, { credentials: 'include' })
    const data = await response.json()
    
    if (data.code === 200) {
      dictionaries.value = data.data.dictionaries || []
    } else if (data.code === 401) {
      router.push('/admin/login')
    }
  } catch (e) {
    console.error('加载数据字典失败', e)
  }
}

onMounted(() => {
  loadDictionaries()
})

const searchDictionaries = () => {
  loadDictionaries()
}

const resetSearch = () => {
  keyword.value = ''
  loadDictionaries()
}

const deleteDictionary = async (dict) => {
  if (!confirm('确定要删除该字典项吗？')) return
  
  try {
    const form = new URLSearchParams()
    form.append('id', dict.id)
    
    const response = await fetch('/api/admin/dictionary/delete', {
      method: 'POST',
      credentials: 'include',
      headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
      body: form
    })
    const data = await response.json()
    
    if (data.code === 200) {
      alert('删除成功')
      loadDictionaries()
    } else {
      alert(data.message || '删除失败')
    }
  } catch (e) {
    alert('删除失败')
  }
}
</script>
