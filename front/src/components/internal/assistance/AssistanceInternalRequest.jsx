import React, {useEffect, useState} from 'react';
import AssistanceService from './AssistanceService';
import {toast} from 'react-toastify';
import {useAuth} from '../../auth/AuthContext';
import {AssistanceModal} from "./AssistanceModal";
import {AssistanceList} from "./AssistanceList";
import ContractService from "../../contract/service/ContractService";

const AssistanceInternalRequests = () => {
    const [assistances, setAssistances] = useState([]);
    const [loading, setLoading] = useState(true);
    const [refresh, setRefresh] = useState(false);
    const [selectedAssistance, setSelectedAssistance] = useState(null);
    const {user} = useAuth();

    useEffect(() => {
        const fetchAssistances = async () => {
            try {
                const data = await AssistanceService.getAssistances();

                const assistancesFiltered = await Promise.all(
                    data.map(async (assistance) => {
                        try {
                            const status = await ContractService.getContractByReference(assistance.contractReferenceNumber);
                            if (!status || status === "CANCELED") {
                                return null;
                            }

                            if (assistance.status === "IN_PROGRESS" || assistance.status === "CLOSED") {
                                const assistanceFile = await AssistanceService.getAssistanceFile(assistance.id);
                                return { ...assistance, assistanceFile };
                            }

                            return assistance;
                        } catch (err) {
                            console.error(`Erreur de chargement pour le contrat lié à ${assistance.contractReferenceNumber}`, err);
                            return null;
                        }
                    })
                );
                setAssistances(assistancesFiltered.filter(a => a !== null));
            } catch (error) {
                console.error("Erreur lors de la récupération des demandes d'assistance", error);
            } finally {
                setLoading(false);
            }
        };

        fetchAssistances();
    }, [refresh]);

    const handleAccept = async (assistanceId) => {
        try {
            await AssistanceService.assignAssistance(
                assistanceId,
                user.id,
                "IN_PROGRESS"
            );

            const createdFile = await AssistanceService.createAssistanceFile({
                assistanceId: assistanceId,
                employeeId: user.id,
                openingDate: new Date(),
                closingDate: null,
                description: "Dossier ouvert pour assistance en cours.",
                financialTracking: 0.0,
                comments: [],
            });

            const newAssistanceFile = await AssistanceService.getAssistanceFile(
                createdFile.id
            );

            toast.success("Demande acceptée");
            setAssistances((prev) =>
                prev.map((a) =>
                    a.id === assistanceId
                        ? {...a, status: "IN_PROGRESS", assistanceFile: newAssistanceFile}
                        : a
                )
            );
        } catch (error) {
            toast.error("Erreur lors de l'acceptation");
        }
    };

    const handleReject = (assistanceId) => {
        setAssistances((prev) => prev.filter((a) => a.id !== assistanceId));
    };

    const closeAssistanceFile = async (fileId) => {
        try {
            await AssistanceService.closeAssistanceFile(fileId);
            toast.success("Dossier d'assistance fermé");
            setRefresh((prev) => !prev);
            setAssistances((prev) =>
                prev.map((assistance) =>
                    assistance.assistanceFile?.id === fileId
                        ? {
                            ...assistance,
                            assistanceFile: {
                                ...assistance.assistanceFile,
                                closingDate: new Date().toISOString().split("T")[0],
                            },
                        }
                        : assistance
                )
            );
            setSelectedAssistance(null);
        } catch (error) {
            toast.error("Erreur lors de la fermeture du dossier");
        }
    };

    const handleCallClient = () => {
        toast.info("Appel factice au client");
    };

    const openModal = (assistance) => {
        setSelectedAssistance(assistance);
    };

    const closeModal = () => {
        setSelectedAssistance(null);
    };

    return (
        <div className="container mt-5">
            <h2 className="text-center mb-4">Les demandes d'assistance</h2>
            {loading ? (
                <p className="text-center">Chargement en cours...</p>
            ) : (
                <AssistanceList
                    assistances={assistances}
                    onAccept={handleAccept}
                    onReject={handleReject}
                    onShowDetails={openModal}
                />
            )}

            {selectedAssistance && (
                <AssistanceModal
                    assistance={selectedAssistance}
                    onCloseModal={closeModal}
                    onCallClient={handleCallClient}
                    onCloseAssistanceFile={closeAssistanceFile}
                />
            )}
        </div>
    );
};

export default AssistanceInternalRequests;