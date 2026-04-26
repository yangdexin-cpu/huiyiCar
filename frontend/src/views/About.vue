<template>
  <div>
    <Navbar />
    <main class="container my-4">
      <h2 class="mb-4">关于我们</h2>
      <div class="card">
        <div class="card-body">
          <h5 class="card-title">汇易车 - 专业的二手车交易平台</h5>
          <p class="card-text">
            汇易车致力于为用户提供优质、透明、便捷的二手车交易服务。
            我们精选优质二手车源，让您轻松拥有心仪座驾。
          </p>
          <p class="card-text">
            平台特色：
          </p>
          <ul>
            <li>海量优质车源</li>
            <li>透明的车辆信息</li>
            <li>便捷的对比功能</li>
            <li>收藏管理，随时查看</li>
          </ul>
        </div>
      </div>
    </main>
    <Footer />
  </div>
</template>

<script setup>
import Navbar from '@/components/Navbar.vue'
import Footer from '@/components/Footer.vue'
</script>
