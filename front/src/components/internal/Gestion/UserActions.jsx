import React from "react";
import ButtonIcon from "../../shared/ButtonIcone";

const UserActions = ({userId, userEmail, onEdit, onDelete, onResetPassword, isAdmin}) => {
    return (
        <div className="d-flex justify-content-center gap-2">
            <button
                className="btn btn-sm btn-warning"
                title="Modifier"
                onClick={() => onEdit(userId)}
            >
                <i className="bi bi-pencil-fill"></i>
            </button>
            {isAdmin && (
                <>
                    <ButtonIcon className="btn btn-sm btn-danger" icon="bi bi-trash-fill"
                                onClick={() => onDelete(userId)}
                                title="Supprimer"/>


                    <ButtonIcon className="btn btn-sm btn-info" icon="bi bi-shield-lock"
                                onClick={() => onResetPassword(userEmail)}
                                title="Réinitialiser le mot de passe"/>
                </>
            )}
        </div>
    );
};

export default UserActions;