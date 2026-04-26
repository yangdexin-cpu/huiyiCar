<template>
  <AdminLayout>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>添加车辆</h2>
      <router-link to="/admin/car/list" class="btn btn-outline-secondary">返回列表</router-link>
    </div>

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
              <input type="text" v-model="form.carColor" class="form-control" required placeholder="如：白色、黑色">
            </div>
          </div>

          <div class="row">
            <div class="col-md-6 mb-3">
              <label class="form-label">新车指导价(万元)</label>
              <input type="number" v-model.number="form.originalPrice" class="form-control" step="0.01">
            </div>
            <div class="col-md-6 mb-3">
              <label class="form-label">车牌号</label>
              <input type="text" v-model="form.carLicense" class="form-control" placeholder="选填">
            </div>
          </div>

          <div class="mb-3">
            <label class="form-label">车辆描述</label>
            <textarea v-model="form.carDesc" class="form-control" rows="3" placeholder="详细描述车辆状况..."></textarea>
          </div>

          <div class="mb-3">
            <label class="form-label">车辆图片</label>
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
            <button type="submit" class="btn btn-primary" :disabled="loading">
              <span v-if="loading" class="spinner-border spinner-border-sm me-2"></span>
              保存
            </button>
            <router-link to="/admin/car/list" class="btn btn-outline-secondary">取消</router-link>
          </div>
        </form>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import AdminLayout from '@/components/AdminLayout.vue'

const router = useRouter()
const loading = ref(false)
const message = ref('')
const isSuccess = ref(false)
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
  } catch (e) {
    console.error('加载数据失败', e)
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

  loading.value = true
  message.value = ''

  try {
    const formData = new FormData()
    formData.append('seriesId', form.seriesId)
    formData.append('carYear', form.carYear)
    formData.append('carMileage', form.carMileage)
    formData.append('conditionDictId', form.conditionDictId || 1)
    formData.append('gearboxDictId', form.gearboxDictId || 4)
    formData.append('driveDictId', form.driveDictId || 7)
    formData.append('carPrice', form.carPrice)
    if (form.originalPrice) formData.append('originalPrice', form.originalPrice)
    formData.append('carColor', form.carColor)
    if (form.carLicense) formData.append('carLicense', form.carLicense)
    if (form.carDesc) formData.append('carDesc', form.carDesc)
    formData.append('isOnSale', form.isOnSale)

    selectedFiles.value.forEach(file => {
      formData.append('images', file)
    })

    const response = await fetch('/api/admin/car/add', {
      method: 'POST',
      credentials: 'include',
      body: formData
    })

    const data = await response.json()
    
    if (data.code === 200) {
      message.value = '添加成功，即将跳转到列表页...'
      isSuccess.value = true
      setTimeout(() => {
        router.push('/admin/car/list')
      }, 1500)
    } else {
      message.value = data.message || '添加失败'
      isSuccess.value = false
    }
  } catch (e) {
    message.value = '添加失败，请检查网络连接'
    isSuccess.value = false
  } finally {
    loading.value = false
  }
}
</script>
