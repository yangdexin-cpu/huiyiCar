import request from './request'

export const carApi = {
  getIndex() {
    return request.get('/')
  },
  
  getCars(params) {
    return request.get('/cars', { params })
  },
  
  getCarDetail(id) {
    return request.get(`/car/${id}`)
  },
  
  getBrands() {
    return request.get('/brands')
  },
  
  getBrandCars(brandId) {
    return request.get(`/brand/${brandId}`)
  },
  
  getSeriesCars(seriesId) {
    return request.get(`/series/${seriesId}`)
  },
  
  getAbout() {
    return request.get('/about')
  }
}
