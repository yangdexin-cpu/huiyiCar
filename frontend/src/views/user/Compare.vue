<template>
  <div>
    <Navbar />
    <main class="container my-4">
      <h2 class="mb-4">车辆对比</h2>
      
      <div v-if="loading" class="text-center py-5">
        <div class="spinner-border" role="status">
          <span class="visually-hidden">加载中...</span>
        </div>
      </div>
      
      <template v-else>
        <div v-if="compares.length === 0" class="text-center py-5">
          <i class="bi bi-arrow-left-right fs-1 text-muted mb-3"></i>
          <p class="text-muted">暂无对比车辆</p>
          <p class="text-muted small">在车辆详情页点击"加入对比"即可添加</p>
          <router-link to="/cars" class="btn btn-primary">去看看</router-link>
        </div>
        
        <div v-else class="table-responsive">
          <table class="table table-bordered">
            <thead>
              <tr class="table-light">
                <th style="width: 120px;">对比项</th>
                <th v-for="c in compares" :key="c.id" class="text-center">
                  <div class="position-relative">
                    <img :src="c.car && c.car.imageList && c.car.imageList[0] ? c.car.imageList[0] : 'data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iNDAwIiBoZWlnaHQ9IjI4MCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMTAwJSIgaGVpZ2h0PSIxMDAlIiBmaWxsPSIjZTVlN2ViIi8+PHRleHQgeD0iNTAlIiB5PSI1MCUiIGZvbnQtZmFtaWx5PSJBcmlhbCIgZm9udC1zaXplPSIxOCIgZmlsbD0iIzY2NiIgdGV4dC1hbmNob3I9Im1pZGRsZSIgZHk9Ii4zZW0iPuWKoOiAj+WbvueJh088L3RleHQ+PC9zdmc+'" 
                         style="width: 100px; height: 70px; object-fit: cover; border-radius: 4px;">
                    <button class="btn btn-sm btn-danger position-absolute top-0 end-0" 
                            @click="removeCompare(c.carId)">
                      <i class="bi bi-x"></i>
                    </button>
                  </div>
                  <p class="mt-2 mb-0 fw-bold small">
                    {{ c.car && c.car.series ? c.car.series.brand.brandName + ' ' + c.car.series.seriesName : '车辆' }}
                  </p>
                </th>
              </tr>
            </thead>
            <tbody>
              <tr>
                <td class="fw-bold">价格</td>
                <td v-for="c in compares" :key="c.id" class="text-center text-danger fw-bold">
                  ¥{{ c.car ? c.car.carPrice : '-' }}万
                </td>
              </tr>
              <tr>
                <td class="fw-bold">年份</td>
                <td v-for="c in compares" :key="c.id" class="text-center">
                  {{ c.car ? c.car.carYear : '-' }}年
                </td>
              </tr>
              <tr>
                <td class="fw-bold">里程</td>
                <td v-for="c in compares" :key="c.id" class="text-center">
                  {{ c.car ? c.car.carMileage : '-' }}万公里
                </td>
              </tr>
              <tr>
                <td class="fw-bold">车况</td>
                <td v-for="c in compares" :key="c.id" class="text-center">
                  {{ c.car && c.car.conditionDict ? c.car.conditionDict.dictName : '-' }}
                </td>
              </tr>
              <tr>
                <td class="fw-bold">变速箱</td>
                <td v-for="c in compares" :key="c.id" class="text-center">
                  {{ c.car && c.car.gearboxDict ? c.car.gearboxDict.dictName : '-' }}
                </td>
              </tr>
              <tr>
                <td class="fw-bold">驱动方式</td>
                <td v-for="c in compares" :key="c.id" class="text-center">
                  {{ c.car && c.car.driveDict ? c.car.driveDict.dictName : '-' }}
                </td>
              </tr>
              <tr>
                <td class="fw-bold">颜色</td>
                <td v-for="c in compares" :key="c.id" class="text-center">
                  {{ c.car ? c.car.carColor : '-' }}
                </td>
              </tr>
              <tr>
                <td class="fw-bold">操作</td>
                <td v-for="c in compares" :key="c.id" class="text-center">
                  <router-link :to="'/car/' + c.carId" class="btn btn-sm btn-primary">
                    查看详情
                  </router-link>
                </td>
              </tr>
            </tbody>
          </table>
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
const compares = ref([])

onMounted(async () => {
  try {
    const response = await userApi.getCompare()
    if (response.data.code === 200) {
      compares.value = response.data.data || []
    }
  } catch (e) {
    console.error('加载对比列表失败', e)
  } finally {
    loading.value = false
  }
})

const removeCompare = async (carId) => {
  try {
    const response = await userApi.removeCompare(carId)
    if (response.data.code === 200) {
      compares.value = compares.value.filter(c => c.carId !== carId)
    } else {
      alert(response.data.message || '操作失败')
    }
  } catch (e) {
    alert('操作失败')
  }
}
</script>
