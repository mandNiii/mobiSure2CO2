import React, { useState } from 'react';
import { useFormContext } from '../contexts/FormContext';
import VehicleBrandSelect from './VehicleBrandSelect';
import VehicleModelSelect from './VehicleModelSelect';

const VehicleInfoStep = () => {
    const { formData, setFormData } = useFormContext();
    const [distanceError, setDistanceError] = useState('');

    const handleBrandChange = (brand) => {
        setFormData({
            ...formData,
            vehicleBrand: brand,
            vehicleModel: '',
        });
    };

    const handleModelChange = (model) => {
        setFormData({
            ...formData,
            vehicleModel: model,
        });
    };

    const handleInputChange = (e) => {
        const { name, value } = e.target;
        setFormData({
            ...formData,
            [name]: value,
        });
    };

    const handleDistanceChange = (e) => {
        const value = e.target.value;
        const numericValue = parseInt(value, 10);

        setFormData({ ...formData, drivenDistanceByYear: value });

        if (value === '') {
            setDistanceError('Ce champ est requis');
        } else if (isNaN(numericValue) || numericValue < 1000 || numericValue > 100000) {
            setDistanceError('Veuillez entrer une valeur entre 1 000 et 100 000 km.');
        } else {
            setDistanceError('');
        }
    };

    return (
        <>
            <h4 className="mb-3">Informations sur le véhicule</h4>
            <div className="row g-3">
                <VehicleBrandSelect
                    selectedBrand={formData.vehicleBrand}
                    onBrandChange={handleBrandChange}
                />

                <VehicleModelSelect
                    selectedBrand={formData.vehicleBrand}
                    selectedModel={formData.vehicleModel}
                    onModelChange={handleModelChange}
                />

                <div className="col-md-6">
                    <label htmlFor="vehicleYear" className="form-label">Année de fabrication</label>
                    <input
                        type="number"
                        className="form-control"
                        id="vehicleYear"
                        name="vehicleYear"
                        min="2008"
                        value={formData.vehicleYear || ''}
                        onChange={handleInputChange}
                        required
                    />
                </div>

                <div className="col-md-6">
                    <label htmlFor="yearsOfDriving" className="form-label">Nombre d'années de conduite</label>
                    <input
                        type="number"
                        className="form-control"
                        id="yearsOfDriving"
                        name="yearsOfDriving"
                        value={formData.yearsOfDriving || ''}
                        onChange={handleInputChange}
                        min="0"
                        required
                    />
                </div>

                <div className="col-md-6">
                    <label htmlFor="drivenDistanceByYear" className="form-label">Distance parcourue par an (en km)</label>
                    <input
                        type="number"
                        className={`form-control ${distanceError ? 'is-invalid' : ''}`}
                        id="drivenDistanceByYear"
                        name="drivenDistanceByYear"
                        placeholder="Ex : 15000"
                        min="1000"
                        max="200000"
                        value={formData.drivenDistanceByYear || ''}
                        onChange={handleDistanceChange}
                        required
                    />
                    {distanceError && <div className="invalid-feedback">{distanceError}</div>}
                    <small className="text-muted">Valeur entre 1 000 et 100 000 km/an</small>
                </div>
            </div>
        </>
    );
};

export default VehicleInfoStep;