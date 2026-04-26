<template>
  <div>
    <Navbar />
    <main class="container my-4">
      <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>浏览历史</h2>
        <button v-if="histories.length > 0" class="btn btn-outline-danger btn-sm" @click="clearHistory">
          清空历史
        </button>
      </div>
      
      <div v-if="loading" class="text-center py-5">
        <div class="spinner-border" role="status">
          <span class="visually-hidden">加载中...</span>
        </div>
      </div>
      
      <template v-else>
        <div v-if="histories.length === 0" class="text-center py-5">
          <i class="bi bi-clock-history fs-1 text-muted mb-3"></i>
          <p class="text-muted">暂无浏览历史</p>
          <router-link to="/cars" class="btn btn-primary">去看看</router-link>
        </div>
        
        <div v-else class="row">
          <div v-for="(h, index) in histories" :key="index" class="col-md-3 col-sm-6 mb-4">
            <div class="card car-card h-100">
              <div class="position-relative">
                <img :src="h.car && h.car.imageList && h.car.imageList[0] ? h.car.imageList[0] : 'data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iNDAwIiBoZWlnaHQ9IjI4MCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMTAwJSIgaGVpZ2h0PSIxMDAlIiBmaWxsPSIjZTVlN2ViIi8+PHRleHQgeD0iNTAlIiB5PSI1MCUiIGZvbnQtZmFtaWx5PSJBcmlhbCIgZm9udC1zaXplPSIxOCIgZmlsbD0iIzY2NiIgdGV4dC1hbmNob3I9Im1pZGRsZSIgZHk9Ii4zZW0iPuWKoOiAj+WbvueJh088L3RleHQ+PC9zdmc+'" 
                     class="card-img-top" style="height: 150px; object-fit: cover;">
              </div>
              <div class="card-body">
                <h5 class="card-title">
                  {{ h.car && h.car.series ? h.car.series.brand.brandName + ' ' + h.car.series.seriesName : '车辆' }}
                </h5>
                <p class="text-muted small" v-if="h.car">
                  {{ h.car.carYear }}年 | {{ h.car.carMileage }}万公里
                </p>
                <p class="text-danger fw-bold fs-5" v-if="h.car">
                  ¥{{ h.car.carPrice }}万
                </p>
                <div class="d-grid gap-2">
                  <router-link :to="'/car/' + h.carId" class="btn btn-primary btn-sm">
                    查看详情
                  </router-link>
                </div>
              </div>
            </div>
          </div>
        </div>
      </template>
    </main>
    <Footer />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import Navbar from '@/components/Navbar.vue'
import Footer from '@/components/Footer.vue'
import { userApi } from '@/api/user'

const loading = ref(true)
const histories = ref([])

onMounted(async () => {
  try {
    const response = await userApi.getHistory()
    if (response.data.code === 200) {
      histories.value = response.data.data || []
    }
  } catch (e) {
    console.error('加载浏览历史失败', e)
  } finally {
    loading.value = false
  }
})

const clearHistory = async () => {
  if (!confirm('确定要清空浏览历史吗？')) return
  try {
    const response = await userApi.clearHistory()
    if (response.data.code === 200) {
      histories.value = []
    } else {
      alert(response.data.message || '操作失败')
    }
  } catch (e) {
    alert('操作失败')
  }
}
</script>
