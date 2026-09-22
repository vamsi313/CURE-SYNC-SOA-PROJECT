import axios from 'axios';

const API_BASE = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE,
  headers: {
    'Content-Type': 'application/json'
  }
});

api.interceptors.request.use((config) => {
  const token = localStorage.getItem('curesync_token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

export const authApi = {
  login: (data) => api.post('/auth/login', data),
  register: (data) => api.post('/auth/register', data),
  getMe: () => api.get('/auth/me')
};

export const doctorApi = {
  getAll: () => api.get('/doctors'),
  search: (specialization) => api.get(`/doctors/search?specialization=${encodeURIComponent(specialization)}`),
  getById: (id) => api.get(`/doctors/${id}`),
  getAvailableSlots: (doctorId, date) => api.get(`/schedules/doctor/${doctorId}/available?date=${date}`)
};

export const appointmentApi = {
  create: (data) => api.post('/appointments', data),
  getByPatient: (patientId) => api.get(`/appointments/patient/${patientId}`),
  cancel: (id) => api.put(`/appointments/${id}/cancel`),
  complete: (id) => api.put(`/appointments/${id}/complete`)
};

export const billingApi = {
  create: (data) => api.post('/billings', data),
  getByAppointment: (appointmentId) => api.get(`/billings/appointment/${appointmentId}`),
  getByPatient: (patientId) => api.get(`/billings/patient/${patientId}`),
  pay: (id, paymentMethod) => api.post(`/billings/${id}/pay`, { paymentMethod })
};

export default api;
