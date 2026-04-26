import request from './request'

export const adminApi = {
  login(username, password) {
    const form = new URLSearchParams()
    form.append('username', username)
    form.append('password', password)
    return request.post('/admin/login', form)
  },
  
  logout() {
    return request.get('/admin/logout')
  },
  
  getCurrentAdmin() {
    return request.get('/admin/current')
  },
  
  getCarList(params) {
    return request.get('/admin/car/list', { params })
  },
  
  getCarById(id) {
    return request.get(`/admin/car/edit/${id}`)
  },
  
  addCar(data) {
    return request.post('/admin/car/add', data, {
      headers: { 'Content-Type': 'multipart/form-data' }
    })
  },
  
  updateCar(data) {
    return request.post('/admin/car/update', data, {
      headers: { 'Content-Type': 'multipart/form-data' }
    })
  },
  
  deleteCar(carId) {
    const form = new URLSearchParams()
    form.append('carId', carId)
    return request.post('/admin/car/delete', form)
  },
  
  getBrandList(params) {
    return request.get('/admin/brand/list', { params })
  },
  
  getBrandById(id) {
    return request.get(`/admin/brand/edit/${id}`)
  },
  
  addBrand(data) {
    return request.post('/admin/brand/add', data, {
      headers: { 'Content-Type': 'multipart/form-data' }
    })
  },
  
  updateBrand(data) {
    return request.post('/admin/brand/update', data, {
      headers: { 'Content-Type': 'multipart/form-data' }
    })
  },
  
  deleteBrand(brandId) {
    const form = new URLSearchParams()
    form.append('brandId', brandId)
    return request.post('/admin/brand/delete', form)
  },
  
  getSeriesList(params) {
    return request.get('/admin/series/list', { params })
  },
  
  getSeriesById(id) {
    return request.get(`/admin/series/edit/${id}`)
  },
  
  addSeries(data) {
    const form = new URLSearchParams()
    form.append('brandId', data.brandId)
    form.append('seriesName', data.seriesName)
    return request.post('/admin/series/add', form)
  },
  
  updateSeries(data) {
    const form = new URLSearchParams()
    form.append('seriesId', data.seriesId)
    form.append('brandId', data.brandId)
    form.append('seriesName', data.seriesName)
    return request.post('/admin/series/update', form)
  },
  
  deleteSeries(seriesId) {
    const form = new URLSearchParams()
    form.append('seriesId', seriesId)
    return request.post('/admin/series/delete', form)
  },
  
  getUserList(params) {
    return request.get('/admin/user/list', { params })
  },
  
  toggleUserStatus(userId) {
    const form = new URLSearchParams()
    form.append('userId', userId)
    return request.post('/admin/user/toggle', form)
  },
  
  getAdminList(params) {
    return request.get('/admin/admin/list', { params })
  },
  
  addAdmin(data) {
    const form = new URLSearchParams()
    form.append('username', data.username)
    form.append('password', data.password)
    return request.post('/admin/admin/add', form)
  },
  
  updateAdmin(data) {
    const form = new URLSearchParams()
    form.append('id', data.id)
    form.append('username', data.username)
    if (data.password) form.append('password', data.password)
    return request.post('/admin/admin/update', form)
  },
  
  deleteAdmin(id) {
    const form = new URLSearchParams()
    form.append('id', id)
    return request.post('/admin/admin/delete', form)
  },
  
  getDictionaryList(params) {
    return request.get('/admin/dictionary/list', { params })
  },
  
  getDictionaryById(id) {
    return request.get(`/admin/dictionary/edit/${id}`)
  },
  
  addDictionary(data) {
    const form = new URLSearchParams()
    form.append('dictType', data.dictType)
    form.append('dictName', data.dictName)
    form.append('dictValue', data.dictValue)
    return request.post('/admin/dictionary/add', form)
  },
  
  updateDictionary(data) {
    const form = new URLSearchParams()
    form.append('dictId', data.dictId)
    form.append('dictType', data.dictType)
    form.append('dictName', data.dictName)
    form.append('dictValue', data.dictValue)
    return request.post('/admin/dictionary/update', form)
  },
  
  deleteDictionary(dictId) {
    const form = new URLSearchParams()
    form.append('dictId', dictId)
    return request.post('/admin/dictionary/delete', form)
  },
  
  getFavoriteList(params) {
    return request.get('/admin/favorite/list', { params })
  },
  
  getAllBrands() {
    return request.get('/admin/brand/all')
  },
  
  getAllSeries() {
    return request.get('/admin/series/all')
  },
  
  getDictionaryByType(type) {
    return request.get(`/admin/dictionary/type/${type}`)
  }
}
