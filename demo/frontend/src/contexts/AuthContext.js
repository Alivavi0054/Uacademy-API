import React, { createContext, useState, useEffect } from 'react';
import axios from 'axios';

export const AuthContext = createContext();

export function AuthProvider({ children }) {
  const [user, setUser] = useState(null);
  const [token, setToken] = useState(localStorage.getItem('jwt'));

  useEffect(() => {
    if (token) {
      // try to load user info from token stored data
      const storedUser = localStorage.getItem('user');
      if (storedUser) {
        setUser(JSON.parse(storedUser));
      }
    }
  }, [token]);

  const login = (loginResponse) => {
    setToken(loginResponse.token);
    setUser({
      id: loginResponse.id,
      email: loginResponse.email,
      userType: loginResponse.userType,
      balance: loginResponse.balance
    });
    localStorage.setItem('jwt', loginResponse.token);
    localStorage.setItem('user', JSON.stringify({
      id: loginResponse.id,
      email: loginResponse.email,
      userType: loginResponse.userType,
      balance: loginResponse.balance
    }));
  };

  const logout = () => {
    setToken(null);
    setUser(null);
    localStorage.removeItem('jwt');
    localStorage.removeItem('user');
  };

  const authHeaders = () => ({ headers: { Authorization: `Bearer ${token}`, 'X-User-ID': user?.id } });

  return (
    <AuthContext.Provider value={{ user, token, login, logout, authHeaders }}>
      {children}
    </AuthContext.Provider>
  );
}
