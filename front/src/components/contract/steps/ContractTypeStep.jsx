import React, { useEffect, useState } from 'react';
import { useFormContext } from '../contexts/FormContext';
import ContractService from "../service/ContractService";
import VehicleInfoStep from './VehicleInfoStep';
import FlightInfoStep from './FlightInfoStep';

const ContractTypeStep = () => {
    const { formData, setFormData } = useFormContext();

    const [templates, setTemplates] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    useEffect(() => {
        const fetchTemplates = async () => {
            try {
                const data = await ContractService.getContractTemplates();
                setTemplates(data);
            } catch (err) {
                setError("Erreur lors de la récupération des templates");
            } finally {
                setLoading(false);
            }
        };
        fetchTemplates();
    }, []);

    const handleChange = (e) => {
        const selectedTemplateId = e.target.value;
        const selectedTemplate = templates.find(t => t.id.toString() === selectedTemplateId);

        setFormData({
            ...formData,
            contractType: selectedTemplateId,
            selectedTemplate: selectedTemplate,
            transportationType: selectedTemplate?.name,
            coverageType: '',
            options: [],
            carbonOffsetting: false
        });
    };

    const handleCarbonToggle = (e) => {
        setFormData({
            ...formData,
            carbonOffsetting: e.target.checked
        });
    };

    const isVehicleRequired = formData.selectedTemplate?.transportationType === 'CAR';
    const isFlightRequired = formData.selectedTemplate?.transportationType === 'PLANE';
    const showCarbonCheckbox = isVehicleRequired || isFlightRequired;

    return (
        <>
            <h4 className="mb-3">Type de contrat</h4>
            <div className="row g-3 align-items-end">
                <div className="col-md-6">
                    <label className="form-label" htmlFor="contractType">Type de contrat</label>
                    {loading ? (
                        <p>Chargement...</p>
                    ) : error ? (
                        <p style={{ color: 'red' }}>{error}</p>
                    ) : (
                        <select
                            className="form-control"
                            id="contractType"
                            name="contractType"
                            value={formData.contractType || ''}
                            onChange={handleChange}
                            required
                        >
                            <option value="">Sélectionner</option>
                            {templates.map((template) => (
                                <option key={template.id} value={template.id}>
                                    {template.name}
                                </option>
                            ))}
                        </select>
                    )}
                </div>

                {showCarbonCheckbox && (
                    <div className="col-md-6 d-flex align-items-center mt-3 mt-md-0">
                        <input
                            type="checkbox"
                            className="form-check-input me-2"
                            id="carbonOffsetting"
                            checked={formData.carbonOffsetting || false}
                            onChange={handleCarbonToggle}
                        />
                        <label htmlFor="carbonOffsetting" className="form-check-label">
                            Je souhaite compenser mes émissions carbone 🌱
                        </label>
                    </div>
                )}
            </div>

            {/* Infos spécifiques selon le type */}
            {isVehicleRequired && <VehicleInfoStep />}
            {isFlightRequired && <FlightInfoStep />}
        </>
    );
};

export default ContractTypeStep;