import React from 'react';

const SinistreList = () => {
  return (
    <div className="text-center">
      <h3>Sinistres</h3>
      <div className="my-4">
        <i className="bi bi-cloud-lightning" style={{ fontSize: '3rem' }}></i>
        <p className="mt-2 font-weight-bold">Pas de sinistre</p>
        <p className="text-muted">
          Seuls vos sinistres auto, moto et habitation sont affichés sur internet. Nous vous invitons à vous rapprocher de votre conseiller pour les autres sinistres.
        </p>
      </div>
    </div>
  );
};

export default SinistreList;