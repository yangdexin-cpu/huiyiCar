<template>
  <div>
    <Navbar />
    <main class="container my-4">
      <h2 class="mb-4">我的收藏</h2>
      
      <div v-if="loading" class="text-center py-5">
        <div class="spinner-border" role="status">
          <span class="visually-hidden">加载中...</span>
        </div>
      </div>
      
      <template v-else>
        <div v-if="favorites.length === 0" class="text-center py-5">
          <i class="bi bi-heart fs-1 text-muted mb-3"></i>
          <p class="text-muted">暂无收藏的车辆</p>
          <router-link to="/cars" class="btn btn-primary">去逛逛</router-link>
        </div>
        
        <div v-else class="row">
          <div v-for="fav in favorites" :key="fav.id" class="col-md-3 col-sm-6 mb-4">
            <div class="card car-card h-100">
              <div class="position-relative">
                <img :src="fav.car && fav.car.imageList && fav.car.imageList[0] ? fav.car.imageList[0] : 'data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iNDAwIiBoZWlnaHQ9IjI4MCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMTAwJSIgaGVpZ2h0PSIxMDAlIiBmaWxsPSIjZTVlN2ViIi8+PHRleHQgeD0iNTAlIiB5PSI1MCUiIGZvbnQtZmFtaWx5PSJBcmlhbCIgZm9udC1zaXplPSIxOCIgZmlsbD0iIzY2NiIgdGV4dC1hbmNob3I9Im1pZGRsZSIgZHk9Ii4zZW0iPuWKoOiAj+WbvueJh088L3RleHQ+PC9zdmc+'" 
                     class="card-img-top" style="height: 150px; object-fit: cover;">
                <button class="btn btn-sm btn-danger position-absolute top-0 end-0 m-1" 
                        @click="removeFavorite(fav.carId)">
                  <i class="bi bi-x"></i>
                </button>
              </div>
              <div class="card-body">
                <h5 class="card-title">
                  {{ fav.car && fav.car.series ? fav.car.series.brand.brandName + ' ' + fav.car.series.seriesName : '车辆' }}
                </h5>
                <p class="text-muted small" v-if="fav.car">
                  {{ fav.car.carYear }}年 | {{ fav.car.carMileage }}万公里
                </p>
                <p class="text-danger fw-bold fs-5" v-if="fav.car">
                  ¥{{ fav.car.carPrice }}万
                </p>
                <router-link :to="'/car/' + fav.carId" class="btn btn-primary btn-sm w-100">
                  查看详情
                </router-link>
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
const favorites = ref([])

onMounted(async () => {
  try {
    const response = await userApi.getFavorites()
    if (response.data.code === 200) {
      favorites.value = response.data.data || []
    }
  } catch (e) {
    console.error('加载收藏列表失败', e)
  } finally {
    loading.value = false
  }
})

const removeFavorite = async (carId) => {
  if (!confirm('确定要取消收藏吗？')) return
  try {
    const response = await userApi.removeFavorite(carId)
    if (response.data.code === 200) {
      favorites.value = favorites.value.filter(f => f.carId !== carId)
    } else {
      alert(response.data.message || '操作失败')
    }
  } catch (e) {
    alert('操作失败')
  }
}
</script>
