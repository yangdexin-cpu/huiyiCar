<template>
  <div>
    <Navbar />
    
    <main class="container my-4">
      <h2 class="mb-4">品牌列表</h2>
      
      <div class="row">
        <div v-for="brand in brands" :key="brand.brandId" class="col-md-3 col-sm-4 col-6 mb-4">
          <router-link :to="'/brand/' + brand.brandId" class="text-decoration-none">
            <div class="card brand-card h-100">
              <img :src="brand.brandLogo" class="card-img-top" alt="品牌Logo" style="height: 100px; object-fit: contain; padding: 10px;">
              <div class="card-body p-2 text-center">
                <h6 class="card-title mb-0">{{ brand.brandName }}</h6>
              </div>
            </div>
          </router-link>
        </div>
      </div>
    </main>
    
    <Footer />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import Navbar from '@/components/Navbar.vue'
import Footer from '@/components/Footer.vue'
import { carApi } from '@/api/car'

const brands = ref([])

onMounted(async () => {
  try {
    const response = await carApi.getBrands()
    if (response.data.code === 200) {
      brands.value = response.data.data || []
    }
  } catch (e) {
    console.error('加载品牌列表失败', e)
  }
})
</script>
