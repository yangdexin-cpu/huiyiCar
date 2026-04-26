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
        <h2 class="mb-3">欢迎来到慧易车!</h2>
        <p class="text-muted mb-4">精选优质二手车,让您轻松拥有心仪座驾</p>

        <div v-if="cars && cars.length > 0" class="mb-5">
          <div id="heroCarousel" class="carousel slide shadow-sm rounded" data-bs-ride="carousel">
            <div class="carousel-indicators">
              <button v-for="(car, index) in cars.slice(0, 8)" :key="car.carId" type="button"
                      data-bs-target="#heroCarousel"
                      :data-bs-slide-to="index"
                      :class="{ active: index === 0 }"></button>
            </div>
            <div class="carousel-inner">
              <div v-for="(car, index) in cars.slice(0, 8)" :key="car.carId" class="carousel-item" :class="{ active: index === 0 }">
                <img :src="car.imageList && car.imageList.length > 0 ? car.imageList[0] : 'data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iNDAwIiBoZWlnaHQ9IjI4MCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMTAwJSIgaGVpZ2h0PSIxMDAlIiBmaWxsPSIjZTVlN2ViIi8+PHRleHQgeD0iNTAlIiB5PSI1MCUiIGZvbnQtZmFtaWx5PSJBcmlhbCIgZm9udC1zaXplPSIxOCIgZmlsbD0iIzY2NiIgdGV4dC1hbmNob3I9Im1pZGRsZSIgZHk9Ii4zZW0iPuWKoOiAj+WbvueJh088L3RleHQ+PC9zdmc+'"
                     class="d-block w-100"
                     style="height: 420px; object-fit: cover; border-radius: 8px;">
                <div class="carousel-caption d-none d-md-block bg-dark bg-opacity-50 rounded-2 p-3">
                  <h5 class="mb-1">{{ car.series ? car.series.brand.brandName + ' ' + car.series.seriesName : '车辆' }}</h5>
                  <p class="mb-2">{{ car.carYear }}年 | {{ car.carMileage }}万公里</p>
                  <div class="d-flex justify-content-center gap-2">
                    <router-link :to="'/car/' + car.carId" class="btn btn-sm btn-primary">查看详情</router-link>
                    <button class="btn btn-sm btn-success" @click="addCompare(car.carId)">加入对比</button>
                  </div>
                </div>
              </div>
            </div>
            <button class="carousel-control-prev" type="button" data-bs-target="#heroCarousel" data-bs-slide="prev">
              <span class="carousel-control-prev-icon" aria-hidden="true"></span>
              <span class="visually-hidden">Previous</span>
            </button>
            <button class="carousel-control-next" type="button" data-bs-target="#heroCarousel" data-bs-slide="next">
              <span class="carousel-control-next-icon" aria-hidden="true"></span>
              <span class="visually-hidden">Next</span>
            </button>
          </div>
        </div>
        
        <div class="row mb-5">
          <div class="col-md-4 mb-3">
            <div class="stats-card">
              <div class="stats-icon text-success">
                <i class="bi bi-clock-history"></i>
              </div>
              <div class="stats-number">{{ histories ? histories.length : 0 }}</div>
              <div class="text-white">浏览历史</div>
            </div>
          </div>
          <div class="col-md-4 mb-3">
            <div class="stats-card">
              <div class="stats-icon text-warning">
                <i class="bi bi-arrow-left-right"></i>
              </div>
              <div class="stats-number">{{ compares ? compares.length : 0 }}</div>
              <div class="text-white">对比车辆</div>
            </div>
          </div>
          <div class="col-md-4 mb-3">
            <div class="stats-card">
              <div class="stats-icon text-danger">
                <i class="bi bi-car-front"></i>
              </div>
              <div class="stats-number">{{ totalCars }}</div>
              <div class="text-white">车辆总数</div>
            </div>
          </div>
        </div>

        <h3 class="mb-4">热门品牌</h3>
        <div class="row mb-5">
          <div v-for="brand in brands" :key="brand.brandId" class="col-md-3 col-sm-4 col-6 mb-3">
            <router-link :to="'/brand/' + brand.brandId" class="text-decoration-none">
              <div class="card brand-card h-100">
                <img :src="brand.brandLogo" class="card-img-top" alt="品牌Logo" style="height: 80px; object-fit: contain;">
                <div class="card-body p-2">
                  <small class="card-text d-block text-center text-dark">{{ brand.brandName }}</small>
                </div>
              </div>
            </router-link>
          </div>
        </div>

        <h3 class="mb-4">推荐/搜索车辆</h3>
        <div class="mb-4">
          <form @submit.prevent="searchCars" class="d-flex gap-2">
            <input type="text" v-model="keyword" class="form-control" placeholder="输入车辆名称/系列搜索">
            <button type="submit" class="btn btn-primary">搜索</button>
          </form>
        </div>
        <div class="row">
          <div v-for="car in cars" :key="car.carId" class="col-md-3 col-sm-6 mb-4">
            <div class="card car-card h-100">
              <img :src="car.imageList && car.imageList.length > 0 ? car.imageList[0] : 'data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iNDAwIiBoZWlnaHQ9IjI4MCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMTAwJSIgaGVpZ2h0PSIxMDAlIiBmaWxsPSIjZTVlN2ViIi8+PHRleHQgeD0iNTAlIiB5PSI1MCUiIGZvbnQtZmFtaWx5PSJBcmlhbCIgZm9udC1zaXplPSIxOCIgZmlsbD0iIzY2NiIgdGV4dC1hbmNob3I9Im1pZGRsZSIgZHk9Ii4zZW0iPuWKoOiAj+WbvueJh088L3RleHQ+PC9zdmc+'" 
                   class="card-img-top" style="height: 180px; object-fit: cover;">
              <div class="card-body">
                <h5 class="card-title">{{ car.series ? car.series.brand.brandName + ' ' + car.series.seriesName : '车辆' }}</h5>
                <p class="text-muted small">{{ car.carYear }}年 | {{ car.carMileage }}万公里</p>
                <p class="text-danger fw-bold fs-5">¥{{ car.carPrice }}万</p>
                <div class="d-grid gap-2">
                  <router-link :to="'/car/' + car.carId" class="btn btn-primary btn-sm">查看详情</router-link>
                  <button class="btn btn-success btn-sm" @click="addCompare(car.carId)">加入对比</button>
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
import { useRouter } from 'vue-router'
import Navbar from '@/components/Navbar.vue'
import Footer from '@/components/Footer.vue'
import { carApi } from '@/api/car'
import { userApi } from '@/api/user'

const router = useRouter()
const loading = ref(true)
const cars = ref([])
const brands = ref([])
const histories = ref([])
const compares = ref([])
const totalCars = ref(0)
const keyword = ref('')

onMounted(async () => {
  try {
    const [indexRes, brandsRes, historyRes, compareRes] = await Promise.all([
      carApi.getIndex(),
      carApi.getBrands(),
      userApi.getHistory().catch(() => ({ data: { data: [] } })),
      userApi.getCompare().catch(() => ({ data: { data: [] } }))
    ])
    
    if (indexRes.data.code === 200) {
      const data = indexRes.data.data
      cars.value = data.cars || []
      totalCars.value = data.totalCars || 0
    }
    
    if (brandsRes.data.code === 200) {
      brands.value = brandsRes.data.data || []
    }
    
    if (historyRes.data.code === 200) {
      histories.value = historyRes.data.data || []
    }
    
    if (compareRes.data.code === 200) {
      compares.value = compareRes.data.data || []
    }
  } catch (e) {
    console.error('加载数据失败', e)
  } finally {
    loading.value = false
  }
})

const searchCars = () => {
  if (keyword.value) {
    router.push('/cars?keyword=' + encodeURIComponent(keyword.value))
  }
}

const addCompare = async (carId) => {
  try {
    const response = await userApi.addCompare(carId)
    if (response.data.code === 200) {
      alert('已加入对比')
    } else {
      alert(response.data.message || '操作失败')
    }
  } catch (e) {
    alert('加入对比失败')
  }
}
</script>
