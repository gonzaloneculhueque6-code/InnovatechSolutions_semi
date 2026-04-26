import { createRouter, createWebHistory } from 'vue-router'
import DashboardOperativo from '../views/DashboardOperativo.vue'
import ProyectoList from '../views/proyectos/ProyectosList.vue'

const routes = [
  {
    path: '/',
    component: DashboardOperativo
  },
  {
    path: '/proyectos',
    component: ProyectoList
  }
]

export default createRouter({
  history: createWebHistory(),
  routes
})