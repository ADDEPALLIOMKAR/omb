import React, { useState, useEffect } from 'react';
import { ModernLogin } from './components/ModernLogin';
import { AdminDashboard } from './components/AdminDashboard';
import { UserDashboard } from './components/UserDashboard';
import { saveAuthData, isAuthenticated, isAdmin as checkIsAdmin } from './services/api';
import './modern.css';

function App() {
  const [isLoggedIn, setIsLoggedIn] = useState(false);
  const [isAdmin, setIsAdmin] = useState(false);
  const [notification, setNotification] = useState(null);

  useEffect(() => {
    // Check if user is already logged in
    if (isAuthenticated()) {
      setIsLoggedIn(true);
      setIsAdmin(checkIsAdmin());
    }
  }, []);

  const handleLogin = (token, adminFlag, username) => {
    saveAuthData(token, adminFlag, username);
    setIsLoggedIn(true);
    setIsAdmin(adminFlag);
  };

  const handleLogout = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('username');
    localStorage.removeItem('isAdmin');
    setIsLoggedIn(false);
    setIsAdmin(false);
    setNotification({ message: 'Logged out successfully', type: 'success' });
  };

  if (!isLoggedIn) {
    return <ModernLogin onLogin={handleLogin} setNotif={setNotification} />;
  }

  if (isAdmin) {
    return <AdminDashboard onLogout={handleLogout} />;
  }

  return <UserDashboard onLogout={handleLogout} />;
}

export default App;
