// src/components/FlightInfoStep.jsx

import React from 'react';
import { useFormContext } from '../contexts/FormContext';
import AirportCountrySelect from './AirportCountrySelect';

/**
 * Composant principal pour sélectionner aéroport départ/arrivée.
 * - "list": usage du composant AirportCountrySelect (menu pays + aéroports)
 * - "map": usage du composant AirportMapSelect (menu pays + carte)
 */
const FlightInfoStep = () => {

    const { formData, setFormData } = useFormContext();

    const handleAirportChange = (fieldName, iata) => {
        setFormData({ ...formData, [fieldName]: iata });
    };

    return (
        <>
            <h4 className="mb-3">Informations sur le vol</h4>

            <div className="row g-3">
                {/* Aéroport de départ */}
                <div className="col-md-6">
                    <h5>Aéroport de départ</h5>
                        <AirportCountrySelect
                            selectedAirport={formData.airportDeparture}
                            onAirportSelect={(iata) => handleAirportChange('airportDeparture', iata)}
                        />
                </div>

                <div className="col-md-6">
                    <h5>Aéroport d’arrivée</h5>
                        <AirportCountrySelect
                            selectedAirport={formData.airportArrival}
                            onAirportSelect={(iata) => handleAirportChange('airportArrival', iata)}
                        />
                </div>
            </div>
        </>
    );
};

export default FlightInfoStep;
