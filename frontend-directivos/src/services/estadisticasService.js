import apiDirectivos from './api.js'

export const obtenerTotalProyectos = async () => {
  const response = await apiDirectivos.get('/estadisticas/total-proyectos')
  return response.data
}

export const obtenerProyectosPorEstado = async () => {
  const response = await apiDirectivos.get('/estadisticas/proyectos-por-estado')
  return response.data
}