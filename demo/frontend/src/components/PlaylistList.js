import React, { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import axios from 'axios';

function PlaylistList({ api }) {
  const [playlists, setPlaylists] = useState([]);

  useEffect(() => {
    axios.get(`${api}/playlists`)
      .then(res => setPlaylists(res.data))
      .catch(err => console.error(err));
  }, [api]);

  return (
    <div>
      <h3>Playlists</h3>
      <div className="row">
        {playlists.map(pl => (
          <div className="col-md-4" key={pl.id}>
            <div className="card mb-3">
              <div className="card-body">
                <h5 className="card-title">
                  <Link to={`/playlists/${pl.id}`}>{pl.title}</Link>
                </h5>
                <p className="card-text">{pl.description}</p>
              </div>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}

export default PlaylistList;