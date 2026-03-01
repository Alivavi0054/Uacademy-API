import React, { useEffect, useState } from 'react';
import axios from 'axios';

function CategoryList({ api }) {
  const [categories, setCategories] = useState([]);

  useEffect(() => {
    axios.get(`${api}/categories`)
      .then(res => setCategories(res.data))
      .catch(err => console.error(err));
  }, [api]);

  return (
    <div>
      <h3>Categories</h3>
      <ul className="list-group">
        {categories.map(cat => (
          <li key={cat.id} className="list-group-item">{cat.name}</li>
        ))}
      </ul>
    </div>
  );
}

export default CategoryList;