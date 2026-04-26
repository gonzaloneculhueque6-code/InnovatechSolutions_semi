import api from './api.js'

export const obtenerProyectos = async () => {
  const response = await api.get('/proyectos')
  return response.data
}

export const crearProyecto = async (proyecto) => {
  const response = await api.post('/proyectos', proyecto)
  return response.data
}