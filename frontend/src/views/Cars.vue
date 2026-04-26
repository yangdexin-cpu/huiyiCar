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
        <h2 class="mb-4">车辆列表</h2>
        
        <div class="card mb-4">
          <div class="card-body">
            <form @submit.prevent="searchCars" class="row g-3">
              <div class="col-md-3">
                <input type="text" v-model="searchForm.keyword" class="form-control" placeholder="车辆名称/系列">
              </div>
              <div class="col-md-2">
                <select v-model="searchForm.brandId" class="form-select">
                  <option :value="null">全部品牌</option>
                  <option v-for="brand in brands" :key="brand.brandId" :value="brand.brandId">
                    {{ brand.brandName }}
                  </option>
                </select>
              </div>
              <div class="col-md-2">
                <input type="number" v-model.number="searchForm.minPrice" class="form-control" placeholder="最低价(万)">
              </div>
              <div class="col-md-2">
                <input type="number" v-model.number="searchForm.maxPrice" class="form-control" placeholder="最高价(万)">
              </div>
              <div class="col-md-3">
                <button type="submit" class="btn btn-primary me-2">搜索</button>
                <button type="button" class="btn btn-outline-secondary" @click="resetSearch">重置</button>
              </div>
            </form>
          </div>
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

        <div v-if="pageInfo && pageInfo.pages > 1" class="d-flex justify-content-center mt-4">
          <nav>
            <ul class="pagination">
              <li class="page-item" :class="{ disabled: pageInfo.pageNum === 1 }">
                <a class="page-link" href="#" @click.prevent="goToPage(pageInfo.pageNum - 1)">上一页</a>
              </li>
              <li v-for="page in pageInfo.navigatepageNums" :key="page" class="page-item" :class="{ active: page === pageInfo.pageNum }">
                <a class="page-link" href="#" @click.prevent="goToPage(page)">{{ page }}</a>
              </li>
              <li class="page-item" :class="{ disabled: pageInfo.pageNum === pageInfo.pages }">
                <a class="page-link" href="#" @click.prevent="goToPage(pageInfo.pageNum + 1)">下一页</a>
              </li>
            </ul>
          </nav>
        </div>
      </template>
    </main>
    
    <Footer />
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, watch } from 'vue'
import { useRoute } from 'vue-router'
import Navbar from '@/components/Navbar.vue'
import Footer from '@/components/Footer.vue'
import { carApi } from '@/api/car'
import { userApi } from '@/api/user'

const route = useRoute()
const loading = ref(false)
const cars = ref([])
const brands = ref([])
const pageInfo = ref(null)

const searchForm = reactive({
  keyword: '',
  brandId: null,
  minPrice: null,
  maxPrice: null
})

const loadCars = async (page = 1) => {
  loading.value = true
  try {
    const params = {
      pageNum: page,
      pageSize: 12
    }
    if (searchForm.keyword) params.keyword = searchForm.keyword
    if (searchForm.brandId) params.brandId = searchForm.brandId
    if (searchForm.minPrice) params.minPrice = searchForm.minPrice
    if (searchForm.maxPrice) params.maxPrice = searchForm.maxPrice
    
    const response = await carApi.getCars(params)
    if (response.data.code === 200) {
      const data = response.data.data
      pageInfo.value = data.pageInfo
      cars.value = data.pageInfo.list || []
      brands.value = data.brands || []
    }
  } catch (e) {
    console.error('加载车辆列表失败', e)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  if (route.query.keyword) {
    searchForm.keyword = route.query.keyword
  }
  loadCars()
})

watch(() => route.query.keyword, (newVal) => {
  if (newVal) {
    searchForm.keyword = newVal
    loadCars()
  }
})

const searchCars = () => {
  loadCars(1)
}

const resetSearch = () => {
  searchForm.keyword = ''
  searchForm.brandId = null
  searchForm.minPrice = null
  searchForm.maxPrice = null
  loadCars(1)
}

const goToPage = (page) => {
  if (page >= 1 && page <= pageInfo.value.pages) {
    loadCars(page)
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
