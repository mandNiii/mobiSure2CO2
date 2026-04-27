import React, { useEffect, useState } from 'react';
import { Table, Badge, Button, Spinner } from 'react-bootstrap';
import { BsChatDots, BsClock, BsPatchCheckFill } from 'react-icons/bs';
import AssistanceTypes from '../../../shared/AssistanceTypes';
import AssistanceStatus from '../../../shared/AssistanceStatus';
import AssistanceService  from "../../../internal/assistance/AssistanceService";
import {formatDate} from "../../../contract/utils/DateFormater";

const AssistancesTable = ({ assistances }) => {
    const [files, setFiles] = useState({});
    const [loading, setLoading] = useState(false);
    const [selectedComments, setSelectedComments] = useState(null);

    useEffect(() => {
        const fetchFiles = async () => {
            setLoading(true);
            try {
                const fetched = {};
                for (const assistance of assistances) {
                    if (assistance.assistanceFileId) {
                        const file = await AssistanceService.getAssistanceFile(assistance.assistanceFileId);
                        fetched[assistance.id] = file;
                    }
                }
                setFiles(fetched);
            } catch (e) {
                console.error("Erreur de récupération des fichiers d'assistance", e);
            } finally {
                setLoading(false);
            }
        };
        fetchFiles();
    }, [assistances]);

    const getBadgeVariant = (status) => {
        switch (status) {
            case 'PENDING': return 'warning';
            case 'APPROVED': return 'success';
            case 'CLOSED': return 'secondary';
            case 'REJECTED': return 'danger';
            case 'IN_PROGRESS': return 'primary';
            default: return 'dark';
        }
    };

    return (
        <>
            <h5 className="mt-4 mb-3">📋 Historique des demandes d’assistance</h5>
            {loading ? (
                <div className="text-center"><Spinner animation="border" /> Chargement...</div>
            ) : (
                <div className="table-responsive">
                    <Table striped hover className="align-middle shadow-sm">
                        <thead className="table-light">
                        <tr>
                            <th>Type</th>
                            <th>Date</th>
                            <th>Statut</th>
                            <th>Ouvert le</th>
                            <th>Clôturé le</th>
                            <th>Commentaires</th>
                        </tr>
                        </thead>
                        <tbody>
                        {assistances.map((a) => {
                            const file = files[a.id];
                            return (
                                <tr key={a.id}>
                                    <td><BsPatchCheckFill className="me-2 text-primary" />{AssistanceTypes[a.type]}</td>
                                    <td>{formatDate(new Date(a.requestDate))}</td>
                                    <td>
                                        <Badge bg={getBadgeVariant(a.status)}>{AssistanceStatus[a.status]}</Badge>
                                    </td>
                                    <td>{formatDate(file?.openingDate) || '-'}</td>
                                    <td>{formatDate(file?.closingDate) || '-'}</td>
                                    <td>
                                        {file?.comments?.length > 0 ? (
                                            <Button
                                                size="sm"
                                                variant="outline-info"
                                                onClick={() => setSelectedComments(file.comments)}
                                            >
                                                <BsChatDots className="me-1" />
                                                Voir ({file.comments.length})
                                            </Button>
                                        ) : (
                                            <span className="text-muted">Aucun</span>
                                        )}
                                    </td>
                                </tr>
                            );
                        })}
                        </tbody>
                    </Table>
                </div>
            )}

            {/* Section de commentaires */}
            {selectedComments && (
                <div className="mt-4">
                    <h6 className="mb-3"><BsClock className="me-2" />Commentaires du conseiller</h6>
                    <ul className="list-group">
                        {selectedComments.map((c, idx) => (
                            <li key={idx} className="list-group-item">
                                {c}
                            </li>
                        ))}
                    </ul>
                    <div className="text-end mt-3">
                        <Button variant="secondary" onClick={() => setSelectedComments(null)}>Fermer</Button>
                    </div>
                </div>
            )}
        </>
    );
};

export default AssistancesTable;
