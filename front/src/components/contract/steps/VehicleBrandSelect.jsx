import React, { useState, useEffect } from 'react';
import carbonService from '../service/carbonService';

const VehicleBrandSelect = ({ selectedBrand, onBrandChange }) => {
    const [brands, setBrands] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    useEffect(() => {
        const loadBrands = async () => {
            try {
                const data = await carbonService.getVehicleBrands();
                // data est un tableau d'objets { make: string, number_of_models: number }
                setBrands(data || []);
            } catch (err) {
                setError("Erreur lors de la récupération des marques de véhicule");
            } finally {
                setLoading(false);
            }
        };
        loadBrands();
    }, []);

    if (loading) {
        return <div>Chargement des marques...</div>;
    }

    if (error) {
        return <div>{error}</div>;
    }

    return (
        <div className="col-md-6">
            <label htmlFor="vehicleBrand" className="form-label">Marque</label>
            <select
                id="vehicleBrand"
                className="form-select"
                value={selectedBrand || ''}
                onChange={(e) => onBrandChange(e.target.value)}
                required
            >
                <option value="">-- Sélectionnez une marque --</option>
                {brands.map((brand) => (
                    <option key={brand.make} value={brand.make}>
                        {brand.make}
                        {/* Optionnel : vous pourriez ajouter le nombre de modèles
                ex: {brand.make} ({brand.number_of_models} modèles) */}
                    </option>
                ))}
            </select>
        </div>
    );
};

export default VehicleBrandSelect;
