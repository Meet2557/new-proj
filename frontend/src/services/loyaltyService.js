import api from "./api";
export const loyaltyService = {
  get: (path="") => api.get(`/loyalty${path}`),
  post: (path="", payload={}) => api.post(`/loyalty${path}`, payload)
};
