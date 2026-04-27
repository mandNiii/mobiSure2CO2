import React from 'react';
import SinistreList from './SinistreList';


const MesSinistres = () => {
  return (
    <div className="container mt-5">
      <h2 className="text-center mb-4">Sinistres / Assistances</h2>
      
      <SinistreList />
      
    </div>
  );
};

export default MesSinistres;