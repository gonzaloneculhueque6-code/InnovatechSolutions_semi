<template>
  <div class="dashboard-container">
    <nav class="navbar">
      <div class="brand">
        <span class="logo">🚀</span> 
        <strong>Innovatech Solutions</strong> | <span class="app-type">Analítica</span>
      </div>
    </nav>

    <header class="dashboard-header">
      <h1>Panel de Control Directivo 📊</h1>
      <p>Resumen analítico en tiempo real de la operación</p>
    </header>

    <div class="dashboard-grid">
      </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { obtenerTotalProyectos, obtenerProyectosPorEstado } from '../services/estadisticasService'

const total = ref(0)
const estadisticas = ref([])

onMounted(async () => {
  try {
    total.value = await obtenerTotalProyectos()
    estadisticas.value = await obtenerProyectosPorEstado()
  } catch (error) {
    console.error("Error conectando con el Backend Analítico:", error)
  }
})
</script>

<style scoped src="../assets/dashboard.css"></style>