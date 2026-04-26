<template>
  <AdminLayout>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>车系管理</h2>
      <router-link to="/admin/series/add" class="btn btn-primary">
        <i class="bi bi-plus-circle me-1"></i>添加车系
      </router-link>
    </div>

    <div class="card mb-4">
      <div class="card-body">
        <form @submit.prevent="searchSeries" class="row g-3">
          <div class="col-md-4">
            <select v-model="brandId" class="form-select">
              <option :value="null">全部品牌</option>
              <option v-for="b in brands" :key="b.brandId" :value="b.brandId">
                {{ b.brandName }}
              </option>
            </select>
          </div>
          <div class="col-md-4">
            <input type="text" v-model="keyword" class="form-control" placeholder="搜索车系名称/描述">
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
                <th>所属品牌</th>
                <th>车系名称</th>
                <th>描述</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="s in seriesList" :key="s.seriesId">
                <td>{{ s.seriesId }}</td>
                <td>{{ s.brand ? s.brand.brandName : '-' }}</td>
                <td>{{ s.seriesName }}</td>
                <td>{{ s.seriesDesc || '-' }}</td>
                <td>
                  <router-link :to="'/admin/series/edit/' + s.seriesId" class="btn btn-sm btn-outline-primary me-1">
                    编辑
                  </router-link>
                  <button class="btn btn-sm btn-outline-danger" @click="deleteSeries(s)">
                    删除
                  </button>
                </td>
              </tr>
              <tr v-if="seriesList.length === 0">
                <td colspan="5" class="text-center text-muted py-4">暂无数据</td>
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
const brandId = ref(null)
const brands = ref([])
const seriesList = ref([])

const loadBrands = async () => {
  try {
    const response = await fetch('/api/admin/brand/all', { credentials: 'include' })
    const data = await response.json()
    if (data.code === 200) {
      brands.value = data.data || []
    }
  } catch (e) {
    console.error('加载品牌列表失败', e)
  }
}

const loadSeries = async () => {
  try {
    const params = new URLSearchParams()
    if (brandId.value) params.append('brandId', brandId.value)
    if (keyword.value) params.append('keyword', keyword.value)
    
    const url = params.toString() ? '/api/admin/series/list?' + params.toString() : '/api/admin/series/list'
    const response = await fetch(url, { credentials: 'include' })
    const data = await response.json()
    
    if (data.code === 200) {
      seriesList.value = data.data.series || []
    } else if (data.code === 401) {
      router.push('/admin/login')
    }
  } catch (e) {
    console.error('加载车系列表失败', e)
  }
}

onMounted(() => {
  loadBrands()
  loadSeries()
})

const searchSeries = () => {
  loadSeries()
}

const resetSearch = () => {
  keyword.value = ''
  brandId.value = null
  loadSeries()
}

const deleteSeries = async (s) => {
  if (!confirm('确定要删除该车系吗？')) return
  
  try {
    const form = new URLSearchParams()
    form.append('seriesId', s.seriesId)
    
    const response = await fetch('/api/admin/series/delete', {
      method: 'POST',
      credentials: 'include',
      body: form
    })
    const data = await response.json()
    
    if (data.code === 200) {
      alert('删除成功')
      loadSeries()
    } else {
      alert(data.message || '删除失败')
    }
  } catch (e) {
    alert('删除失败')
  }
}
</script>
