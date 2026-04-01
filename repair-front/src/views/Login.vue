<template>
  <div class="box">
    <h1>{{ isRegister ? '注册' : '登录' }}</h1>

    <input v-model="form.account" placeholder="账号" />

    <!-- 🔥 只有注册时才显示用户名 -->
    <input v-if="isRegister" v-model="form.username" placeholder="用户名（昵称）" />

    <input v-model="form.password" placeholder="密码" type="password" />

    <!-- 注册时显示 -->
    <template v-if="isRegister">
      <input v-model="form.confirmPwd" placeholder="确认密码" type="password" />

      <select v-model="form.role" @change="clearDorm">
        <option :value="1">学生</option>
        <option :value="2">管理员</option>
      </select>

      <!-- 只有学生才显示 宿舍楼 + 房间号 -->
      <template v-if="form.role === 1">
        <input v-model="form.dormBuilding" placeholder="宿舍楼（如：A栋）" />
        <input v-model="form.dormRoom" placeholder="房间号（如：302）" />
      </template>
    </template>

    <button @click="isRegister ? register() : login()">
      {{ isRegister ? '注册' : '登录' }}
    </button>

    <p class="toggle" @click="isRegister = !isRegister">
      {{ isRegister ? '已有账号？去登录' : '没有账号？去注册' }}
    </p>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
const router = useRouter()

const isRegister = ref(false)

const form = ref({
  account: '',
  username: '', // 用户名
  password: '',
  confirmPwd: '',
  role: 1,
  dormBuilding: '',
  dormRoom: ''
})

// 切换角色时清空宿舍信息
const clearDorm = () => {
  form.value.dormBuilding = ''
  form.value.dormRoom = ''
}

// ======================
// 登录（只传账号+密码）
// ======================
const login = async () => {
  try {
    const res = await fetch("http://localhost:8080/login", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        account: form.value.account,
        password: form.value.password
      })
    })
    const data = await res.json()

    if (data.code === 1) {
      localStorage.setItem("token", data.data.token)
      const role = data.data.role

      if (role === 1) {
        router.push('/student')
      } else {
        router.push('/admin')
      }
    } else {
      alert("登录失败：" + data.msg)
    }
  } catch (e) {
    alert("网络错误")
  }
}

// ======================
// 注册（包含用户名）
// ======================
const register = async () => {
  if (form.password !== form.confirmPwd) {
    alert("两次密码不一致！")
    return
  }

  try {
    const res = await fetch("http://localhost:8080/users", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(form.value)
    })

    const data = await res.json()
    if (data.code === 1) {
      alert("注册成功！请登录")
      isRegister.value = false
    } else {
      alert("注册失败：" + data.msg)
    }
  } catch (e) {
    alert("网络异常")
  }
}
</script>

<style scoped>
.box {
  width: 400px;
  margin: 100px auto;
  padding: 30px;
  background: white;
  border-radius: 10px;
  text-align: center;
}
input, select {
  width: 100%;
  padding: 10px;
  margin: 10px 0;
  box-sizing: border-box;
}
button {
  width: 100%;
  padding: 10px;
  background: #409eff;
  color: white;
  border: none;
  border-radius: 4px;
}
.toggle {
  margin-top: 15px;
  color: #409eff;
  cursor: pointer;
}
</style>