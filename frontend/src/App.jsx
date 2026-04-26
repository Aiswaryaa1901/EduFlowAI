import React from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import { Toaster } from 'react-hot-toast';
import Login from './pages/Login';
import Register from './pages/Register';
import StudentDashboard from './pages/StudentDashboard';
import Opportunities from './pages/Opportunities';
import TaskDetail from './pages/TaskDetail';
import UploadVerification from './pages/UploadVerification';
import AdminDashboard from './pages/AdminDashboard';
import Profile from './pages/Profile';

function App() {
  const isAuthenticated = !!localStorage.getItem('studentId');
  const userRole = localStorage.getItem('userRole');

  return (
    <Router>
      <Toaster position="top-right" toastOptions={{
        duration: 3000,
        style: {
          background: '#363636',
          color: '#fff',
        },
        success: {
          iconTheme: {
            primary: '#10B981',
            secondary: '#fff',
          },
        },
        error: {
          iconTheme: {
            primary: '#EF4444',
            secondary: '#fff',
          },
        },
      }} />
      <Routes>
        <Route path="/login" element={!isAuthenticated ? <Login /> : <Navigate to="/dashboard" />} />
        <Route path="/register" element={!isAuthenticated ? <Register /> : <Navigate to="/dashboard" />} />
        <Route path="/dashboard" element={isAuthenticated ? <StudentDashboard /> : <Navigate to="/login" />} />
        <Route path="/opportunities" element={isAuthenticated ? <Opportunities /> : <Navigate to="/login" />} />
        <Route path="/task/:id" element={isAuthenticated ? <TaskDetail /> : <Navigate to="/login" />} />
        <Route path="/verify/:taskId" element={isAuthenticated ? <UploadVerification /> : <Navigate to="/login" />} />
        <Route path="/admin" element={isAuthenticated && userRole === 'ADMIN' ? <AdminDashboard /> : <Navigate to="/dashboard" />} />
        <Route path="/profile" element={isAuthenticated ? <Profile /> : <Navigate to="/login" />} />
        <Route path="/" element={<Navigate to="/login" />} />
      </Routes>
    </Router>
  );
}

export default App;