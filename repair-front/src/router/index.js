import { createRouter, createWebHistory } from 'vue-router'
import Login from '../views/Login.vue'
import Student from '../views/Student.vue'
import Admin from '../views/Admin.vue'

const routes = [
  { path: '/', component: Login },
  { path: '/student', component: Student },
  { path: '/admin', component: Admin },
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router