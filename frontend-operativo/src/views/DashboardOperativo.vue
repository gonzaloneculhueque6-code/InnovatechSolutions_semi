<template>
  <div class="operativo-container">
    <nav class="navbar">
      <div class="brand">
        <span class="logo">⚙️</span> 
        <strong>Innovatech Solutions</strong> | <span class="app-type">Gestión Operativa</span>
      </div>
      <div class="user-profile">
        <span>Bienvenido, Operador</span>
      </div>
    </nav>

    <main class="main-content">
      <header class="content-header">
        <div>
          <h1>Gestión de Proyectos</h1>
          <p>Administra y actualiza el estado de los proyectos activos</p>
        </div>
        
        <button @click="irANuevoProyecto" class="btn-primario">
          <span class="icon">+</span> Nuevo Proyecto
        </button>
        
      </header>

      <div class="card-operativa">
        <div class="table-responsive">
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Nombre del Proyecto</th>
                <th>Estado</th>
                <th>Acciones</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="proyecto in proyectos" :key="proyecto.id">
                <td class="col-id">#{{ proyecto.id }}</td>
                <td class="col-nombre"><strong>{{ proyecto.nombre }}</strong></td>
                <td>
                  <span :class="['badge', (proyecto.estado || '').toLowerCase().replace(' ', '-')]">
                    {{ proyecto.estado || 'Sin estado' }}
                  </span>
                </td>
                <td class="col-acciones">
                  <button class="btn-icon">✏️</button>
                  <button class="btn-icon">👁️</button>
                </td>
              </tr>
              <tr v-if="proyectos.length === 0">
                <td colspan="4" class="no-data">No hay proyectos registrados actualmente.</td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router' // 1. Importamos el enrutador de Vue
import { obtenerProyectos } from '@/services/proyectoService'

import '@/assets/operativo.css'

const router = useRouter() // 2. Inicializamos el enrutador
const proyectos = ref([])

// 3. Creamos la función que se ejecuta al hacer clic
const irANuevoProyecto = () => {
  router.push('/proyectos') // Esto te lleva a tu vista ProyectosList.vue
}

onMounted(async () => {
  try {
    const response = await obtenerProyectos()
    proyectos.value = response.data
  } catch (error) {
    console.error("Error al cargar proyectos:", error)
  }
})
</script>

<style scoped>
/* Dejamos este bloque vacío o para ajustes menores. 
   El CSS principal ya se cargó en el script arriba.
*/
</style>