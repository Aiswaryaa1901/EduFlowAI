// pages/StudentDashboard.jsx
import React, { useState, useEffect } from 'react';
import { motion } from 'framer-motion';
import { 
  Calendar, CheckCircle, Award, TrendingUp, 
  Clock, Bell, Zap, Target 
} from 'lucide-react';
import { getStudentTasks, getStudentProfile } from '../services/api';
import Sidebar from '../components/Sidebar';
import toast from 'react-hot-toast';

export default function StudentDashboard() {
  const studentId = localStorage.getItem('studentId');
  const [tasks, setTasks] = useState([]);
  const [badges, setBadges] = useState([]);
  const [stats, setStats] = useState({
    totalApplications: 0,
    verifiedApplications: 0,
    pendingVerification: 0
  });

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    try {
      const tasksResponse = await getStudentTasks(studentId);
      setTasks(tasksResponse.data);
      
      const verified = tasksResponse.data.filter(t => t.status === 'verified').length;
      const pending = tasksResponse.data.filter(t => t.status === 'applied').length;
      
      setStats({
        totalApplications: tasksResponse.data.length,
        verifiedApplications: verified,
        pendingVerification: pending
      });
      
      // Get badges from API
      const profileResponse = await getStudentProfile(studentId);
      setBadges(profileResponse.data.badges || []);
    } catch (error) {
      toast.error('Failed to load dashboard data');
    }
  };

  const getUrgentTasks = () => {
    return tasks.filter(task => task.priority === 'HIGH' && task.status !== 'verified');
  };

const getTodayReminders = () => {
  const today = new Date().toISOString().split('T')[0];

  return tasks.filter(task => {
    if (!task.opportunity?.deadline) return false;

    const deadline = new Date(task.opportunity.deadline)
      .toISOString()
      .split('T')[0];

    return deadline === today;
  });
}
};