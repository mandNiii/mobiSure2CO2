import React from "react";
import AssistanceTypes from "../../shared/AssistanceTypes";
import AssistanceStatus from "../../shared/AssistanceStatus";
import {Badge} from "react-bootstrap";
import {ActionButtons} from "./ActionButtons";
import ButtonIcon from "../../shared/ButtonIcone";


// Composant qui représente une ligne du tableau
const AssistanceRow = ({
                           assistance,
                           onAccept,
                           onReject,
                           onShowDetails,
                       }) => {
    return (
        <tr>
            <td>{AssistanceTypes[assistance.type]}</td>
            <td>{assistance.requestDate}</td>
            <td>
                <Badge
                    bg={
                        assistance.status === "PENDING"
                            ? "warning"
                            : assistance.status === "APPROVED"
                                ? "success"
                                : "danger"
                    }
                >
                    {AssistanceStatus[assistance.status]}
                </Badge>
            </td>
            <td>
                {assistance.status === "PENDING" ? (
                    <ActionButtons
                        assistanceId={assistance.id}
                        onAccept={onAccept}
                        onReject={onReject}
                    />
                ) : assistance.status === "IN_PROGRESS" && assistance.assistanceFile ? (
                    <ButtonIcon className="info" icon="bi bi-eye " onClick={() => onShowDetails(assistance)}
                                title="Ouvrir la demande d'assitance"/>
                ) : null}
            </td>
        </tr>
    );
};

export {AssistanceRow};