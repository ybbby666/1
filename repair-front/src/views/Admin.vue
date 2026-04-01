<template>
  <div class="admin-container">
    <div class="header">
      <h1>🏠 宿舍报修管理后台</h1>
      <button @click="logout" class="logout-btn">退出登录</button>
    </div>

    <!-- 筛选栏 -->
    <div class="filter-card">
      <label>筛选状态：</label>
      <select v-model="statusFilter" @change="getOrderList">
        <option value="">全部</option>
        <option value="0">待处理</option>
        <option value="1">处理中</option>
        <option value="2">已完成</option>
      </select>
    </div>

    <!-- 订单列表 -->
    <div class="list-card">
      <h3>所有报修单（{{ list.length }}）</h3>
      
      <div v-if="list.length === 0" class="empty">
        <p>暂无报修单</p>
      </div>

      <div v-for="item in list" :key="item.id" class="order-item">
        <div class="order-info">
          <p><strong>ID:</strong> {{ item.id }}</p>
          <p><strong>学生ID:</strong> {{ item.userId }}</p>
          <p><strong>设备:</strong> {{ item.equipmentType }}</p>
          <p><strong>描述:</strong> {{ item.description }}</p>
          <p><strong>宿舍楼:</strong> {{ item.dormBuilding }}</p>
          <p><strong>宿舍房间:</strong> {{ item.dormRoom }}</p>

        
          <p><strong>报修图片：</strong></p>
          <img 
            v-if="item.image" 
            :src="`http://localhost:8080/images/${item.image}`" 
            style="width:200px;height:auto; cursor: pointer; border: 1px solid #eee;"
            @click="previewImg(item.image)"
          >
          <span v-else>无图片</span>
        </div>

        <div class="order-actions">
          <!-- 状态修改 -->
          <div class="status-select">
            <select v-model="item.status" @change="updateStatus(item)">
              <option :value="0">待处理</option>
              <option :value="1">处理中</option>
              <option :value="2">已完成</option>
            </select>
          </div>

          <!-- 删除按钮 -->
          <button @click="deleteOrder(item.id)" class="delete-btn">删除</button>
        </div>
      </div>
    </div>

    <!-- 简易图片预览弹窗 -->
    <div v-if="previewUrl" class="preview-modal" @click="previewUrl = null">
      <img :src="`http://localhost:8080/images/${previewUrl}`" alt="预览">
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
const router = useRouter()

const token = localStorage.getItem('token')
const list = ref([])
const statusFilter = ref('')
const previewUrl = ref(null)

// 获取所有报修单
const getOrderList = async () => {
  try {
    let url = 'http://localhost:8080/repairOrders'
    if (statusFilter.value) {
      url += `?status=${statusFilter.value}`
    }

    const res = await fetch(url, {
      headers: { token: token }
    })
    const data = await res.json()
    if (data.code === 1) {
      list.value = data.data
    } else {
      alert('获取数据失败')
    }
  } catch (err) {
    console.error('获取订单失败:', err)
    alert('网络异常')
  }
}

// 修改状态
const updateStatus = async (item) => {
  try {
    const res = await fetch('http://localhost:8080/repairOrders', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        token: token
      },
      body: JSON.stringify(item)
    })
    const data = await res.json()
    if (data.code === 1) {
      alert('状态更新成功')
    } else {
      alert('更新失败')
    }
  } catch (err) {
    console.error(err)
    alert('请求异常')
  }
}

// 删除订单
const deleteOrder = async (id) => {
  if (!window.confirm('确定要删除这张报修单吗？此操作不可恢复！')) {
    return
  }

  try {
    const res = await fetch(`http://localhost:8080/repairOrders/{id}`, {
      method: 'DELETE',
      headers: { token: token }
    })
    const data = await res.json()
    if (data.code === 1) {
      alert('删除成功')
      getOrderList()
    } else {
      alert(data.msg || '删除失败')
    }
  } catch (err) {
    console.error(err)
    alert('删除异常')
  }
}

// 退出登录
const logout = () => {
  localStorage.clear()
  router.push('/')
}

// 图片预览
const previewImg = (url) => {
  previewUrl.value = url
}

onMounted(() => {
  getOrderList()
})
</script>

<style scoped>
.admin-container {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

h1 {
  color: #333;
}

.logout-btn {
  padding: 8px 16px;
  background: #f56c6c;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.filter-card {
  background: white;
  padding: 15px 20px;
  border-radius: 8px;
  margin-bottom: 20px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.08);
}

.filter-card select {
  padding: 6px 12px;
  margin-left: 10px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
}

.list-card {
  background: white;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.08);
}

.order-item {
  display: flex;
  justify-content: space-between;
  padding: 15px;
  border-bottom: 1px solid #eee;
}

.order-info {
  flex: 1;
}

.order-info p {
  margin: 5px 0;
  color: #666;
}

.order-actions {
  display: flex;
  flex-direction: column;
  gap: 10px;
  align-items: flex-end;
}

.status-select select {
  padding: 6px 12px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
}

.delete-btn {
  padding: 6px 12px;
  background: #f56c6c;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.empty {
  text-align: center;
  padding: 40px;
  color: #999;
}

.preview-modal {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0,0,0,0.7);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 9999;
}

.preview-modal img {
  max-width: 90%;
  max-height: 90%;
}
</style>