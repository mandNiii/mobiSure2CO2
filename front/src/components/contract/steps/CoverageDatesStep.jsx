import React from 'react';
import { useFormContext } from '../contexts/FormContext';

const CoverageDatesStep = () => {
    const { formData, setFormData } = useFormContext();

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFormData({ ...formData, [name]: value });
    };

    const formatDate = (date) => {
        const yyyy = date.getFullYear();
        const mm = String(date.getMonth() + 1).padStart(2, '0');
        const dd = String(date.getDate()).padStart(2, '0');
        return `${yyyy}-${mm}-${dd}`;
    };

    // Aujourd'hui (min pour startDate)
    const today = new Date();
    const minStartDate = formatDate(today);

    // Calcul de minEndDate = startDate + 1 jour (ou aujourd’hui + 1 si startDate vide)
    const start = formData.startDate ? new Date(formData.startDate) : today;
    const nextDay = new Date(start);
    nextDay.setDate(start.getDate() + 1);
    const minEndDate = formatDate(nextDay);

    return (
        <>
            <h4 className="mb-3">Période de couverture</h4>
            <div className="row g-3">
                <div className="col-md-6">
                    <label className="form-label">Date de début</label>
                    <input
                        type="date"
                        className="form-control"
                        name="startDate"
                        min = {minStartDate}
                        value={formData.startDate || ''}
                        onChange={handleChange}
                        required
                    />
                </div>
                <div className="col-md-6">
                    <label className="form-label">Date de fin</label>
                    <input
                        type="date"
                        className="form-control"
                        name="endDate"
                        min={minEndDate}
                        value={formData.endDate || ''}
                        onChange={handleChange}
                        required
                    />
                </div>
            </div>
        </>
    );
};

export default CoverageDatesStep;