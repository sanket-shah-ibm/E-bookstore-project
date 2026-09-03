import axios from 'axios';
export const api = axios.create({ baseURL: import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api' });
api.interceptors.request.use((config) => { const token = localStorage.getItem('bookworm_token'); if (token) config.headers.Authorization = `Bearer ${token}`; return config; });
export const money = (value) => new Intl.NumberFormat('en-IN', { style: 'currency', currency: 'INR', maximumFractionDigits: 2 }).format(Number(value || 0));
export const errorMessage = (error) => error.response?.data?.message || 'Something went wrong. Please try again.';

