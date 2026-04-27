import React from "react";
import { useNavigate } from "react-router-dom";

export const GestionWidgetInternalUser = () => {

    const navigate = useNavigate();

    const handleNavigateToGestion = () => {
        navigate("/gestionInternalUser");
    };

    return (
        <div
            className="card shadow-sm p-3 h-100 d-flex align-items-center justify-content-center"
            style={{ cursor: "pointer" }}
            onClick={handleNavigateToGestion}
        >
            <div className="text-center">
                <i className="bi bi-people-fill fs-1 text-primary mb-3"></i>
                <h5 className="card-title">Gestion des clients</h5>
                <p className="card-text">
                    Gérer les clients inscrits et leur accès.
                </p>
            </div>
        </div>
    );
};