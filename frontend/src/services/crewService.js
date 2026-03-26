import api from "./api";
export const crewService = {
  get: (path="") => api.get(`/crew${path}`),
  post: (path="", payload={}) => api.post(`/crew${path}`, payload)
};
