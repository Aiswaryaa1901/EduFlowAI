// services/api.js
import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

export const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Auth APIs
export const register = (userData) => api.post('/auth/register', userData);
export const login = (credentials) => api.post('/auth/login', credentials);

// Student APIs
export const getStudentProfile = (studentId) => api.get(`/student/profile/${studentId}`);
export const updateStudentProfile = (studentId, profileData) => api.put(`/student/profile/${studentId}`, profileData);

// Opportunity APIs
export const getOpportunities = (studentId) => api.get(`/opportunities?studentId=${studentId}`);
export const createOpportunityFromEmail = (emailData) => api.post('/opportunities/create-from-email', emailData);
export const createOpportunity = (opportunity) => api.post('/opportunities', opportunity);

// Task APIs
export const getStudentTasks = (studentId) => api.get(`/tasks?studentId=${studentId}`);
export const applyToOpportunity = (studentId, opportunityId) => api.post(`/tasks/apply/${opportunityId}?studentId=${studentId}`);
export const verifyTask = (taskId) => api.put(`/tasks/${taskId}/verify`);

// Upload API
export const uploadScreenshot = (taskId, file) => {
  const formData = new FormData();
  formData.append('file', file);
  formData.append('taskId', taskId);
  return api.post('/upload/screenshot', formData, {
    headers: { 'Content-Type': 'multipart/form-data' }
  });
};

// Admin API
export const getAdminDashboard = () => api.get('/admin/dashboard');