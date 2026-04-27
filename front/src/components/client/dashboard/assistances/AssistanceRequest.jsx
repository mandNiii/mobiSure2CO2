import React, {useState} from 'react';
import ContractService from '../../../contract/service/ContractService';
import {useNavigate, useParams} from 'react-router-dom';
import {toast} from 'react-toastify';
import OfferServices from "../../../offres/service/offerService";
import AssistanceTypes from "../../../shared/AssistanceTypes";

const AssistanceRequest = () => {
    const {contractId} = useParams();
    const navigate = useNavigate();
    const [type, setType] = useState('');
    const [description, setDescription] = useState('');
    const [loading, setLoading] = useState(false);

    const assistanceTypes = Object.entries(AssistanceTypes).map(([value, label]) => ({value, label}));

    const handleSubmit = async (e) => {
        e.preventDefault();
        setLoading(true);
        const requestData = {
            requestDate: new Date().toISOString(),
            type,
            status: 'PENDING',
            description: description,
            contractReferenceNumber: contractId,
            AssistanceFileId: null
        };
        try {

            await ContractService.createAssistanceRequest(requestData);
            toast.success('Demande d\'assistance créée avec succès');

            const notificationMessage = `Nouvelle demande d'assistance créée (${type}) pour le contrat ${contractId}.`;
            await OfferServices.notifyAllAdvisors(notificationMessage);

            navigate('/mes-contrats');
        } catch (error) {
            toast.error('Erreur lors de la création de la demande d\'assistance');
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="container mt-5">
            <h2 className="text-center mb-4">Faire une demande d'assistance</h2>
            {contractId && (
                <div className="alert alert-info">
                    Assistance du contrat : {contractId}
                </div>
            )}
            <form onSubmit={handleSubmit}>
                <div className="mb-3">
                    <label htmlFor="type" className="form-label">Type d'assistance</label>
                    <select
                        className="form-control"
                        id="type"
                        value={type}
                        onChange={(e) => setType(e.target.value)}
                        required
                    >
                        <option value="">Sélectionnez un type d'assistance</option>
                        {assistanceTypes.map((assistanceType) => (
                            <option key={assistanceType.value} value={assistanceType.value}>
                                {assistanceType.label}
                            </option>
                        ))}
                    </select>
                </div>
                <div className="mb-3">
                    <label htmlFor="description" className="form-label">Description</label>
                    <textarea
                        className="form-control"
                        id="description"
                        value={description}
                        onChange={(e) => setDescription(e.target.value)}
                        required
                    ></textarea>
                </div>
                <button type="submit" className="btn btn-primary" disabled={loading}>
                    {loading ? 'Envoi...' : 'Envoyer'}
                </button>
            </form>
        </div>
    );
};

export default AssistanceRequest;