import React from "react";
import { useAuth } from "../auth/AuthContext";
import { normalizeRole } from "../utils/NormalizeRoles";

const ProfilePage = () => {

    const { user } = useAuth();

    if (!user) {
        return (
            <div className="d-flex justify-content-center align-items-center" style={{ height: "100vh" }}>
                <div className="spinner-border text-primary" role="status">
                    <span className="visually-hidden">Loading...</span>
                </div>
            </div>
        );
    }

    return (
        <div className="container mt-5 d-flex justify-content-center">
            <div className="card shadow-lg" style={{ width: "30rem" }}>
                <div className="card-header bg-primary text-white text-center">
                    <h4>Profil utilisateur</h4>
                </div>
                <div className="card-body">
                    <div className="text-center mb-4">
                        <i className="bi bi-person-circle" style={{ fontSize: "4rem", color: "#007bff" }}></i>
                    </div>
                    <ul className="list-group list-group-flush">
                        <li className="list-group-item">
                            <strong>Prénom :</strong> {user.firstName}
                        </li>
                        <li className="list-group-item">
                            <strong>Nom de famille :</strong> {user.lastName}
                        </li>
                        <li className="list-group-item">
                            <strong>Email :</strong> {user.email}
                        </li>
                        <li className="list-group-item">
                            <strong>Rôle :</strong> {normalizeRole(user.role)}
                        </li>
                    </ul>
                </div>
            </div>
        </div>
    );
};

export default ProfilePage;