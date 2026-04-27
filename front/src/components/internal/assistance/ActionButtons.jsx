import React from 'react';
import ButtonIcon from "../../shared/ButtonIcone";

const ActionButtons = ({assistanceId, onAccept, onReject}) => {
    return (
        <div className="d-flex">
            <ButtonIcon className="btn btn-sm btn-success" icon="bi bi-check-circle" onClick={() => onAccept(assistanceId)}
                        title="Accepter la demande"/>
            <ButtonIcon className="btn btn-sm btn-danger" icon="bi bi-x-circle" onClick={() => onReject(assistanceId)} title="Rejeter la demande"/>
        </div>
    );
};

export {ActionButtons};