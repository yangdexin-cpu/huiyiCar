import request from './request'

export const userApi = {
  login(phone, password) {
    const form = new URLSearchParams()
    form.append('phone', phone)
    form.append('password', password)
    return request.post('/user/login', form)
  },
  
  register(phone, password, nickname) {
    const form = new URLSearchParams()
    form.append('phone', phone)
    form.append('password', password)
    form.append('nickname', nickname)
    return request.post('/user/register', form)
  },
  
  logout() {
    return request.get('/user/logout')
  },
  
  getCurrentUser() {
    return request.get('/user/current')
  },
  
  updateProfile(data) {
    const form = new URLSearchParams()
    if (data.nickname) form.append('nickname', data.nickname)
    if (data.password) form.append('password', data.password)
    if (data.oldPassword) form.append('oldPassword', data.oldPassword)
    return request.post('/user/update', form)
  },
  
  getFavorites() {
    return request.get('/user/favorites')
  },
  
  addFavorite(carId) {
    const form = new URLSearchParams()
    form.append('carId', carId)
    return request.post('/user/favorite/add', form)
  },
  
  removeFavorite(carId) {
    const form = new URLSearchParams()
    form.append('carId', carId)
    return request.post('/user/favorite/remove', form)
  },
  
  getHistory() {
    return request.get('/user/history')
  },
  
  removeHistory(carId) {
    const form = new URLSearchParams()
    form.append('carId', carId)
    return request.post('/user/history/remove', form)
  },
  
  clearHistory() {
    return request.post('/user/history/clear')
  },
  
  getCompare() {
    return request.get('/user/compare')
  },
  
  addCompare(carId) {
    const form = new URLSearchParams()
    form.append('carId', carId)
    return request.post('/user/compare/add', form)
  },
  
  removeCompare(carId) {
    const form = new URLSearchParams()
    form.append('carId', carId)
    return request.post('/user/compare/remove', form)
  }
}
