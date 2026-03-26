import api from "./api";
export const adminService = {
  get: (path="") => api.get(`/admin${path}`),
  post: (path="", payload={}) => api.post(`/admin${path}`, payload)
};
