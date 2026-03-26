import api from "./api";
export const flightService = {
  get: (path="") => api.get(`/flight${path}`),
  post: (path="", payload={}) => api.post(`/flight${path}`, payload)
};
