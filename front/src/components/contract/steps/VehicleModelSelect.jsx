import React, { useState, useEffect } from 'react';
import carbonService from '../service/carbonService';

const VehicleModelSelect = ({ selectedBrand, selectedModel, onModelChange }) => {
    const [models, setModels] = useState([]);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);

    useEffect(() => {
        // Lorsqu'aucune marque n'est sélectionnée, on n'appelle pas l'API
        if (!selectedBrand) {
            setModels([]);
            return;
        }

        const loadModels = async () => {
            setLoading(true);
            setError(null);

            try {
                const data = await carbonService.getVehicleModels(selectedBrand);
                // data est censé être un tableau de strings (ex: ["Corolla", "Yaris", "Prius", ...])
                setModels(data || []);
            } catch (err) {
                setError("Erreur lors de la récupération des modèles de véhicule");
            } finally {
                setLoading(false);
            }
        };

        loadModels();
    }, [selectedBrand]);

    // Si aucune marque n'a encore été choisie, on ne montre pas le select
    if (!selectedBrand) {
        return null;
    }

    if (loading) {
        return <div>Chargement des modèles...</div>;
    }

    if (error) {
        return <div>{error}</div>;
    }

    return (
        <div className="col-md-6">
            <label htmlFor="vehicleModel" className="form-label">Modèle</label>
            <select
                id="vehicleModel"
                className="form-select"
                value={selectedModel || ''}
                onChange={(e) => onModelChange(e.target.value)}
                required
            >
                <option value="">-- Sélectionnez un modèle --</option>
                {models.map((model) => (
                    <option key={model} value={model}>
                        {model}
                    </option>
                ))}
            </select>
        </div>
    );
};

export default VehicleModelSelect;
