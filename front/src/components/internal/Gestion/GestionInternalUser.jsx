import React, { useState, useEffect } from "react";
import UserTable from "./UserTable";
import GestionService from "./services/GestionService";
import {AUTHORITIES} from "../../../config/constants";

const GestionInternalUser = () => {

  const [users, setUsers] = useState([]);
  const [isLoading, setIsLoading] = useState(false);

  const fetchUsers = async () => {
    setIsLoading(true);
    try {
      const userList = await GestionService.getUsers();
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
        <h1>Gestion des clients</h1>
      </div>
      <p className="text-muted">
        Gérer les clients inscrits et leurs informations associées.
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
            service={GestionService}
            editorRole={AUTHORITIES.INTERNAL}
            onUpdateSuccess={handleUpdateSuccess}
            fetchUsers={fetchUsers}
        />
      )}
    </div>
  );
};

export default GestionInternalUser;