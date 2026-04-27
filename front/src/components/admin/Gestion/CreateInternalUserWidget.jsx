import React from "react";
import { useNavigate } from "react-router-dom";

const CreateInternalUserWidget = () => {
    const navigate = useNavigate();

    const handleNavigateToCreateInternalUser = () => {
        navigate("/createInternalUser");
    };

    return (
        <div
            className="card shadow-sm p-3 h-100 d-flex align-items-center justify-content-center"
            style={{ cursor: "pointer" }}
            onClick={handleNavigateToCreateInternalUser}
        >
            <div className="text-center">
                <i className="bi bi-person-plus-fill fs-1 text-success mb-3"></i>
                <h5 className="card-title">Créer un conseiller</h5>
                <p className="card-text">
                    Ajoutez un nouveau conseiller au système en quelques clics.
                </p>
            </div>
        </div>
    );
};

export default CreateInternalUserWidget;