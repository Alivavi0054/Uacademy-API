import React, { useEffect, useState, useContext } from 'react';
import axios from 'axios';
import { AuthContext } from '../contexts/AuthContext';

function Profile({ api }) {
  const { authHeaders, user } = useContext(AuthContext);
  const [profile, setProfile] = useState(null);

  useEffect(() => {
    if (user) {
      axios.get(`${api}/profile`, authHeaders())
        .then(res => setProfile(res.data))
        .catch(err => console.error(err));
    }
  }, [api, user, authHeaders]);

  if (!user) return <p>Please log in to view profile.</p>;
  if (!profile) return <p>Loading profile...</p>;

  return (
    <div>
      <h3>Profile</h3>
      <p><strong>Name:</strong> {profile.name} {profile.surname}</p>
      <p><strong>Email:</strong> {profile.email}</p>
      <p><strong>Phone:</strong> {profile.phone}</p>
      {profile.userType === 'TEACHER' && (
        <>
          <p><strong>Title:</strong> {profile.title}</p>
          <p><strong>Description:</strong> {profile.description}</p>
          <p><strong>Rating:</strong> {profile.averageRating}</p>
        </>
      )}
      {profile.userType === 'STUDENT' && (
        <p><strong>Balance:</strong> ${profile.balance}</p>
      )}
    </div>
  );
}

export default Profile;