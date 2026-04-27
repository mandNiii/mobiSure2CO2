import React from "react";
import { useAuth } from "../../auth/AuthContext";
import Notif from "../../shared/Notif";
import { GestionWidgetAdmin } from "../Gestion/GestionWidgetAdmin";
import CreateInternalUserWidget from "../Gestion/CreateInternalUserWidget";

const AdminDashBoard = () => {

    const { user } = useAuth();

    return (
        <div className="container mt-4">
            <div className="d-flex justify-content-between align-items-center mb-4">
                <h1 className="h3">Tableau de bord</h1>
                <div className="position-relative">
                    <Notif userId={user.id} />
                </div>
            </div>

            <div className="row g-4">
                {/* Widget de gestion des utilisateurs */}
                <div className="col-md-6 col-lg-4">
                    <GestionWidgetAdmin />
                </div>

                {/* Widget pour créer un conseiller */}
                <div className="col-md-6 col-lg-4">
                    <CreateInternalUserWidget />
                </div>
            </div>
        </div>
    );
};

export default AdminDashBoard;