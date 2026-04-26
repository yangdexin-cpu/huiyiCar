<template>
  <AdminLayout>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>管理员管理</h2>
      <router-link to="/admin/admin/add" class="btn btn-primary">
        <i class="bi bi-plus-circle me-1"></i>添加管理员
      </router-link>
    </div>

    <div class="card mb-4">
      <div class="card-body">
        <form @submit.prevent="searchAdmins" class="row g-3">
          <div class="col-md-4">
            <input type="text" v-model="keyword" class="form-control" placeholder="搜索用户名/姓名">
          </div>
          <div class="col-md-4">
            <select v-model="status" class="form-select">
              <option :value="null">全部状态</option>
              <option :value="1">正常</option>
              <option :value="0">禁用</option>
            </select>
          </div>
          <div class="col-md-4">
            <button type="submit" class="btn btn-primary me-2">搜索</button>
            <button type="button" class="btn btn-outline-secondary" @click="resetSearch">重置</button>
          </div>
        </form>
      </div>
    </div>

    <div class="card">
      <div class="card-body">
        <div class="table-responsive">
          <table class="table table-hover">
            <thead>
              <tr>
                <th>ID</th>
                <th>用户名</th>
                <th>姓名</th>
                <th>手机号</th>
                <th>创建时间</th>
                <th>状态</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="admin in adminList" :key="admin.id">
                <td>{{ admin.id }}</td>
                <td>{{ admin.username }}</td>
                <td>{{ admin.name }}</td>
                <td>{{ admin.phone || '-' }}</td>
                <td>{{ formatDate(admin.createTime) }}</td>
                <td>
                  <span class="badge" :class="admin.status === 1 ? 'bg-success' : 'bg-danger'">
                    {{ admin.status === 1 ? '正常' : '禁用' }}
                  </span>
                </td>
                <td>
                  <router-link :to="'/admin/admin/edit/' + admin.id" class="btn btn-sm btn-outline-primary me-1">
                    编辑
                  </router-link>
                  <button v-if="admin.status === 1" class="btn btn-sm btn-outline-warning me-1" @click="toggleStatus(admin, 0)">
                    禁用
                  </button>
                  <button v-else class="btn btn-sm btn-outline-success me-1" @click="toggleStatus(admin, 1)">
                    启用
                  </button>
                  <button class="btn btn-sm btn-outline-danger" @click="deleteAdmin(admin)">
                    删除
                  </button>
                </td>
              </tr>
              <tr v-if="adminList.length === 0">
                <td colspan="7" class="text-center text-muted py-4">暂无数据</td>
              </tr>
            </tbody>
          </table>
        </div>

        <div v-if="pageInfo && pageInfo.pages > 1" class="d-flex justify-content-center mt-3">
          <nav>
            <ul class="pagination">
              <li class="page-item" :class="{ disabled: pageInfo.pageNum === 1 }">
                <a class="page-link" href="#" @click.prevent="loadAdmins(pageInfo.pageNum - 1)">上一页</a>
              </li>
              <li v-for="page in pageInfo.navigatepageNums" :key="page" class="page-item" :class="{ active: page === pageInfo.pageNum }">
                <a class="page-link" href="#" @click.prevent="loadAdmins(page)">{{ page }}</a>
              </li>
              <li class="page-item" :class="{ disabled: pageInfo.pageNum === pageInfo.pages }">
                <a class="page-link" href="#" @click.prevent="loadAdmins(pageInfo.pageNum + 1)">下一页</a>
              </li>
            </ul>
          </nav>
        </div>
      </div>
    </div>
  </AdminLayout>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import AdminLayout from '@/components/AdminLayout.vue'

const router = useRouter()
const keyword = ref('')
const status = ref(null)
const adminList = ref([])
const pageInfo = ref(null)

const formatDate = (dateStr) => {
  if (!dateStr) return '-'
  return new Date(dateStr).toLocaleString('zh-CN')
}

const loadAdmins = async (page = 1) => {
  try {
    const params = new URLSearchParams()
    params.append('pageNum', page)
    params.append('pageSize', 10)
    if (keyword.value) params.append('keyword', keyword.value)
    if (status.value !== null) params.append('status', status.value)
    
    const response = await fetch('/api/admin/admin/list?' + params.toString(), { credentials: 'include' })
    const data = await response.json()
    
    if (data.code === 200) {
      pageInfo.value = data.data.pageInfo
      adminList.value = pageInfo.value.list || []
    } else if (data.code === 401) {
      router.push('/admin/login')
    }
  } catch (e) {
    console.error('加载管理员列表失败', e)
  }
}

onMounted(() => {
  loadAdmins()
})

const searchAdmins = () => {
  loadAdmins(1)
}

const resetSearch = () => {
  keyword.value = ''
  status.value = null
  loadAdmins(1)
}

const toggleStatus = async (admin, newStatus) => {
  const action = newStatus === 1 ? '启用' : '禁用'
  if (!confirm(`确定要${action}该管理员吗？`)) return
  
  try {
    const form = new URLSearchParams()
    form.append('id', admin.id)
    form.append('status', newStatus)
    
    const response = await fetch('/api/admin/admin/updateStatus', {
      method: 'POST',
      credentials: 'include',
      headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
      body: form
    })
    const data = await response.json()
    
    if (data.code === 200) {
      alert(`${action}成功`)
      loadAdmins()
    } else {
      alert(data.message || '操作失败')
    }
  } catch (e) {
    alert('操作失败')
  }
}

const deleteAdmin = async (admin) => {
  if (!confirm('确定要删除该管理员吗？')) return
  
  try {
    const form = new URLSearchParams()
    form.append('id', admin.id)
    
    const response = await fetch('/api/admin/admin/delete', {
      method: 'POST',
      credentials: 'include',
      headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
      body: form
    })
    const data = await response.json()
    
    if (data.code === 200) {
      alert('删除成功')
      loadAdmins()
    } else {
      alert(data.message || '删除失败')
    }
  } catch (e) {
    alert('删除失败')
  }
}
</script>
