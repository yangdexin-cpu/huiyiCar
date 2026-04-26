<template>
  <div>
    <Navbar />
    <main class="container my-4">
      <div v-if="loading" class="text-center py-5">
        <div class="spinner-border" role="status">
          <span class="visually-hidden">加载中...</span>
        </div>
      </div>
      
      <template v-else>
        <nav aria-label="breadcrumb">
          <ol class="breadcrumb">
            <li class="breadcrumb-item"><router-link to="/">首页</router-link></li>
            <li class="breadcrumb-item"><router-link to="/brands">品牌列表</router-link></li>
            <li class="breadcrumb-item active">{{ series ? series.seriesName : '系列车辆' }}</li>
          </ol>
        </nav>

        <h2 class="mb-4">
          {{ series ? (series.brand ? series.brand.brandName + ' - ' : '') + series.seriesName : '系列车辆' }}
        </h2>

        <div v-if="cars && cars.length > 0" class="row">
          <div v-for="car in cars" :key="car.carId" class="col-md-3 col-sm-6 mb-4">
            <div class="card car-card h-100">
              <img :src="car.imageList && car.imageList.length > 0 ? car.imageList[0] : 'data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iNDAwIiBoZWlnaHQ9IjI4MCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMTAwJSIgaGVpZ2h0PSIxMDAlIiBmaWxsPSIjZTVlN2ViIi8+PHRleHQgeD0iNTAlIiB5PSI1MCUiIGZvbnQtZmFtaWx5PSJBcmlhbCIgZm9udC1zaXplPSIxOCIgZmlsbD0iIzY2NiIgdGV4dC1hbmNob3I9Im1pZGRsZSIgZHk9Ii4zZW0iPuWKoOiAj+WbvueJh088L3RleHQ+PC9zdmc+'" 
                   class="card-img-top" style="height: 180px; object-fit: cover;">
              <div class="card-body">
                <h5 class="card-title">
                  {{ car.series ? car.series.brand.brandName + ' ' + car.series.seriesName : '车辆' }}
                </h5>
                <p class="text-muted small">{{ car.carYear }}年 | {{ car.carMileage }}万公里</p>
                <p class="text-danger fw-bold fs-5">¥{{ car.carPrice }}万</p>
                <div class="d-grid gap-2">
                  <router-link :to="'/car/' + car.carId" class="btn btn-primary btn-sm">查看详情</router-link>
                </div>
              </div>
            </div>
          </div>
        </div>
        
        <div v-else class="text-center py-5">
          <i class="bi bi-car-front fs-1 text-muted mb-3"></i>
          <p class="text-muted">该系列暂无在售车辆</p>
          <router-link to="/brands" class="btn btn-primary">查看其他品牌</router-link>
        </div>
      </template>
    </main>
    <Footer />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import Navbar from '@/components/Navbar.vue'
import Footer from '@/components/Footer.vue'
import { carApi } from '@/api/car'

const route = useRoute()
const loading = ref(true)
const series = ref(null)
const cars = ref([])

onMounted(async () => {
  const seriesId = route.params.id
  try {
    const response = await carApi.getSeriesCars(seriesId)
    if (response.data.code === 200) {
      const data = response.data.data
      series.value = data.series
      cars.value = data.cars || []
    }
  } catch (e) {
    console.error('加载系列车辆失败', e)
  } finally {
    loading.value = false
  }
})
</script>
