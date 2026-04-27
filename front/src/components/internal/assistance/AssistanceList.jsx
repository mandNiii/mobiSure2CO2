import React from "react";
import { BsCalendar2Date, BsEyeFill } from "react-icons/bs";
import { Badge, Button, Card, Col, Row } from "react-bootstrap";
import AssistanceTypes from "../../shared/AssistanceTypes";
import AssistanceStatus from "../../shared/AssistanceStatus";

const statusColor = {
    PENDING: "warning",
    IN_PROGRESS: "primary",
    APPROVED: "success",
    REJECTED: "danger"
};

const AssistanceList = ({ assistances, onAccept, onReject, onShowDetails }) => {
    if (assistances.length === 0) {
        return <p className="text-center text-muted">Aucune demande d’assistance pour le moment.</p>;
    }

    return (
        <Row className="g-4">
            {assistances.map((assistance) => (
                <Col key={assistance.id} xs={12} md={6} lg={4}>
                    <Card className="shadow-sm h-100">
                        <Card.Body>
                            <Card.Title className="text-primary fw-semibold">
                                {AssistanceTypes[assistance.type]}
                            </Card.Title>
                            <Card.Text className="mb-1">
                                <strong><BsCalendar2Date /> Date :</strong>{" "}
                                {new Date(assistance.requestDate).toLocaleString()}
                            </Card.Text>
                            <Card.Text className="mb-2">
                                <strong>Statut :</strong>{" "}
                                <Badge bg={statusColor[assistance.status] || "secondary"}>
                                    {AssistanceStatus[assistance.status]}
                                </Badge>
                            </Card.Text>

                            <div className="d-flex flex-wrap gap-2">
                                <Button
                                    variant="outline-primary"
                                    size="sm"
                                    onClick={() => onShowDetails(assistance)}
                                >
                                    <BsEyeFill className="me-1" />
                                    Voir les détails
                                </Button>

                                {assistance.status === "PENDING" && (
                                    <>
                                        <Button
                                            variant="success"
                                            size="sm"
                                            onClick={() => onAccept(assistance.id)}
                                        >
                                            Accepter
                                        </Button>
                                        <Button
                                            variant="outline-danger"
                                            size="sm"
                                            onClick={() => onReject(assistance.id)}
                                        >
                                            Rejeter
                                        </Button>
                                    </>
                                )}
                            </div>
                        </Card.Body>
                    </Card>
                </Col>
            ))}
        </Row>
    );
};

export { AssistanceList };