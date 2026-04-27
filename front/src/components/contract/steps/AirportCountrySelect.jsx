import React, { useState, useEffect } from 'react';
import carbonService from '../service/carbonService';
import availableCountries from '../../../data/availableCountries'; // si vous avez un fichier local

/**
 * Composant permettant de sélectionner un pays, puis un aéroport (IATA).
 */
const AirportCountrySelect = ({ selectedAirport, onAirportSelect }) => {

    const [country, setCountry] = useState('');
    const [iataList, setIataList] = useState([]);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);

    // Quand le pays change, on recharge la liste IATA
    useEffect(() => {
        if (!country) {
            setIataList([]);
            return;
        }
        fetchIataCodesForCountry(country);
    }, [country]);

    const fetchIataCodesForCountry = async (countryName) => {
        setLoading(true);
        setError(null);
        try {
            const data = await carbonService.getIataCodesForCountry(countryName);
            setIataList(data || []);
        } catch (err) {
            setError('Impossible de récupérer les aéroports pour ce pays');
        } finally {
            setLoading(false);
        }
    };

    const handleAirportChange = (e) => {
        const newIata = e.target.value;
        onAirportSelect(newIata);
    };

    return (
        <div>
            {/* 1) Sélection du pays */}
            <label className="form-label" htmlFor="countrySelect">Pays</label>
            <select
                id="countrySelect"
                className="form-select mb-2"
                value={country}
                onChange={(e) => setCountry(e.target.value)}
            >
                <option value="">-- Sélectionnez un pays --</option>
                {availableCountries.map((c) => (
                    <option key={c} value={c}>
                        {c}
                    </option>
                ))}
            </select>

            {/* Affichage d'une éventuelle erreur */}
            {error && <div style={{ color: 'red' }}>{error}</div>}

            {/* 2) Sélection de l'aéroport */}
            {loading && <div>Chargement des aéroports...</div>}
            {!loading && iataList.length > 0 && (
                <>
                    <label className="form-label" htmlFor="airportSelect">Aéroport</label>
                    <select
                        id="airportSelect"
                        className="form-select"
                        value={selectedAirport || ''}
                        onChange={handleAirportChange}
                    >
                        <option value="">-- Sélectionnez un aéroport --</option>
                        {iataList.map((iata) => (
                            <option key={iata} value={iata}>
                                {iata}
                            </option>
                        ))}
                    </select>
                </>
            )}
        </div>
    );
};

export default AirportCountrySelect;
