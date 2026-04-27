import React from "react";
import { useNavigate } from "react-router-dom";
import Notif from "../../shared/Notif";
import PriorityTask from "./PriorityTasks";
import { GestionWidgetInternalUser } from "../Gestion/GestionWidgetInternalUser";
import { useAuth } from "../../auth/AuthContext";

const InternalUserDashBoard = () => {
    const { user } = useAuth();
    const navigate = useNavigate();

    const handleViewAssistances = () => {
        navigate("/advisor/assistances");
    };

    return (
        <div className="container mt-4">
            <div className="d-flex justify-content-between align-items-center mb-4">
                <h1 className="h3">Tableau de bord</h1>
                <div className="position-relative">
                    <Notif userId={user.id} />
                </div>
            </div>

            <div className="row g-4">
                <div className="col-12">
                    <PriorityTask />
                </div>
                <div className="col-md-6 col-lg-4">
                    <GestionWidgetInternalUser />
                </div>
                <div className="col-md-6 col-lg-4">
                    <div
                        className="card shadow-sm p-3 h-100 d-flex align-items-center justify-content-center"
                        style={{ cursor: "pointer" }}
                        onClick={handleViewAssistances}
                    >
                        <div className="text-center">
                            <i className="bi bi-list-task fs-1 text-primary mb-3"></i>
                            <h5 className="card-title">Voir les demandes d'assistance</h5>
                            <p className="card-text">
                                Consultez et gérez les demandes d'assistance des clients.
                            </p>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    );
};

export default InternalUserDashBoard;