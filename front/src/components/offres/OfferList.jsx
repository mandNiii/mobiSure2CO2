import React from 'react';

const OffersList = ({ offers, onSubscribe }) => {
  return (
    <div>
      {offers.map((offer) => (
        <div className="card mb-4" key={offer.id}>
          <div className="card-body">
            <p><strong>Offres :</strong> {offer.name}</p>
            <p><strong>Prix :</strong> {offer.basePrice}</p>
            <p><strong>Montant :</strong> €{offer.description}</p>
            <p><strong>Émissions de CO2 :</strong> {offer.baseCo2Emissions} kg</p>
            <p><strong>Type de transport :</strong> {offer.transportationType}</p>
            <h6>Options :</h6>
            {offer.availableOption && offer.availableOption.length > 0 ? (
              <ul>
                {offer.availableOption.map((option, idx) => (
                  <li key={idx}>{option.name}</li>
                ))}
              </ul>
            ) : (
              <p>Aucune option ajoutée.</p>
            )}
            <button
              className="btn btn-primary mt-3"
              onClick={() => onSubscribe(offer.id)}
            >
              Souscrire
            </button>
          </div>
        </div>
      ))}
    </div>
  );
};

export default OffersList;