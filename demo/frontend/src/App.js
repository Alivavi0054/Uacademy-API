import React, { useContext } from 'react';
import { Routes, Route, Link, useNavigate } from 'react-router-dom';
import axios from 'axios';
import { AuthContext, AuthProvider } from './contexts/AuthContext';
import Login from './components/Login';
import CategoryList from './components/CategoryList';
import PlaylistList from './components/PlaylistList';
import Profile from './components/Profile';
import PlaylistDetail from './components/PlaylistDetail';

function AppContent() {
  const { user, login, logout } = useContext(AuthContext);
  const navigate = useNavigate();
  const API_BASE = 'http://localhost:8080/api';

  const handleLogin = (creds) => {
    axios.post(`${API_BASE}/auth/login`, creds)
      .then(res => {
        login(res.data);
        navigate('/');
      })
      .catch(err => alert('Login failed'));
  };

  return (
    <div className="container mt-4">
      <nav className="navbar navbar-expand-lg navbar-light bg-light mb-4">
        <Link className="navbar-brand" to="/">Uacademy</Link>
        <div className="collapse navbar-collapse">
          <ul className="navbar-nav me-auto">
            <li className="nav-item"><Link className="nav-link" to="/categories">Categories</Link></li>
            <li className="nav-item"><Link className="nav-link" to="/playlists">Playlists</Link></li>
            {user && <li className="nav-item"><Link className="nav-link" to="/profile">Profile</Link></li>}
          </ul>
          {!user && <button className="btn btn-outline-primary" onClick={() => navigate('/login')}>Login</button>}
          {user && <button className="btn btn-outline-danger" onClick={logout}>Logout</button>}
        </div>
      </nav>

      <Routes>
        <Route path="/login" element={<Login onLogin={handleLogin} />} />
        <Route path="/categories" element={<CategoryList api={API_BASE} />} />
        <Route path="/playlists" element={<PlaylistList api={API_BASE} />} />
        <Route path="/playlists/:id" element={<PlaylistDetail api={API_BASE} />} />
        <Route path="/profile" element={<Profile api={API_BASE} />} />
        <Route path="/" element={<h2>Welcome to Uacademy frontend</h2>} />
      </Routes>
    </div>
  );
}

function App() {
  return (
    <AuthProvider>
      <AppContent />
    </AuthProvider>
  );
}

export default App;