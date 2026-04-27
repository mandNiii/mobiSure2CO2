import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../../../auth/AuthContext';
import ContractService from '../../service/ContractService';
import CardWithIcone from '../../../shared/CardWithIcone';

const MesDevisWidget = () => {
    const { isAuthenticated } = useAuth();
    const [devis, setDevis] = useState([]);
    const navigate = useNavigate();

    useEffect(() => {
        const fetchDevis = async () => {
            if (isAuthenticated) {
                const data = await ContractService.getMyDevis();
                setDevis(data);
            }
        };
        fetchDevis();
    }, [isAuthenticated]);

    const handleFaireUnNouveauDevis = () => {
        navigate('/createDevis');
    };

    const devisOptions = [
        { icon: 'bi-car-front', title: 'Devis Automobile', type: 'auto' },
        { icon: 'bi-bicycle', title: 'Devis 2 roues', type: 'moto' },
        { icon: 'bi-house-door', title: 'Devis Habitation', type: 'habitation' },
        { icon: 'bi-heart-pulse', title: 'Devis Santé', type: 'sante' },
        { icon: 'bi-cash-stack', title: 'Simulation Crédit', type: 'credit' },
        { icon: 'bi-grid-3x3-gap', title: 'Voir plus de produits', type: 'produits' },
    ];

    return (
        <div className="container mt-4">
            <div className="card shadow-sm mb-4">
                <div className="card-header text-center bg-primary text-white">
                    <h5 className="mb-0">Mes devis en cours</h5>
                </div>
                <div className="card-body">
                    {isAuthenticated && devis.length === 0 && (
                        <div className="mb-3">
                            <p className="text-center text-muted">
                                Vous n'avez aucun devis en cours pour le moment.
                            </p>
                        </div>
                    )}
                    {isAuthenticated && devis.length > 0 && (
                        <div className="mb-3">
                            <ul className="list-group">
                                {devis.map((devisItem, index) => (
                                    <li key={index} className="list-group-item">
                                        {devisItem.title}
                                    </li>
                                ))}
                            </ul>
                        </div>
                    )}
                </div>
                <div className="card-footer bg-light text-center mt-4">
                    <div className="p-3">
                        <h6 className="text-muted mb-4">Faire un nouveau devis</h6>
                        <div className="row g-3">
                            {devisOptions.map((option) => (
                                <CardWithIcone
                                    key={option.type}
                                    iconClass={option.icon}
                                    title={option.title}
                                    description=""
                                    onClick={handleFaireUnNouveauDevis}
                                />
                            ))}
                        </div>
                    </div>
                </div>
            </div>
        </div>
    );
};

export default MesDevisWidget;