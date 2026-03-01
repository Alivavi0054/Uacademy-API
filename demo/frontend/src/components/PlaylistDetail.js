import React, { useEffect, useState, useContext } from 'react';
import { useParams } from 'react-router-dom';
import axios from 'axios';
import { AuthContext } from '../contexts/AuthContext';

function PlaylistDetail({ api }) {
  const { id } = useParams();
  const [playlist, setPlaylist] = useState(null);
  const { authHeaders, user } = useContext(AuthContext);

  useEffect(() => {
    axios.get(`${api}/playlists/${id}`, authHeaders())
      .then(res => setPlaylist(res.data))
      .catch(err => console.error(err));
  }, [api, id, authHeaders]);

  if (!playlist) return <p>Loading...</p>;

  return (
    <div>
      <h3>{playlist.title}</h3>
      <p>{playlist.description}</p>
      {user && user.userType === 'STUDENT' && (
        <button className="btn btn-success mb-3">Enroll / Buy</button>
      )}
      <h5>Lessons</h5>
      <ul className="list-group">
        {playlist.lessons && playlist.lessons.map(l => (
          <li key={l.id} className="list-group-item">{l.title}</li>
        ))}
      </ul>
    </div>
  );
}

export default PlaylistDetail;