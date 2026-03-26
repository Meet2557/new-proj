import axios from "axios";
const api = axios.create({ baseURL: import.meta.env.VITE_API_URL || "http://localhost:8080/api/v1" });
api.interceptors.response.use((r) => r, (e) => Promise.reject(e));
export default api;
