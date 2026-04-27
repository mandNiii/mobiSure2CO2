import React, {useState} from 'react';
import {useAuth} from '../../auth/AuthContext';
import {toast} from 'react-toastify';
import AssistanceService from './AssistanceService';

const AssistanceFileForm = ({assistanceId, onClose}) => {
    const {user} = useAuth();
    const [formData, setFormData] = useState({
        description: '',
        financialTracking: '',
        assistanceId: assistanceId,
        employeeId: user.id,
    });

    const handleChange = (e) => {
        const {name, value} = e.target;
        setFormData({...formData, [name]: value});
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            await AssistanceService.createAssistanceFile(formData);
            toast.success('AssistanceFile créé avec succès');
            onClose();
        } catch (error) {
            toast.error('Erreur lors de la création de l\'AssistanceFile');
        }
    };

    return (
        <form onSubmit={handleSubmit}>
            <div className="mb-3">
                <label htmlFor="description" className="form-label">Description</label>
                <textarea
                    className="form-control"
                    id="description"
                    name="description"
                    value={formData.description}
                    onChange={handleChange}
                    required
                ></textarea>
            </div>
            <div className="mb-3">
                <label htmlFor="financialTracking" className="form-label">Suivi financier</label>
                <input
                    type="number"
                    className="form-control"
                    id="financialTracking"
                    name="financialTracking"
                    value={formData.financialTracking}
                    onChange={handleChange}
                    required
                />
            </div>
            <button type="submit" className="btn btn-primary">Créer</button>
        </form>
    );
};

export default AssistanceFileForm;