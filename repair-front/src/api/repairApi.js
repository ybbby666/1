import axios from 'axios'

const request = axios.create({
  baseURL: 'http://localhost:8080'
})

// 请求头统一带 token
request.interceptors.request.use(config => {
  const token = localStorage.getItem('token')
  if (token) {
    config.headers.token = token
  }
  return config
})

// 登录
export function loginApi(data) {
  return request.post('/login', data)
}

// 查询报修单列表
export function listOrdersApi(status) {
  return request.get('/repairOrders', {
    params: { status }
  })
}

// 学生新增报修
export function addOrderApi(data) {
  return request.post('/repairOrders/add', data)
}

// 学生取消
export function cancelOrderApi(id) {
  return request.delete('/repairOrders', {
    params: { id }
  })
}

// 管理员删除
export function deleteOrderApi(id) {
  return request.delete('/repairOrders', {
    params: { id }
  })
}

// 修改
export function updateOrderApi(data) {
  return request.post('/repairOrders', data)
}