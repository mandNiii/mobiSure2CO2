import React, {useState} from "react";
import UserEditModal from "../../modal/UserEditModal";
import ConfirmationModal from "../../modal/ConfirmationModal";
import {AUTHORITIES} from "../../../config/constants";
import {normalizeRole} from "../../utils/NormalizeRoles";
import {toast} from "react-toastify";
import AuthService from "../../auth/service/AuthService";
import ButtonIcon from "../../shared/ButtonIcone";

const UserTable = ({users, editorRole, service, onUpdateSuccess, fetchUsers}) => {
    const [selectedUser, setSelectedUser] = useState(null);
    const [isEditModalOpen, setIsEditModalOpen] = useState(false);
    const [isConfirmModalOpen, setIsConfirmModalOpen] = useState(false);
    const [confirmAction, setConfirmAction] = useState(() => null);
    const [confirmMessage, setConfirmMessage] = useState("");
    const [searchTerm, setSearchTerm] = useState("");
    const [error, setError] = useState(null);

    const handleEdit = (user) => {
        setSelectedUser(user);
        setIsEditModalOpen(true);
    };

    const closeEditModal = () => {
        setSelectedUser(null);
        setIsEditModalOpen(false);
        setError(null);
    };

    const handleUpdate = async (updatedUser) => {
        try {
            const updatedData = await service.updateUser(updatedUser.id, updatedUser);
            onUpdateSuccess(updatedData);
            toast.success("Utilisateur mis à jour avec succès !");
            closeEditModal();
        } catch (error) {
            setError("Une erreur est survenue lors de la mise à jour de l'utilisateur.");
            toast.error("Erreur lors de la mise à jour de l'utilisateur.");
        }
    };

    const openConfirmModal = (message, action) => {
        setConfirmMessage(message);
        setConfirmAction(() => action);
        setIsConfirmModalOpen(true);
    };

    const handleResetPassword = (userEmail) => {
        openConfirmModal(
            "Êtes-vous sûr de vouloir réinitialiser le mot de passe de cet utilisateur ?",
            async () => {
                try {
                    await AuthService.resetPassword(userEmail);
                    toast.success("Mot de passe réinitialisé avec succès !");
                } catch (error) {
                    toast.error("Erreur lors de la réinitialisation du mot de passe.");
                } finally {
                    setIsConfirmModalOpen(false);
                }
            }
        );
    };

    const handleDelete = (userId) => {
        openConfirmModal(
            "Êtes-vous sûr de vouloir supprimer cet utilisateur ?",
            async () => {
                try {
                    await service.deleteUser(userId);
                    await fetchUsers();
                    toast.success("Utilisateur supprimé avec succès !");
                } catch (error) {
                    toast.error("Erreur lors de la suppression de l'utilisateur.");
                } finally {
                    setIsConfirmModalOpen(false);
                }
            }
        );
    };

    const filteredUsers = users.filter(
        (user) =>
            user.firstName.toLowerCase().includes(searchTerm.toLowerCase()) ||
            user.lastName.toLowerCase().includes(searchTerm.toLowerCase()) ||
            user.email.toLowerCase().includes(searchTerm.toLowerCase())
    );

    return (
        <>
            <div className="mb-3 d-flex justify-content-between align-items-center">
                <input
                    type="text"
                    className="form-control me-2"
                    style={{maxWidth: "300px"}}
                    placeholder="Rechercher par nom, prénom ou email..."
                    value={searchTerm}
                    onChange={(e) => setSearchTerm(e.target.value)}
                />
                <button className="btn btn-primary" onClick={fetchUsers}>
                    Rafraîchir
                </button>
            </div>

            <div className="table-responsive">
                <table className="table table-striped table-hover align-middle">
                    <thead className="table-primary">
                    <tr>
                        <th scope="col">Nom</th>
                        <th scope="col">Email</th>
                        <th scope="col">Adresse</th>
                        <th scope="col">Téléphone</th>
                        <th scope="col">Rôle</th>
                        <th scope="col" className="text-center">Actions</th>
                    </tr>
                    </thead>
                    <tbody>
                    {filteredUsers.length > 0 ? (
                        filteredUsers.map((user) => (
                            <tr key={user.id}>
                                <td>{user.firstName} {user.lastName}</td>
                                <td>{user.email}</td>
                                <td>{user.address}</td>
                                <td>{user.phoneNumber}</td>
                                <td>
                    <span className={`badge ${
                        user.role === AUTHORITIES.ADMIN
                            ? "bg-danger"
                            : user.role === AUTHORITIES.INTERNAL
                                ? "bg-primary"
                                : "bg-success"
                    }`}>
                      {normalizeRole(user.role)}
                    </span>
                                </td>
                                <td className="text-center">
                                    <ButtonIcon className="btn btn-warning btn-sm me-2" icon="bi bi-pencil"
                                                onClick={() => handleEdit(user)}
                                                title="Modifier les informations"/>

                                    {editorRole === AUTHORITIES.ADMIN && (
                                        <ButtonIcon className="btn btn-danger btn-sm me-2" icon="bi bi-trash"
                                                    onClick={() => handleDelete(user.id)}
                                                    title="supprimer l'utilisateur "/>

                                    )}
                                    {editorRole === AUTHORITIES.ADMIN && (
                                        <ButtonIcon className="btn btn-info btn-sm" icon="bi bi-envelope"
                                                    onClick={() => handleResetPassword(user.email)}
                                                    title="Modifier le mots de passe"/>
                                    )}
                                </td>
                            </tr>
                        ))
                    ) : (
                        <tr>
                            <td colSpan="6" className="text-center text-muted">Aucun utilisateur trouvé.</td>
                        </tr>
                    )}
                    </tbody>
                </table>
            </div>

            {isEditModalOpen && (
                <UserEditModal
                    user={selectedUser}
                    editorRole={editorRole}
                    onUpdate={handleUpdate}
                    onClose={closeEditModal}
                />
            )}

            {isConfirmModalOpen && (
                <ConfirmationModal
                    show={isConfirmModalOpen}
                    onClose={() => setIsConfirmModalOpen(false)}
                    onConfirm={confirmAction}
                    title="Confirmation requise"
                    message={confirmMessage}
                />
            )}

            {error && (
                <div className="alert alert-danger mt-3" role="alert">
                    {error}
                </div>
            )}
        </>
    );
};

export default UserTable;