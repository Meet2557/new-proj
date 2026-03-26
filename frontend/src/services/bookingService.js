import api from "./api";
export const bookingService = {
  get: (path="") => api.get(`/booking${path}`),
  post: (path="", payload={}) => api.post(`/booking${path}`, payload)
};
