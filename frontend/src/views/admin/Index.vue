<template>
  <AdminLayout>
    <h2 class="mb-4">管理后台</h2>
    
    <div class="row">
      <div class="col-md-3 mb-4">
        <div class="card text-white bg-primary">
          <div class="card-body">
            <div class="d-flex justify-content-between align-items-center">
              <div>
                <h5 class="card-title">车辆管理</h5>
                <p class="card-text">管理所有车辆信息</p>
              </div>
              <i class="bi bi-car-front fs-1"></i>
            </div>
          </div>
          <div class="card-footer">
            <router-link to="/admin/car/list" class="text-white text-decoration-none">
              进入管理 <i class="bi bi-arrow-right"></i>
            </router-link>
          </div>
        </div>
      </div>
      
      <div class="col-md-3 mb-4">
        <div class="card text-white bg-success">
          <div class="card-body">
            <div class="d-flex justify-content-between align-items-center">
              <div>
                <h5 class="card-title">品牌管理</h5>
                <p class="card-text">管理汽车品牌</p>
              </div>
              <i class="bi bi-tags fs-1"></i>
            </div>
          </div>
          <div class="card-footer">
            <router-link to="/admin/brand/list" class="text-white text-decoration-none">
              进入管理 <i class="bi bi-arrow-right"></i>
            </router-link>
          </div>
        </div>
      </div>
      
      <div class="col-md-3 mb-4">
        <div class="card text-white bg-warning">
          <div class="card-body">
            <div class="d-flex justify-content-between align-items-center">
              <div>
                <h5 class="card-title">用户管理</h5>
                <p class="card-text">管理注册用户</p>
              </div>
              <i class="bi bi-people fs-1"></i>
            </div>
          </div>
          <div class="card-footer">
            <router-link to="/admin/user/list" class="text-white text-decoration-none">
              进入管理 <i class="bi bi-arrow-right"></i>
            </router-link>
          </div>
        </div>
      </div>
      
      <div class="col-md-3 mb-4">
        <div class="card text-white bg-info">
          <div class="card-body">
            <div class="d-flex justify-content-between align-items-center">
              <div>
                <h5 class="card-title">数据字典</h5>
                <p class="card-text">管理系统字典</p>
              </div>
              <i class="bi bi-book fs-1"></i>
            </div>
          </div>
          <div class="card-footer">
            <router-link to="/admin/dictionary/list" class="text-white text-decoration-none">
              进入管理 <i class="bi bi-arrow-right"></i>
            </router-link>
          </div>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup>
import AdminLayout from '@/components/AdminLayout.vue'
</script>
