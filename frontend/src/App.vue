<template>
  <router-view />
</template>

<script setup>
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
}

.navbar-brand { 
  font-weight: bold; 
}

.car-card { 
  transition: transform 0.2s; 
}

.car-card:hover { 
  transform: translateY(-5px); 
}

.stats-card {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 12px;
  padding: 20px;
  color: white;
  text-align: center;
}

.stats-icon {
  font-size: 2.5rem;
  margin-bottom: 10px;
}

.stats-number {
  font-size: 2rem;
  font-weight: bold;
}

.brand-card {
  transition: transform 0.2s, box-shadow 0.2s;
}

.brand-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 20px rgba(0,0,0,0.1);
}

.sidebar {
  min-height: 100vh;
  background-color: #343a40;
}

.sidebar .nav-link {
  color: rgba(255,255,255,0.8);
  padding: 12px 20px;
}

.sidebar .nav-link:hover,
.sidebar .nav-link.active {
  background-color: #495057;
  color: white;
}

.carousel-item img {
  height: 420px;
  object-fit: cover;
  border-radius: 8px;
}

.page-item.active .page-link {
  background-color: #0d6efd;
  border-color: #0d6efd;
}
</style>
