import axios from 'axios'

const api = axios.create({
  // URL de tu Spring Boot
  baseURL: 'http://localhost:4001/api/v1/operativo' 
})

export default api