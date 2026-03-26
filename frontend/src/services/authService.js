import api from "./api";
export const authService = {
  get: (path="") => api.get(`/auth${path}`),
  post: (path="", payload={}) => api.post(`/auth${path}`, payload)
};
