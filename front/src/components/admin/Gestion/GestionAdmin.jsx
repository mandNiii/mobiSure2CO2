import React, { useState, useEffect } from "react";
import UserTable from "../../internal/Gestion/UserTable";
import GestionAdminService from "./services/GestionAdminService";
import { AUTHORITIES } from "../../../config/constants";

const GestionAdmin = () => {

    const [users, setUsers] = useState([]);
    const [isLoading, setIsLoading] = useState(false);

    const fetchUsers = async () => {
        setIsLoading(true);
        try {
            const userList = await GestionAdminService.getAllUsers();
            setUsers(userList);
        } catch (error) {
            console.error("Erreur lors de la récupération des utilisateurs", error);
        } finally {
            setIsLoading(false);
        }
    };

    const handleUpdateSuccess = (updatedUser) => {
        setUsers((prevUsers) =>
            prevUsers.map((user) =>
                user.id === updatedUser.id ? updatedUser : user
            )
        );
    };

    useEffect(() => {
        fetchUsers();
    }, []);

    return (
        <div className="container mt-5">
            <div className="d-flex justify-content-between align-items-center mb-4">
                <h1>Gestion des utilisateurs</h1>
            </div>
            <p className="text-muted">
                Gérer les utilisateurs inscrits et leurs informations associées.
            </p>
            {isLoading ? (
                <div className="d-flex justify-content-center">
                    <div className="spinner-border text-primary" role="status">
                        <span className="visually-hidden">Chargement...</span>
                    </div>
                </div>
            ) : (
                <UserTable
                    users={users}
                    service={GestionAdminService}
                    editorRole={AUTHORITIES.ADMIN}
                    onUpdateSuccess={handleUpdateSuccess}
                    fetchUsers={fetchUsers}
                />
            )}
        </div>
    );
};

export default GestionAdmin;