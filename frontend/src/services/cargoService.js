import api from "./api";
export const cargoService = {
  get: (path="") => api.get(`/cargo${path}`),
  post: (path="", payload={}) => api.post(`/cargo${path}`, payload)
};
