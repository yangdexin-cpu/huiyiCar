<template>
  <AdminLayout>
    <div class="text-center py-5">
      <i class="bi bi-tools fs-1 text-muted mb-3"></i>
      <h3 class="text-muted">页面开发中</h3>
      <p class="text-muted mb-4">该页面正在开发中，敬请期待...</p>
      <router-link to="/admin/car/list" class="btn btn-primary">返回车辆管理</router-link>
    </div>
  </AdminLayout>
</template>

<script setup>
import AdminLayout from '@/components/AdminLayout.vue'
</script>
