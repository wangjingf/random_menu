import axios from 'axios'

const API_BASE_URL = 'http://localhost:12001/api'

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
})

export const menuApi = {
  // 获取所有菜单
  getAllMenus() {
    return api.get('/menus')
  },

  // 根据类型获取菜单
  getMenusByType(type) {
    return api.get(`/menus/type/${type}`)
  },

  // 添加菜单
  addMenu(menu) {
    return api.post('/menus', menu)
  },

  // 删除菜单
  deleteMenu(id) {
    return api.delete(`/menus/${id}`)
  },

  // 生成随机菜单
  generateRandomMenu() {
    return api.get('/menus/random/daily')
  }
}

export default api