import React, { useEffect, useState, useCallback } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../../../auth/AuthContext';
import ContractService from '../../../contract/service/ContractService';
import AssistancesTable from "../assistances/AssistancesTable";
import { getCompensationActivities } from "../../../contract/utils/CompensationActivities";
import {
    FaCar, FaBicycle, FaMotorcycle, FaPlane, FaTrain, FaBus, FaShieldAlt, FaCogs
} from 'react-icons/fa';
import { MdElectricScooter } from 'react-icons/md';
import {
    BsCalendar, BsCurrencyEuro, BsCloud, BsChevronDown, BsChevronUp
} from 'react-icons/bs';

import { Spinner, Badge, Button, Collapse } from 'react-bootstrap';
import {formatDate} from "../../../contract/utils/DateFormater";

const MesContracts = () => {
    const { user } = useAuth();
    const [contracts, setContracts] = useState([]);
    const [loading, setLoading] = useState(true);
    const [expandedContractRef, setExpandedContractRef] = useState(null);
    const [expandedAssistances, setExpandedAssistances] = useState(new Set());
    const navigate = useNavigate();

    const getTransportationIcon = (type) => {
        switch (type) {
            case 'CAR': return <FaCar className="me-2" />;
            case 'MOTORBIKE': return <FaMotorcycle className="me-2" />;
            case 'BIKE': return <FaBicycle className="me-2" />;
            case 'SCOOTER': return <MdElectricScooter className="me-2" />;
            case 'TRAIN': return <FaTrain className="me-2" />;
            case 'PLANE': return <FaPlane className="me-2" />;
            default: return <FaBus className="me-2" />;
        }
    };

    const fetchContracts = useCallback(async () => {
        if (!user) return;
        try {
            const data = await ContractService.getContractsByClient(user.id);
            setContracts(data);
        } catch (error) {
            console.error('Erreur lors de la récupération des contrats', error);
        } finally {
            setLoading(false);
        }
    }, [user]);

    useEffect(() => {
        fetchContracts();
    }, [fetchContracts]);

    const toggleAssistance = (ref) => {
        setExpandedAssistances(prev => {
            const next = new Set(prev);
            next.has(ref) ? next.delete(ref) : next.add(ref);
            return next;
        });
    };

    const handleCancelContract = async (referenceNumber) => {
        try {
            await ContractService.cancelContract(referenceNumber);
            await fetchContracts();
        } catch (error) {
            console.error('Erreur lors de la résiliation du contrat', error);
        }
    };

    if (loading) return <div className="text-center mt-5"><Spinner animation="border" /> Chargement des contrats...</div>;
    if (contracts.length === 0) return <div className="text-center mt-5">Aucun contrat trouvé.</div>;

    return (
        <div className="container mt-5">
            <h2 className="text-center mb-4"><FaShieldAlt className="me-2" />Mes Contrats</h2>
            {contracts.map(contract => {
                const isExpanded = expandedContractRef === contract.referenceNumber;
                const isAssistancesShown = expandedAssistances.has(contract.referenceNumber);

                return (
                    <div key={contract.referenceNumber} className="card mb-4 shadow-sm">
                        <div className="card-header d-flex justify-content-between align-items-center bg-light"
                             style={{ cursor: 'pointer' }}
                             onClick={() => setExpandedContractRef(isExpanded ? null : contract.referenceNumber)}>
                            <div>{getTransportationIcon(contract.transportationType)} <strong>Référence :</strong> {contract.referenceNumber}</div>
                            <div className="d-flex align-items-center gap-2">
                                <Badge bg={contract.status === 'CANCELED' ? 'danger' : (contract.status === 'ACTIVE' ? 'success' : 'secondary')}>
                                    {contract.status === 'CANCELED' ? 'Résilié' : 'Actif'}
                                </Badge>
                                {isExpanded ? <BsChevronUp /> : <BsChevronDown />}
                            </div>
                        </div>

                        <Collapse in={isExpanded}>
                            <div className="card-body">
                                <div className="row row-cols-1 row-cols-md-2 mb-4">
                                    <div className="col">
                                        <p><BsCalendar /> <strong>Souscription :</strong> {formatDate(contract.subscriptionDate)}</p>
                                        <p><BsCalendar /> <strong>Expiration :</strong> {formatDate(contract.expirationDate)}</p>
                                        {contract.lastModified && (
                                            <p><BsCalendar /> <strong>Dernière modification :</strong> {formatDate(contract.lastModified, true)}</p>
                                        )}
                                        <p><BsCurrencyEuro /> <strong>Montant :</strong> {contract.amount} €</p>
                                        <p><BsCloud /> <strong>Émissions CO₂ :</strong> {contract.co2Emissions} kg</p>
                                        <p><strong>Compensation carbone :</strong> {contract.carbonOffsetting
                                            ? <Badge bg="success">Oui</Badge>
                                            : <Badge bg="danger">Non</Badge>}
                                        </p>

                                        {contract.insuredPersons?.length > 0 && (
                                            <div className="mb-4">
                                                <h6 className="text-primary mb-2">👥 Autres personnes assurées</h6>
                                                <ul className="list-unstyled ms-3">
                                                    {contract.insuredPersons.map((person, idx) => (
                                                        <li key={idx} className="mb-1">
                                                            <Badge bg="info" className="me-2">#{idx + 1}</Badge>
                                                            <strong>{person.firstName}</strong> {person.lastName}
                                                        </li>
                                                    ))}
                                                </ul>
                                            </div>
                                        )}

                                        {contract.carbonOffsetting && (
                                            <div className="mt-5">
                                                <h6 className="text-success">🌿 Activités pour compenser</h6>
                                                <div className="row">
                                                    {getCompensationActivities(contract.co2Emissions).map((activity, idx) => (
                                                        <div key={idx} className="col-md-6 mb-3">
                                                            <div className="border rounded p-3 bg-white shadow-sm">
                                                                <strong>{activity.title}</strong>
                                                                <p className="mb-1">{activity.description}</p>
                                                                <Button variant="outline-primary" size="sm" disabled>
                                                                    Contactez mon conseiller
                                                                </Button>
                                                            </div>
                                                        </div>
                                                    ))}
                                                </div>
                                            </div>
                                        )}
                                    </div>
                                </div>

                                {contract.coverage && (
                                    <div className="mb-3">
                                        <h6><FaShieldAlt className="me-1" /> Couverture</h6>
                                        <ul className="mb-2">
                                            <li><strong>Nom :</strong> {contract.coverage.name}</li>
                                            <li><strong>Label :</strong> {contract.coverage.label}</li>
                                            <li><strong>Prix :</strong> {contract.coverage.price} €</li>
                                        </ul>
                                    </div>
                                )}

                                {contract.options?.length > 0 && (
                                    <div className="mb-3">
                                        <h6><FaCogs className="me-1" /> Options</h6>
                                        <ul>
                                            {contract.options.map((opt, idx) => (
                                                <li key={idx}><strong>{opt.name} :</strong> {opt.description}</li>
                                            ))}
                                        </ul>
                                    </div>
                                )}

                                <div className="d-flex flex-wrap gap-2 mt-3">
                                    <Button variant="outline-primary" onClick={() => toggleAssistance(contract.referenceNumber)}>
                                        {isAssistancesShown ? 'Masquer les assistances' : 'Voir les assistances'}
                                    </Button>

                                    {contract.status !== 'CANCELED' && (
                                        <>
                                            <Button variant="primary" onClick={() => navigate(`/demande-assistance/${contract.referenceNumber}`)}>
                                                Faire une demande d’assistance
                                            </Button>
                                            <Button variant="danger" onClick={() => handleCancelContract(contract.referenceNumber)}>
                                                Résilier mon contrat
                                            </Button>
                                        </>
                                    )}
                                </div>

                                <Collapse in={isAssistancesShown}>
                                    <div className="mt-4">
                                        <AssistancesTable assistances={contract.assistances} />
                                    </div>
                                </Collapse>
                            </div>
                        </Collapse>
                    </div>
                );
            })}
        </div>
    );
};

export default MesContracts;