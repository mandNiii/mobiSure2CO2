// src/components/AirportMapSelect.jsx

import React, { useEffect, useState } from 'react';
import { MapContainer, TileLayer, Marker, Popup } from 'react-leaflet';
import L from 'leaflet';
import carbonService from '../service/carbonService';
import availableCountries from '../../../data/availableCountries';

const defaultIcon = L.icon({
    iconUrl: "https://unpkg.com/leaflet@1.9.3/dist/images/marker-icon.png",
    iconRetinaUrl: "https://unpkg.com/leaflet@1.9.3/dist/images/marker-icon-2x.png",
    iconSize: [25, 41],
    iconAnchor: [12, 41],
    popupAnchor: [1, -34],
    shadowUrl: "https://unpkg.com/leaflet@1.9.3/dist/images/marker-shadow.png",
    shadowSize: [41, 41],
});
L.Marker.prototype.options.icon = defaultIcon;

/**
 * Composant permettant de sélectionner un pays,
 * puis d'afficher une carte Leaflet avec les aéroports (markers) de ce pays.
 * Au clic sur un marker, onAirportSelect(iata).
 */
const AirportMapSelect = ({ selectedAirport, onAirportSelect }) => {
    const [country, setCountry] = useState('');
    const [airportDetailsList, setAirportDetailsList] = useState([]); // Liste des aéroports (avec lat/long)
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);

    // Coordonnées initiales (on centre sur l'Europe par défaut)
    const defaultCenter = [48.8566, 2.3522];
    const defaultZoom = 4;

    useEffect(() => {
        if (!country) {
            setAirportDetailsList([]);
            return;
        }
        fetchAirportsForCountry(country);
    }, [country]);

    /**
     * Pour un pays donné, on va :
     * 1) Récupérer la liste des IATA (getIataCodesForCountry)
     * 2) Pour chaque IATA, récupérer les détails (getAirportDetails)
     * 3) Construire un tableau d'aéroports (iata, lat, long, name, etc.)
     * 4) Mettre à jour airportDetailsList
     */
    const fetchAirportsForCountry = async (countryName) => {
        setLoading(true);
        setError(null);
        setAirportDetailsList([]);
        try {
            // 1) Récupère la liste d'IATA
            const iataList = await carbonService.getIataCodesForCountry(countryName);
            if (!iataList || iataList.length === 0) {
                setError("Aucun aéroport trouvé pour ce pays");
                setLoading(false);
                return;
            }

            // 2) Pour chaque IATA, on récupère les détails
            const promises = iataList.map((iata) => carbonService.getAirportDetails(iata));
            const detailsArray = await Promise.all(promises);

            // Filtrer ceux qui ont bien des lat/long
            const validAirports = detailsArray.filter(
                (airport) => airport && airport.latitude && airport.longitude
            );
            setAirportDetailsList(validAirports);
        } catch (err) {
            setError("Erreur lors de la récupération des aéroports");
        } finally {
            setLoading(false);
        }
    };

    const handleMarkerClick = (airport) => {
        onAirportSelect(airport.iata);
    };

    return (
        <div>
            <label htmlFor="countrySelect" className="form-label">
                Sélectionnez un pays
            </label>
            <select
                id="countrySelect"
                className="form-select mb-3"
                value={country}
                onChange={(e) => setCountry(e.target.value)}
            >
                <option value="">-- Choisir un pays --</option>
                {availableCountries.map((c) => (
                    <option key={c} value={c}>
                        {c}
                    </option>
                ))}
            </select>

            {loading && <div>Chargement en cours...</div>}
            {error && <div style={{ color: 'red' }}>{error}</div>}

            {/* Carte Leaflet */}
            <MapContainer
                center={defaultCenter}
                zoom={defaultZoom}
                style={{ height: '350px', width: '100%' }}
            >
                <TileLayer
                    attribution='&copy; OpenStreetMap'
                    url="https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png"
                />

                {airportDetailsList.map((airport) => (
                    <Marker
                        key={airport.iata}
                        position={[airport.latitude, airport.longitude]}
                        eventHandlers={{
                            click: () => handleMarkerClick(airport),
                        }}
                    >
                        <Popup>
                            <div>
                                <strong>{airport.name}</strong>
                                <br />
                                IATA: {airport.iata}
                                <br />
                                {airport.city && `Ville: ${airport.city}`}
                            </div>
                        </Popup>
                    </Marker>
                ))}
            </MapContainer>

            {selectedAirport && (
                <p className="mt-2">
                    Aéroport sélectionné: <strong>{selectedAirport}</strong>
                </p>
            )}
        </div>
    );
};

export default AirportMapSelect;
