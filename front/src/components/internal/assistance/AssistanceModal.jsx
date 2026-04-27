import { Modal, Button, Badge } from "react-bootstrap";
import AssistanceTypes from "../../shared/AssistanceTypes";
import AssistanceStatus from "../../shared/AssistanceStatus";
import CommentSection from "./CommentSection";
import { BsCalendar2Date, BsPersonLinesFill, BsCheckCircle, BsPhone, BsBoxArrowLeft } from "react-icons/bs";
import {formatDate} from "../../contract/utils/DateFormater";

const AssistanceModal = ({
                             assistance,
                             onCloseModal,
                             onCallClient,
                             onCloseAssistanceFile,
                         }) => {
    const { assistanceFile } = assistance;

    const statusColor = {
        PENDING: 'warning',
        IN_PROGRESS: 'primary',
        APPROVED: 'success',
        REJECTED: 'danger'
    };

    return (
        <Modal show onHide={onCloseModal} centered size="lg">
            <Modal.Header closeButton className="bg-primary text-white">
                <Modal.Title>
                    <BsPersonLinesFill className="me-2" />
                    Détails de l’assistance
                </Modal.Title>
            </Modal.Header>

            <Modal.Body className="bg-light">
                <div className="mb-3">
                    <h6 className="fw-bold mb-2">Informations générales</h6>
                    <div className="p-3 bg-white rounded shadow-sm">
                        <p className="mb-1"><strong>📝 Description :</strong> {assistance.description}</p>
                        <p className="mb-1"><strong>📌 Type :</strong> {AssistanceTypes[assistance.type]}</p>
                        <p className="mb-1"><strong><BsCalendar2Date /> Date de demande :</strong> {new Date(assistance.requestDate).toLocaleString()}</p>
                        <p className="mb-0">
                            <strong><BsCheckCircle /> Statut :</strong>{" "}
                            <Badge bg={statusColor[assistance.status] || 'secondary'}>
                                {AssistanceStatus[assistance.status]}
                            </Badge>
                        </p>
                    </div>
                </div>

                {assistanceFile && (
                    <>
                        <div className="mb-4">
                            <h6 className="fw-bold mb-2">Dossier associé</h6>
                            <div className="p-3 bg-white rounded shadow-sm">
                                <p className="mb-1"><strong>📂 Ouvert le :</strong> {formatDate(assistanceFile.openingDate)}</p>
                                {assistanceFile.closingDate && (
                                    <p className="mb-0"><strong>✅ Clôturé le :</strong> {formatDate(assistanceFile.closingDate)}</p>
                                )}
                            </div>
                        </div>

                        <CommentSection assistanceFile={assistanceFile} />
                    </>
                )}
            </Modal.Body>

            <Modal.Footer className="bg-white d-flex justify-content-between">
                <div className="d-flex gap-2">
                    {assistance.status === "IN_PROGRESS" && assistanceFile && !assistanceFile.closingDate && (
                        <>
                            <Button variant="outline-primary" onClick={onCallClient}>
                                <BsPhone className="me-2" />
                                Appeler le client
                            </Button>
                            <Button
                                variant="danger"
                                onClick={() => onCloseAssistanceFile(assistanceFile.id)}
                            >
                                <BsBoxArrowLeft className="me-2" />
                                Clôturer le dossier
                            </Button>
                        </>
                    )}
                </div>
                <Button variant="secondary" onClick={onCloseModal}>
                    Fermer
                </Button>
            </Modal.Footer>
        </Modal>
    );
};

export { AssistanceModal };