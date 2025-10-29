import { createRouter, createWebHistory } from 'vue-router'
import MenuManagement from '../views/MenuManagement.vue'
import RandomMenu from '../views/RandomMenu.vue'

const routes = [
  {
    path: '/',
    name: 'MenuManagement',
    component: MenuManagement
  },
  {
    path: '/random',
    name: 'RandomMenu',
    component: RandomMenu
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router