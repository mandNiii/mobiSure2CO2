import React, { useState, useEffect } from 'react';
import OffersList from './OfferList';
import OfferService from './service/offerService';

const Offers = () => {
  const [offers, setOffers] = useState([]);
  const [loading, setLoading] = useState(false);

  // Récupérer les offres depuis l'API
  useEffect(() => {
    const fetchOffers = async () => {
        setLoading(true);
        const data = await OfferService.getoffers();
        setOffers(data);
    };
    fetchOffers().finally(setLoading(false));
  }, []);


  
  const handleSubscribe = async (offerId) => {
   /** 
      await OfferService.subscribeToOffer(offerId);*/
  };

  return (
    <div className="container mt-5">
      <h2 className="text-center mb-4">Offres disponibles</h2>
      {loading && <p className="text-center">Chargement en cours...</p>}
      {!loading && offers.length > 0 && (
        <OffersList offers={offers} onSubscribe={handleSubscribe} />
      )}
      {!loading && offers.length === 0 && (
        <p className="text-center">Aucune offre disponible pour le moment.</p>
      )}
    </div>
  );
};


export default Offers;