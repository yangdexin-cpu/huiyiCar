<template>
  <AdminLayout>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>收藏管理</h2>
    </div>

    <div class="card mb-4">
      <div class="card-body">
        <form @submit.prevent="searchFavorites" class="row g-3">
          <div class="col-md-8">
            <input type="text" v-model="keyword" class="form-control" placeholder="搜索用户名/车辆信息">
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
                <th>用户</th>
                <th>车辆</th>
                <th>收藏时间</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="fav in favoriteList" :key="fav.id">
                <td>{{ fav.id }}</td>
                <td>
                  <div class="d-flex align-items-center">
                    <img v-if="fav.user && fav.user.avatar" :src="fav.user.avatar" 
                         class="rounded-circle me-2" style="width: 30px; height: 30px; object-fit: cover;">
                    <span>{{ fav.user ? fav.user.nickname : '-' }}</span>
                  </div>
                </td>
                <td>
                  <div class="d-flex align-items-center">
                    <img v-if="fav.carInfo && fav.carInfo.carImages && getFirstImage(fav.carInfo.carImages)" 
                         :src="getFirstImage(fav.carInfo.carImages)" 
                         class="me-2" style="width: 60px; height: 40px; object-fit: cover;">
                    <img v-else 
                         src="data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iNDAwIiBoZWlnaHQ9IjI4MCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMTAwJSIgaGVpZ2h0PSIxMDAlIiBmaWxsPSIjZTVlN2ViIi8+PHRleHQgeD0iNTAlIiB5PSI1MCUiIGZvbnQtZmFtaWx5PSJBcmlhbCIgZm9udC1zaXplPSIxOCIgZmlsbD0iIzY2NiIgdGV4dC1hbmNob3I9Im1pZGRsZSIgZHk9Ii4zZW0iPuWKoOiAj+WbvueJh088L3RleHQ+PC9zdmc+" 
                         class="me-2" style="width: 60px; height: 40px; object-fit: cover;">
                    <span>{{ fav.carInfo ? (fav.carInfo.series ? fav.carInfo.series.brand.brandName + ' ' + fav.carInfo.series.seriesName : fav.carInfo.carId) : '-' }}</span>
                  </div>
                </td>
                <td>{{ formatDate(fav.createdAt) }}</td>
                <td>
                  <button class="btn btn-sm btn-outline-danger" @click="deleteFavorite(fav)">
                    删除
                  </button>
                </td>
              </tr>
              <tr v-if="favoriteList.length === 0">
                <td colspan="5" class="text-center text-muted py-4">暂无数据</td>
              </tr>
            </tbody>
          </table>
        </div>

        <div v-if="pageInfo && pageInfo.pages > 1" class="d-flex justify-content-center mt-3">
          <nav>
            <ul class="pagination">
              <li class="page-item" :class="{ disabled: pageInfo.pageNum === 1 }">
                <a class="page-link" href="#" @click.prevent="loadFavorites(pageInfo.pageNum - 1)">上一页</a>
              </li>
              <li v-for="page in pageInfo.navigatepageNums" :key="page" class="page-item" :class="{ active: page === pageInfo.pageNum }">
                <a class="page-link" href="#" @click.prevent="loadFavorites(page)">{{ page }}</a>
              </li>
              <li class="page-item" :class="{ disabled: pageInfo.pageNum === pageInfo.pages }">
                <a class="page-link" href="#" @click.prevent="loadFavorites(pageInfo.pageNum + 1)">下一页</a>
              </li>
            </ul>
          </nav>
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
const favoriteList = ref([])
const pageInfo = ref(null)

const formatDate = (dateStr) => {
  if (!dateStr) return '-'
  return new Date(dateStr).toLocaleString('zh-CN')
}

const getFirstImage = (carImages) => {
  if (!carImages) return null
  const images = carImages.split(',')
  return images.length > 0 && images[0].trim() ? images[0].trim() : null
}

const loadFavorites = async (page = 1) => {
  try {
    const params = new URLSearchParams()
    params.append('pageNum', page)
    params.append('pageSize', 10)
    if (keyword.value) params.append('keyword', keyword.value)
    
    const response = await fetch('/api/admin/favorite/list?' + params.toString(), { credentials: 'include' })
    const data = await response.json()
    
    if (data.code === 200) {
      pageInfo.value = data.data.pageInfo
      favoriteList.value = pageInfo.value.list || []
    } else if (data.code === 401) {
      router.push('/admin/login')
    }
  } catch (e) {
    console.error('加载收藏列表失败', e)
  }
}

onMounted(() => {
  loadFavorites()
})

const searchFavorites = () => {
  loadFavorites(1)
}

const resetSearch = () => {
  keyword.value = ''
  loadFavorites(1)
}

const deleteFavorite = async (fav) => {
  if (!confirm('确定要删除该收藏记录吗？')) return
  
  try {
    const form = new URLSearchParams()
    form.append('id', fav.id)
    
    const response = await fetch('/api/admin/favorite/delete', {
      method: 'POST',
      credentials: 'include',
      headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
      body: form
    })
    const data = await response.json()
    
    if (data.code === 200) {
      alert('删除成功')
      loadFavorites()
    } else {
      alert(data.message || '删除失败')
    }
  } catch (e) {
    alert('删除失败')
  }
}
</script>
