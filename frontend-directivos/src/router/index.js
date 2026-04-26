import { createRouter, createWebHistory } from 'vue-router'
// Importamos la vista que creamos
import DashboardDirectivo from '../views/DashboardDirectivo.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      // Cuando entremos a la raíz de la página (/)
      path: '/',
      name: 'dashboard',
      // Mostramos nuestro componente
      component: DashboardDirectivo
    }
  ],
})

export default router