import api from "./api";
export const airportService = {
  get: (path="") => api.get(`/airport${path}`),
  post: (path="", payload={}) => api.post(`/airport${path}`, payload)
};
