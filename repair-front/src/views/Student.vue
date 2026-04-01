<template>
  <div class="page">
    <div class="head">
      <h2>学生报修中心</h2>
      <button @click="logout">退出</button>
    </div>

    <div class="card">
      <h3>我要报修</h3>
      <input v-model="form.equipmentType" placeholder="设备类型" />
      <textarea v-model="form.description" placeholder="故障描述"></textarea>

      <!-- 可选上传图片 -->
      <div style="margin:10px 0">
        <label>上传图片（可选）</label>
        <input type="file" accept="image/*" id="realFileInput" />
      </div>

      <button @click="submitOrder">提交报修单</button>
    </div>

    <div class="card">
      <h3>我的报修单</h3>
      <div class="item" v-for="item in list" :key="item.id">
        <p>设备：{{ item.equipmentType }}</p>
        <p>描述：{{ item.description }}</p>
        <p>状态：{{ item.status === 0 ? '待处理' : item.status === 1 ? '处理中' : '已完成' }}</p>
        <button v-if="item.status === 0" @click="cancel(item.id)">取消</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
const router = useRouter()
const token = localStorage.getItem('token')

const form = ref({
  equipmentType: '',
  description: '',
  image: ''
})
const list = ref([])

// 获取报修单列表
const getList = async () => {
  const res = await fetch('http://localhost:8080/repairOrders', {
    headers: { token }
  })
  const data = await res.json()
  list.value = data.data || []
}
// ==============================================
// 提交报修单（你缺失的核心代码！）
// ==============================================
const submitOrder = async () => {
  // 提交前打印数据，看 image 是否存在
  console.log("提交的数据：", form.value)

  const res = await fetch('http://localhost:8080/repairOrders', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
      token: token
    },
    body: JSON.stringify(form.value)
  })

  const data = await res.json()
  if (data.code === 1) {
    alert("提交成功！")
    // 清空表单
    form.value = {
      equipmentType: '',
      description: '',
      image: ''
    }
    getList() // 刷新列表
  } else {
    alert("提交失败：" + data.msg)
  }
}


const uploadImg = async (e) => {
  const file = e.target.files[0]
  if (!file) return

  const formData = new FormData()
  formData.append('file', file)

  try {
    console.log("开始上传...")
    const res = await fetch('http://localhost:8080/upload', {
      method: 'POST',
      body: formData
    })
    const data = await res.json()
    console.log("上传返回：", data)

    if (data.code === 1) {
      form.value.image = data.data
      alert("上传成功：" + data.data)
    }
  } catch (err) {
    console.error(err)
    alert("上传失败")
  }
}

// ==============================================
// 强制绑定上传事件（解决 @change 不触发问题）
// ==============================================
onMounted(() => {
  const input = document.getElementById('realFileInput')
  if (input) {
    input.onchange = uploadImg
  }
})

// 取消报修单
const cancel = async (id) => {
  const res = await fetch(`http://localhost:8080/repairOrders/{id}`, {
    method: 'DELETE',
    headers: { token }
  })
  const data = await res.json()
  alert(data.code === 1 ? '取消成功' : '取消失败')
  getList()
}

// 退出登录
const logout = () => {
  localStorage.clear()
  router.push('/')
}

onMounted(() => getList())
</script>

<style scoped>
.page { padding: 20px; max-width: 800px; margin: 0 auto; }
.head { display: flex; justify-content: space-between; }
.card { background: white; padding: 20px; border-radius: 8px; margin-top: 20px; }
input, textarea { width: 100%; padding: 10px; margin: 8px 0; box-sizing: border-box; }
.item { padding: 10px; border-bottom: 1px solid #eee; }
</style>