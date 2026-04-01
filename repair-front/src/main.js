import { createApp } from 'vue'
import App from './App.vue'
import router from './router' // 必须导入路由

const app = createApp(App)
app.use(router) // 必须 use 路由
app.mount('#app')