<template>
  <div class="contenedor">
    <div class="card-formulario">
      <h2>Gestión de Proyectos</h2>

      <form @submit.prevent="guardarNuevoProyecto" class="formulario">
        <input v-model="nuevoProyecto.nombre" placeholder="Nombre del proyecto" required />
        <input v-model="nuevoProyecto.descripcion" placeholder="Descripción" required />
        <input v-model="nuevoProyecto.fechaInicio" type="date" required />

        <select v-model="nuevoProyecto.estado">
          <option value="Activo">Activo</option>
          <option value="Pendiente">Pendiente</option>
          <option value="Finalizado">Finalizado</option>
        </select>

        <button type="submit">Crear Proyecto</button>
      </form>
    </div>

    <div class="card-lista">
      <h3>Lista de Proyectos</h3>

      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Descripción</th>
            <th>Fecha Inicio</th>
            <th>Estado</th>
          </tr>
        </thead>

        <tbody>
          <tr v-for="proyecto in proyectos" :key="proyecto.id">
            <td>{{ proyecto.id }}</td>
            <td>{{ proyecto.nombre }}</td>
            <td>{{ proyecto.descripcion }}</td>
            <td>{{ proyecto.fechaInicio }}</td>
            <td>
              <span :class="'estado ' + (proyecto.estado ? proyecto.estado.toLowerCase() : '')">
                {{ proyecto.estado }}
              </span>
            </td>
          </tr>
          <tr v-if="proyectos.length === 0">
            <td colspan="5" style="text-align: center;">No hay proyectos registrados.</td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { obtenerProyectos, crearProyecto } from '@/services/proyectoService'

import '@/assets/operativo.css'

const proyectos = ref([])

const nuevoProyecto = ref({
  nombre: '',
  descripcion: '',
  fechaInicio: '',
  estado: 'Activo'
})

const cargarProyectos = async () => {
  try {
    const response = await obtenerProyectos()
    // CORRECCIÓN: Extraemos .data igual que en tu Dashboard
    proyectos.value = response.data ? response.data : response
  } catch (error) {
    console.error("Error al cargar los proyectos:", error)
  }
}

const guardarNuevoProyecto = async () => {
  try {
    // 1. Enviamos los datos al backend
    await crearProyecto(nuevoProyecto.value)

    // 2. Limpiamos el formulario solo si tuvo éxito
    nuevoProyecto.value = {
      nombre: '',
      descripcion: '',
      fechaInicio: '',
      estado: 'Activo'
    }

    // 3. Recargamos la lista para ver el proyecto nuevo
    await cargarProyectos()
    
    alert("¡Proyecto creado con éxito!")
  } catch (error) {
    console.error("Error al guardar el proyecto:", error)
    alert("Hubo un error al crear el proyecto. Revisa la consola (F12).")
  }
}

onMounted(() => {
  cargarProyectos()
})
</script>