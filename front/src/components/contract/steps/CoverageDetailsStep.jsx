import React, { useEffect, useState } from 'react';
import { useFormContext } from '../contexts/FormContext';

const CoverageDetailsStep = () => {

    const { formData, setFormData } = useFormContext();
    const [availableCoverages, setAvailableCoverages] = useState([]);

    useEffect(() => {
        if (formData.selectedTemplate) {
            setAvailableCoverages(formData.selectedTemplate.coverages || []);
        }
    }, [formData.selectedTemplate]);

    const deductibleOptions = [100, 200, 300, 500, 1000];

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFormData({ ...formData, [name]: value });
    };

    return (
        <>
            <h4 className="mb-3">Détails de la couverture</h4>
            <div className="row g-3">
                <div className="col-md-6">
                    <label className="form-label">Type de couverture</label>
                    <select
                        className="form-control"
                        name="coverageType"
                        value={formData.coverageType || ''}
                        onChange={handleChange}
                        required
                    >
                        <option value="">Sélectionner</option>
                        {availableCoverages.map((coverage) => (
                            <option key={coverage.id} value={coverage.id}>
                                {coverage.name}
                            </option>
                        ))}
                    </select>
                </div>
                <div className="col-md-6">
                    <label className="form-label">Franchise souhaitée</label>
                    <select
                        className="form-control"
                        name="deductible"
                        value={formData.deductible || ''}
                        onChange={handleChange}
                        required
                    >
                        <option value="">Sélectionner</option>
                        {deductibleOptions.map((option) => (
                            <option key={option} value={option}>
                                {option} €
                            </option>
                        ))}
                    </select>
                </div>
            </div>
        </>
    );
};

export default CoverageDetailsStep;