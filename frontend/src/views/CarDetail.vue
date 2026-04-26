<template>
  <div>
    <Navbar />
    
    <main class="container my-4">
      <div v-if="loading" class="text-center py-5">
        <div class="spinner-border" role="status">
          <span class="visually-hidden">加载中...</span>
        </div>
      </div>
      
      <template v-else-if="car">
        <nav aria-label="breadcrumb">
          <ol class="breadcrumb">
            <li class="breadcrumb-item"><router-link to="/">首页</router-link></li>
            <li class="breadcrumb-item"><router-link to="/cars">车辆列表</router-link></li>
            <li class="breadcrumb-item active">{{ car.series ? car.series.brand.brandName + ' ' + car.series.seriesName : '车辆详情' }}</li>
          </ol>
        </nav>

        <div class="row">
          <div class="col-md-6">
            <div id="carCarousel" class="carousel slide shadow-sm rounded mb-3" data-bs-ride="carousel">
              <div class="carousel-inner">
                <div v-for="(img, index) in car.imageList" :key="index" class="carousel-item" :class="{ active: index === 0 }">
                  <img :src="img" class="d-block w-100" style="height: 400px; object-fit: cover; border-radius: 8px;">
                </div>
                <div v-if="!car.imageList || car.imageList.length === 0" class="carousel-item active">
                  <img src="data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iNDAwIiBoZWlnaHQ9IjI4MCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMTAwJSIgaGVpZ2h0PSIxMDAlIiBmaWxsPSIjZTVlN2ViIi8+PHRleHQgeD0iNTAlIiB5PSI1MCUiIGZvbnQtZmFtaWx5PSJBcmlhbCIgZm9udC1zaXplPSIxOCIgZmlsbD0iIzY2NiIgdGV4dC1hbmNob3I9Im1pZGRsZSIgZHk9Ii4zZW0iPuWKoOiAj+WbvueJh088L3RleHQ+PC9zdmc+" class="d-block w-100" style="height: 400px; object-fit: cover; border-radius: 8px;">
                </div>
              </div>
              <button v-if="car.imageList && car.imageList.length > 1" class="carousel-control-prev" type="button" data-bs-target="#carCarousel" data-bs-slide="prev">
                <span class="carousel-control-prev-icon" aria-hidden="true"></span>
                <span class="visually-hidden">Previous</span>
              </button>
              <button v-if="car.imageList && car.imageList.length > 1" class="carousel-control-next" type="button" data-bs-target="#carCarousel" data-bs-slide="next">
                <span class="carousel-control-next-icon" aria-hidden="true"></span>
                <span class="visually-hidden">Next</span>
              </button>
            </div>
            
            <div v-if="car.imageList && car.imageList.length > 0" class="d-flex gap-2 overflow-auto">
              <img v-for="(img, index) in car.imageList" :key="index" :src="img" class="img-thumbnail" style="width: 100px; height: 70px; object-fit: cover; cursor: pointer;">
            </div>
          </div>

          <div class="col-md-6">
            <h2 class="mb-3">{{ car.series ? car.series.brand.brandName + ' ' + car.series.seriesName : '车辆' }}</h2>
            <h3 class="text-danger mb-4">¥{{ car.carPrice }}万</h3>
            
            <div v-if="car.originalPrice" class="mb-3">
              <span class="text-muted text-decoration-line-through">新车指导价: ¥{{ car.originalPrice }}万</span>
            </div>

            <div class="card mb-4">
              <div class="card-body">
                <h5 class="card-title mb-3">基本信息</h5>
                <div class="row g-3">
                  <div class="col-6">
                    <small class="text-muted">上牌年份</small>
                    <p class="mb-0 fw-bold">{{ car.carYear }}年</p>
                  </div>
                  <div class="col-6">
                    <small class="text-muted">行驶里程</small>
                    <p class="mb-0 fw-bold">{{ car.carMileage }}万公里</p>
                  </div>
                  <div class="col-6">
                    <small class="text-muted">车况</small>
                    <p class="mb-0 fw-bold">{{ car.conditionDict ? car.conditionDict.dictName : '-' }}</p>
                  </div>
                  <div class="col-6">
                    <small class="text-muted">变速箱</small>
                    <p class="mb-0 fw-bold">{{ car.gearboxDict ? car.gearboxDict.dictName : '-' }}</p>
                  </div>
                  <div class="col-6">
                    <small class="text-muted">驱动方式</small>
                    <p class="mb-0 fw-bold">{{ car.driveDict ? car.driveDict.dictName : '-' }}</p>
                  </div>
                  <div class="col-6">
                    <small class="text-muted">车身颜色</small>
                    <p class="mb-0 fw-bold">{{ car.carColor || '-' }}</p>
                  </div>
                </div>
              </div>
            </div>

            <div class="d-grid gap-2">
              <button class="btn btn-primary btn-lg" @click="toggleFavorite">
                <i class="bi" :class="isFavorite ? 'bi-heart-fill' : 'bi-heart'"></i>
                {{ isFavorite ? '取消收藏' : '收藏' }}
              </button>
              <button class="btn btn-success btn-lg" @click="addCompare">
                <i class="bi bi-arrow-left-right"></i> 加入对比
              </button>
            </div>
          </div>
        </div>

        <div v-if="car.carDesc" class="card mt-4">
          <div class="card-body">
            <h5 class="card-title">车辆描述</h5>
            <p class="card-text">{{ car.carDesc }}</p>
          </div>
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
import { userApi } from '@/api/user'

const route = useRoute()
const loading = ref(true)
const car = ref(null)
const isFavorite = ref(false)

onMounted(async () => {
  const carId = route.params.id
  try {
    const response = await carApi.getCarDetail(carId)
    if (response.data.code === 200) {
      const data = response.data.data
      car.value = data.car
      isFavorite.value = data.isFavorite || false
    }
  } catch (e) {
    console.error('加载车辆详情失败', e)
  } finally {
    loading.value = false
  }
})

const toggleFavorite = async () => {
  try {
    let response
    if (isFavorite.value) {
      response = await userApi.removeFavorite(car.value.carId)
    } else {
      response = await userApi.addFavorite(car.value.carId)
    }
    if (response.data.code === 200) {
      isFavorite.value = !isFavorite.value
      alert(isFavorite.value ? '收藏成功' : '已取消收藏')
    } else {
      alert(response.data.message || '操作失败')
    }
  } catch (e) {
    alert('操作失败，请先登录')
  }
}

const addCompare = async () => {
  try {
    const response = await userApi.addCompare(car.value.carId)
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
