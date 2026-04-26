<template>
  <AdminLayout>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>编辑车辆</h2>
      <router-link to="/admin/car/list" class="btn btn-outline-secondary">返回列表</router-link>
    </div>

    <div v-if="loading" class="text-center py-5">
      <div class="spinner-border" role="status">
        <span class="visually-hidden">加载中...</span>
      </div>
    </div>

    <template v-else-if="car">
      <div class="card">
        <div class="card-body">
          <div v-if="message" :class="['alert', isSuccess ? 'alert-success' : 'alert-danger']">
            {{ message }}
          </div>

          <form @submit.prevent="handleSubmit">
            <div class="row">
              <div class="col-md-6 mb-3">
                <label class="form-label">车系 <span class="text-danger">*</span></label>
                <select v-model="form.seriesId" class="form-select" required>
                  <option :value="null">请选择车系</option>
                  <option v-for="s in series" :key="s.seriesId" :value="s.seriesId">
                    {{ s.brand ? s.brand.brandName : '品牌' }} - {{ s.seriesName }}
                  </option>
                </select>
              </div>
              <div class="col-md-6 mb-3">
                <label class="form-label">上牌年份 <span class="text-danger">*</span></label>
                <input type="number" v-model.number="form.carYear" class="form-control" required min="2000" max="2025">
              </div>
            </div>

            <div class="row">
              <div class="col-md-6 mb-3">
                <label class="form-label">行驶里程(万公里) <span class="text-danger">*</span></label>
                <input type="number" v-model.number="form.carMileage" class="form-control" required step="0.01">
              </div>
              <div class="col-md-6 mb-3">
                <label class="form-label">价格(万元) <span class="text-danger">*</span></label>
                <input type="number" v-model.number="form.carPrice" class="form-control" required step="0.01">
              </div>
            </div>

            <div class="row">
              <div class="col-md-6 mb-3">
                <label class="form-label">车况 <span class="text-danger">*</span></label>
                <select v-model="form.conditionDictId" class="form-select" required>
                  <option :value="null">请选择车况</option>
                  <option v-for="d in conditions" :key="d.id" :value="d.id">
                    {{ d.label }}
                  </option>
                </select>
              </div>
              <div class="col-md-6 mb-3">
                <label class="form-label">变速箱 <span class="text-danger">*</span></label>
                <select v-model="form.gearboxDictId" class="form-select" required>
                  <option :value="null">请选择变速箱</option>
                  <option v-for="d in gearboxes" :key="d.id" :value="d.id">
                    {{ d.label }}
                  </option>
                </select>
              </div>
            </div>

            <div class="row">
              <div class="col-md-6 mb-3">
                <label class="form-label">驱动方式 <span class="text-danger">*</span></label>
                <select v-model="form.driveDictId" class="form-select" required>
                  <option :value="null">请选择驱动方式</option>
                  <option v-for="d in drives" :key="d.id" :value="d.id">
                    {{ d.label }}
                  </option>
                </select>
              </div>
              <div class="col-md-6 mb-3">
                <label class="form-label">车身颜色 <span class="text-danger">*</span></label>
                <input type="text" v-model="form.carColor" class="form-control" required>
              </div>
            </div>

            <div class="row">
              <div class="col-md-6 mb-3">
                <label class="form-label">新车指导价(万元)</label>
                <input type="number" v-model.number="form.originalPrice" class="form-control" step="0.01">
              </div>
              <div class="col-md-6 mb-3">
                <label class="form-label">车牌号</label>
                <input type="text" v-model="form.carLicense" class="form-control">
              </div>
            </div>

            <div class="mb-3">
              <label class="form-label">车辆描述</label>
              <textarea v-model="form.carDesc" class="form-control" rows="3"></textarea>
            </div>

            <div class="mb-3">
              <label class="form-label">当前图片</label>
              <div v-if="car.imageList && car.imageList.length > 0" class="d-flex flex-wrap gap-2">
                <img v-for="(img, idx) in car.imageList" :key="idx" 
                     :src="img" style="width: 100px; height: 70px; object-fit: cover; border-radius: 4px;">
              </div>
              <p v-else class="text-muted">暂无图片</p>
            </div>

            <div class="mb-3">
              <label class="form-label">添加新图片</label>
              <input type="file" class="form-control" multiple accept="image/*" @change="handleFileChange">
              <small class="text-muted">可多选，支持 jpg、png、webp 格式</small>
            </div>

            <div class="mb-3">
              <label class="form-label">在售状态</label>
              <div class="form-check">
                <input class="form-check-input" type="radio" v-model.number="form.isOnSale" :value="1" id="onSale">
                <label class="form-check-label" for="onSale">在售</label>
              </div>
              <div class="form-check">
                <input class="form-check-input" type="radio" v-model.number="form.isOnSale" :value="0" id="offSale">
                <label class="form-check-label" for="offSale">下架</label>
              </div>
            </div>

            <div class="d-flex gap-2">
              <button type="submit" class="btn btn-primary" :disabled="saving">
                <span v-if="saving" class="spinner-border spinner-border-sm me-2"></span>
                保存
              </button>
              <router-link to="/admin/car/list" class="btn btn-outline-secondary">取消</router-link>
            </div>
          </form>
        </div>
      </div>
    </template>

    <div v-else class="text-center py-5">
      <i class="bi bi-exclamation-circle fs-1 text-muted mb-3"></i>
      <p class="text-muted">车辆不存在或已删除</p>
      <router-link to="/admin/car/list" class="btn btn-primary">返回列表</router-link>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import AdminLayout from '@/components/AdminLayout.vue'

const route = useRoute()
const router = useRouter()
const loading = ref(true)
const saving = ref(false)
const message = ref('')
const isSuccess = ref(false)
const car = ref(null)
const series = ref([])
const conditions = ref([])
const gearboxes = ref([])
const drives = ref([])
const selectedFiles = ref([])

const form = reactive({
  seriesId: null,
  carYear: new Date().getFullYear(),
  carMileage: 0,
  carPrice: 0,
  originalPrice: null,
  conditionDictId: null,
  gearboxDictId: null,
  driveDictId: null,
  carColor: '',
  carLicense: '',
  carDesc: '',
  isOnSale: 1
})

onMounted(async () => {
  try {
    const [seriesRes, conditionsRes, gearboxesRes, drivesRes] = await Promise.all([
      fetch('/api/admin/series/all', { credentials: 'include' }),
      fetch('/api/admin/dictionary/type/car_condition', { credentials: 'include' }),
      fetch('/api/admin/dictionary/type/gearbox', { credentials: 'include' }),
      fetch('/api/admin/dictionary/type/drive', { credentials: 'include' })
    ])
    
    const seriesData = await seriesRes.json()
    if (seriesData.code === 200) series.value = seriesData.data || []
    
    const conditionsData = await conditionsRes.json()
    if (conditionsData.code === 200) conditions.value = conditionsData.data || []
    
    const gearboxesData = await gearboxesRes.json()
    if (gearboxesData.code === 200) gearboxes.value = gearboxesData.data || []
    
    const drivesData = await drivesRes.json()
    if (drivesData.code === 200) drives.value = drivesData.data || []

    const carId = route.params.id
    if (carId) {
      const carRes = await fetch(`/api/admin/car/detail/${carId}`, { credentials: 'include' })
      const carData = await carRes.json()
      if (carData.code === 200 && carData.data) {
        car.value = carData.data
        form.seriesId = car.value.seriesId
        form.carYear = car.value.carYear
        form.carMileage = car.value.carMileage
        form.carPrice = car.value.carPrice
        form.originalPrice = car.value.originalPrice
        form.conditionDictId = car.value.conditionDictId
        form.gearboxDictId = car.value.gearboxDictId
        form.driveDictId = car.value.driveDictId
        form.carColor = car.value.carColor || ''
        form.carLicense = car.value.carLicense || ''
        form.carDesc = car.value.carDesc || ''
        form.isOnSale = car.value.isOnSale
      }
    }
  } catch (e) {
    console.error('加载数据失败', e)
  } finally {
    loading.value = false
  }
})

const handleFileChange = (e) => {
  selectedFiles.value = Array.from(e.target.files)
}

const handleSubmit = async () => {
  if (!form.seriesId || !form.carYear || !form.carPrice) {
    message.value = '请填写必填项'
    isSuccess.value = false
    return
  }

  saving.value = true
  message.value = ''

  try {
    const formData = new FormData()
    formData.append('carId', route.params.id)
    formData.append('seriesId', form.seriesId)
    formData.append('carYear', form.carYear)
    formData.append('carMileage', form.carMileage)
    formData.append('conditionDictId', form.conditionDictId)
    formData.append('gearboxDictId', form.gearboxDictId)
    formData.append('driveDictId', form.driveDictId)
    formData.append('carPrice', form.carPrice)
    if (form.originalPrice) formData.append('originalPrice', form.originalPrice)
    formData.append('carColor', form.carColor)
    if (form.carLicense) formData.append('carLicense', form.carLicense)
    if (form.carDesc) formData.append('carDesc', form.carDesc)
    formData.append('isOnSale', form.isOnSale)

    selectedFiles.value.forEach(file => {
      formData.append('images', file)
    })

    const response = await fetch('/api/admin/car/edit', {
      method: 'POST',
      credentials: 'include',
      body: formData
    })

    const data = await response.json()
    
    if (data.code === 200) {
      message.value = '保存成功，即将跳转到列表页...'
      isSuccess.value = true
      setTimeout(() => {
        router.push('/admin/car/list')
      }, 1500)
    } else {
      message.value = data.message || '保存失败'
      isSuccess.value = false
    }
  } catch (e) {
    message.value = '保存失败，请检查网络连接'
    isSuccess.value = false
  } finally {
    saving.value = false
  }
}
</script>
