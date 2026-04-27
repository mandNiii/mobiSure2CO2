import React, { useEffect, useState } from 'react';
import { useFormContext } from '../contexts/FormContext';

const OptionsStep = () => {
    const { formData, setFormData } = useFormContext();
    const [availableOptions, setAvailableOptions] = useState([]);

    useEffect(() => {
        if (formData.selectedTemplate) {
            setAvailableOptions(formData.selectedTemplate.availableOptions || []);
        }
    }, [formData.selectedTemplate]);

    const handleOptionsChange = (e) => {
        const { value, checked } = e.target;
        if (checked) {
            setFormData({
                ...formData,
                options: [...formData.options, value]
            });
        } else {
            setFormData({
                ...formData,
                options: formData.options.filter((opt) => opt !== value)
            });
        }
    };

    return (
        <>
            <h4 className="mb-3">Options supplémentaires</h4>
            <div className="row g-3">
                <div className="col-md-6">
                    <h5 className="form-label">Options disponibles</h5>
                    {availableOptions.length > 0 ? (
                        availableOptions.map((option) => (
                            <div className="form-check mb-2" key={option.id}>
                                <input
                                    type="checkbox"
                                    className="form-check-input"
                                    id={option.id}
                                    value={option.id}
                                    checked={formData.options.includes(String(option.id))}
                                    onChange={handleOptionsChange}
                                />
                                <label className="form-check-label" htmlFor={option.id}>
                                    {option.name}
                                </label>
                            </div>
                        ))
                    ) : (
                        <p>Aucune option disponible pour ce contrat.</p>
                    )}
                </div>
            </div>
        </>
    );
};

export default OptionsStep;