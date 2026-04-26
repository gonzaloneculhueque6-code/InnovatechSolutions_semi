<template>
  <div class="layout">
    <aside class="sidebar">
      <h2>Innovatech Solutions</h2>

      <router-link to="/">Dashboard</router-link>
      <router-link to="/proyectos">Proyectos</router-link>
    </aside>

    <main class="content">
      <router-view />
    </main>
  </div>
</template>

<script setup>
/** * CORRECCIÓN: 
 * Le decimos que cargue tu operativo.css en lugar de main.css
 */
import '@/assets/operativo.css'
</script>