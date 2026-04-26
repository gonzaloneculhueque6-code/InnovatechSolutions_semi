<template>
  <div class="proyectos-wrapper">
    <header class="header-principal">
      <h1 class="brand-title">Innovatech Solutions</h1>
      <div class="divider"></div>
    </header>

    <main class="content-container">
      <div class="navigation-bar">
        <button @click="$router.push('/')" class="btn-volver">
          ← Volver
        </button>
      </div>

      <section class="card-registro">
        <div class="card-header">
          <h2>Crear Nuevo Proyecto</h2>
          <p>Ingrese los datos técnicos para dar de alta la iniciativa en el sistema.</p>
        </div>

        <form @submit.prevent="guardarNuevoProyecto" class="proyecto-form">
          <div class="form-group full-width">
            <label>Nombre del Proyecto</label>
            <input 
              v-model="nuevoProyecto.nombre" 
              type="text" 
              placeholder="Ej. Optimización de Redes Operativas" 
              required 
            />
          </div>

          <div class="form-group full-width">
            <label>Descripción</label>
            <textarea 
              v-model="nuevoProyecto.descripcion" 
              placeholder="Breve descripción del alcance..." 
              rows="3" 
              required
            ></textarea>
          </div>

          <div class="form-row">
            <div class="form-group">
              <label>Fecha de Inicio</label>
              <input v-model="nuevoProyecto.fechaInicio" type="date" required />
            </div>

            <div class="form-group">
              <label>Estado Inicial</label>
              <select v-model="nuevoProyecto.estado">
                <option value="Activo">Activo</option>
                <option value="Pendiente">Pendiente</option>
                <option value="En Revisión">En Revisión</option>
              </select>
            </div>
          </div>

          <div class="form-footer">
            <button type="submit" class="btn-submit">Registrar Proyecto</button>
          </div>
        </form>
      </section>

      <section class="card-tabla">
        <div class="tabla-header">
          <h3>Proyectos Registrados</h3>
          <span class="count-tag">{{ proyectos.length }} total</span>
        </div>

        <div class="table-responsive">
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Fecha</th>
                <th>Estado</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="proyecto in proyectos" :key="proyecto.id">
                <td class="id-cell">#{{ proyecto.id }}</td>
                <td class="name-cell">{{ proyecto.nombre }}</td>
                <td>{{ proyecto.fechaInicio }}</td>
                <td>
                  <span :class="['status-badge', (proyecto.estado || '').toLowerCase().replace(' ', '-')]">
                    {{ proyecto.estado }}
                  </span>
                </td>
              </tr>
              <tr v-if="proyectos.length === 0">
                <td colspan="4" class="empty-msg">No hay registros disponibles.</td>
              </tr>
            </tbody>
          </table>
        </div>
      </section>
    </main>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { obtenerProyectos, crearProyecto } from '@/services/proyectoService'

const proyectos = ref([])
const nuevoProyecto = ref({
  nombre: '',
  descripcion: '',
  fechaInicio: '',
  estado: 'Activo'
})

const cargarProyectos = async () => {
  try {
    proyectos.value = await obtenerProyectos()
  } catch (error) {
    console.error("Error:", error)
  }
}

const guardarNuevoProyecto = async () => {
  try {
    await crearProyecto(nuevoProyecto.value)
    nuevoProyecto.value = { nombre: '', descripcion: '', fechaInicio: '', estado: 'Activo' }
    await cargarProyectos()
  } catch (error) {
    alert("Error al procesar el registro.")
  }
}

onMounted(cargarProyectos)
</script>

<style scoped>
/* Contenedor General */
.proyectos-wrapper {
  background-color: #f8fafc;
  min-height: 100vh;
  padding: 40px 20px;
  font-family: 'Segoe UI', Roboto, Helvetica, Arial, sans-serif;
}

/* Título Centrado */
.header-principal {
  text-align: center;
  margin-bottom: 40px;
}

.brand-title {
  font-size: 2.5rem;
  font-weight: 800;
  color: #1e293b;
  letter-spacing: -1px;
}

.divider {
  width: 50px;
  height: 4px;
  background-color: #3b82f6;
  margin: 10px auto;
  border-radius: 2px;
}

/* Layout */
.content-container {
  max-width: 900px;
  margin: 0 auto;
}

.navigation-bar {
  margin-bottom: 20px;
}

/* Botones */
.btn-volver {
  background: none;
  border: 1px solid #cbd5e1;
  color: #64748b;
  padding: 8px 20px;
  border-radius: 6px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.2s;
}

.btn-volver:hover {
  background-color: #f1f5f9;
  color: #1e293b;
  border-color: #94a3b8;
}

.btn-submit {
  background-color: #2563eb;
  color: white;
  padding: 12px 30px;
  border: none;
  border-radius: 8px;
  font-weight: 700;
  font-size: 1rem;
  cursor: pointer;
  transition: background 0.2s;
}

.btn-submit:hover {
  background-color: #1d4ed8;
}

/* Tarjetas (Cards) */
.card-registro, .card-tabla {
  background: white;
  border-radius: 12px;
  box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1);
  padding: 32px;
  margin-bottom: 30px;
  border: 1px solid #e2e8f0;
}

.card-header h2, .tabla-header h3 {
  color: #1e293b;
  margin-bottom: 8px;
}

.card-header p {
  color: #64748b;
  font-size: 0.95rem;
  margin-bottom: 25px;
}

/* Formulario */
.form-group {
  margin-bottom: 20px;
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.form-group label {
  font-size: 0.85rem;
  font-weight: 700;
  color: #475569;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
}

input, textarea, select {
  padding: 12px 16px;
  border: 1.5px solid #e2e8f0;
  border-radius: 8px;
  font-size: 1rem;
  color: #1e293b;
  transition: border-color 0.2s;
}

input:focus, textarea:focus, select:focus {
  outline: none;
  border-color: #3b82f6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.form-footer {
  text-align: right;
  margin-top: 10px;
}

/* Tabla */
.tabla-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.count-tag {
  background: #f1f5f9;
  color: #475569;
  padding: 4px 12px;
  border-radius: 20px;
  font-size: 0.85rem;
  font-weight: 600;
}

table {
  width: 100%;
  border-collapse: collapse;
}

th {
  text-align: left;
  padding: 12px;
  color: #64748b;
  font-size: 0.85rem;
  border-bottom: 2px solid #f1f5f9;
}

td {
  padding: 16px 12px;
  border-bottom: 1px solid #f1f5f9;
  font-size: 0.95rem;
}

.id-cell { color: #94a3b8; font-family: monospace; }
.name-cell { font-weight: 600; color: #1e293b; }

/* Status Badges */
.status-badge {
  padding: 4px 10px;
  border-radius: 6px;
  font-size: 0.75rem;
  font-weight: 700;
  text-transform: uppercase;
}

.activo { background: #dcfce7; color: #166534; }
.pendiente { background: #fef9c3; color: #854d0e; }
.en-revisión { background: #f1f5f9; color: #475569; }

@media (max-width: 640px) {
  .form-row { grid-template-columns: 1fr; }
}
</style>