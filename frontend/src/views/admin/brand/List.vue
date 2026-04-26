<template>
  <AdminLayout>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>品牌管理</h2>
      <router-link to="/admin/brand/add" class="btn btn-primary">
        <i class="bi bi-plus-circle me-1"></i>添加品牌
      </router-link>
    </div>

    <div class="card mb-4">
      <div class="card-body">
        <form @submit.prevent="searchBrands" class="row g-3">
          <div class="col-md-6">
            <input type="text" v-model="keyword" class="form-control" placeholder="搜索品牌名称">
          </div>
          <div class="col-md-6">
            <button type="submit" class="btn btn-primary me-2">搜索</button>
            <button type="button" class="btn btn-outline-secondary" @click="loadBrands">重置</button>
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
                <th>Logo</th>
                <th>品牌名称</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="brand in brands" :key="brand.brandId">
                <td>{{ brand.brandId }}</td>
                <td>
                  <img v-if="brand.brandLogo" :src="brand.brandLogo" 
                       style="width: 60px; height: 40px; object-fit: contain;">
                  <span v-else class="text-muted">-</span>
                </td>
                <td>{{ brand.brandName }}</td>
                <td>
                  <router-link :to="'/admin/brand/edit/' + brand.brandId" class="btn btn-sm btn-outline-primary me-1">
                    编辑
                  </router-link>
                  <button class="btn btn-sm btn-outline-danger" @click="deleteBrand(brand)">
                    删除
                  </button>
                </td>
              </tr>
              <tr v-if="brands.length === 0">
                <td colspan="4" class="text-center text-muted py-4">暂无数据</td>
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
const brands = ref([])

const loadBrands = async () => {
  try {
    const params = new URLSearchParams()
    if (keyword.value) params.append('keyword', keyword.value)
    
    const url = keyword.value ? '/api/admin/brand/list?' + params.toString() : '/api/admin/brand/list'
    const response = await fetch(url, { credentials: 'include' })
    const data = await response.json()
    
    if (data.code === 200) {
      brands.value = data.data.brands || []
    } else if (data.code === 401) {
      router.push('/admin/login')
    }
  } catch (e) {
    console.error('加载品牌列表失败', e)
  }
}

onMounted(() => {
  loadBrands()
})

const searchBrands = () => {
  loadBrands()
}

const deleteBrand = async (brand) => {
  if (!confirm('确定要删除该品牌吗？')) return
  
  try {
    const form = new URLSearchParams()
    form.append('brandId', brand.brandId)
    
    const response = await fetch('/api/admin/brand/delete', {
      method: 'POST',
      credentials: 'include',
      body: form
    })
    const data = await response.json()
    
    if (data.code === 200) {
      alert('删除成功')
      loadBrands()
    } else {
      alert(data.message || '删除失败')
    }
  } catch (e) {
    alert('删除失败')
  }
}
</script>
