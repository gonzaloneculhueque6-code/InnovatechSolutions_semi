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
import { useRouter } from 'vue-router'
import { obtenerProyectos } from '@/services/proyectoService'

// Importamos el estilo CSS global para esta vista
import '@/assets/operativo.css'

const router = useRouter()
const proyectos = ref([])

// Función para navegar al formulario
const irANuevoProyecto = () => {
  router.push('/proyectos')
}

// Función limpia para traer los datos del backend
const cargarDashboard = async () => {
  try {
    const proyectosObtenidos = await obtenerProyectos()
    proyectos.value = proyectosObtenidos
  } catch (error) {
    console.error("Error al cargar proyectos en el dashboard:", error)
  }
}

// Se ejecuta automáticamente al entrar a la pantalla
onMounted(() => {
  cargarDashboard()
})
</script>

<style scoped>
/* Dejamos este bloque vacío o para ajustes menores. 
   El CSS principal ya se cargó en el script arriba.
*/
</style>