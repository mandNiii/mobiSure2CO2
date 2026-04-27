import React, { useState } from "react";
import FieldValidationService from "../admin/FieldValidationService";

const UserEditModal = ({ user, editorRole, onUpdate, onClose }) => {

    const [formData, setFormData] = useState({ ...user, newPassword: "" });
    const [errors, setErrors] = useState({});

    const editableFields = FieldValidationService.getEditableFields(editorRole, user.role);

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFormData({ ...formData, [name]: value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        const validationErrors = {};
        editableFields.forEach((field) => {
            if (!formData[field] || formData[field].trim() === "") {
                validationErrors[field] = `${field} est obligatoire.`;
            }
        });

        if (Object.keys(validationErrors).length > 0) {
            setErrors(validationErrors);
            return;
        }
        await onUpdate(formData);
    };

    return (
        <div className="modal show d-block" style={{ backgroundColor: "rgba(0, 0, 0, 0.5)" }}>
            <div className="modal-dialog">
                <div className="modal-content">
                    <div className="modal-header">
                        <h5 className="modal-title">Modifier l'utilisateur</h5>
                        <button type="button" className="btn-close" onClick={onClose}></button>
                    </div>
                    <div className="modal-body">
                        <form onSubmit={handleSubmit}>
                            {editableFields.includes("firstName") && (
                                <div className="mb-3">
                                    <label htmlFor="firstName" className="form-label">Prénom</label>
                                    <input
                                        type="text"
                                        className={`form-control ${errors.firstName ? "is-invalid" : ""}`}
                                        id="firstName"
                                        name="firstName"
                                        value={formData.firstName}
                                        onChange={handleChange}
                                    />
                                    {errors.firstName && <div className="invalid-feedback">{errors.firstName}</div>}
                                </div>
                            )}

                            {editableFields.includes("lastName") && (
                                <div className="mb-3">
                                    <label htmlFor="lastName" className="form-label">Nom</label>
                                    <input
                                        type="text"
                                        className={`form-control ${errors.lastName ? "is-invalid" : ""}`}
                                        id="lastName"
                                        name="lastName"
                                        value={formData.lastName}
                                        onChange={handleChange}
                                    />
                                    {errors.lastName && <div className="invalid-feedback">{errors.lastName}</div>}
                                </div>
                            )}

                            {editableFields.includes("email") && (
                                <div className="mb-3">
                                    <label htmlFor="email" className="form-label">Email</label>
                                    <input
                                        type="email"
                                        className={`form-control ${errors.email ? "is-invalid" : ""}`}
                                        id="email"
                                        name="email"
                                        value={formData.email}
                                        onChange={handleChange}
                                    />
                                    {errors.email && <div className="invalid-feedback">{errors.email}</div>}
                                </div>
                            )}

                            {editableFields.includes("phoneNumber") && (
                                <div className="mb-3">
                                    <label htmlFor="phoneNumber" className="form-label">Téléphone</label>
                                    <input
                                        type="text"
                                        className={`form-control ${errors.phoneNumber ? "is-invalid" : ""}`}
                                        id="phoneNumber"
                                        name="phoneNumber"
                                        value={formData.phoneNumber}
                                        onChange={handleChange}
                                    />
                                    {errors.phoneNumber && <div className="invalid-feedback">{errors.phoneNumber}</div>}
                                </div>
                            )}

                            {editableFields.includes("address") && (
                                <div className="mb-3">
                                    <label htmlFor="address" className="form-label">Adresse</label>
                                    <input
                                        type="text"
                                        className={`form-control ${errors.address ? "is-invalid" : ""}`}
                                        id="address"
                                        name="address"
                                        value={formData.address}
                                        onChange={handleChange}
                                    />
                                    {errors.address && <div className="invalid-feedback">{errors.address}</div>}
                                </div>
                            )}
                            <button type="submit" className="btn btn-primary">Enregistrer</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    );
};

export default UserEditModal;