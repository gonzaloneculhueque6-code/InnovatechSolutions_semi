import axios from 'axios'

const apiDirectivos = axios.create({
  // Esta URL apunta directamente a tu Backend Analítico
  baseURL: 'http://localhost:4002/api/v1/analitico' 
})

export default apiDirectivos