import React, { useState } from "react";
import {useNavigate} from "react-router-dom";
import gestionAdminService from "./services/GestionAdminService";
import {AUTHORITIES} from "../../../config/constants";

const CreateInternalUserPage = () => {

    const navigate = useNavigate();

    const [formData, setFormData] = useState({
        login: "",
        password: "",
        email: "",
        phoneNumber: "",
        role: AUTHORITIES.INTERNAL,
        firstName: "",
        lastName: "",
        address: "",
    });

    const [successMessage, setSuccessMessage] = useState("");
    const [errorMessage, setErrorMessage] = useState("");

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFormData({ ...formData, [name]: value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            await gestionAdminService.createInternalUser(formData);
            setSuccessMessage("Le conseiller a été créé avec succès.");
            setFormData({
                login: "",
                password: "",
                email: "",
                phoneNumber: "",
                firstName: "",
                lastName: "",
                address: "",
            });
            setErrorMessage("");
            navigate("/adminHome");
        } catch (error) {
            setErrorMessage("Une erreur est survenue lors de la création du conseiller.");
            console.error("Erreur :", error);
        }
    };

    return (
        <div className="container mt-5">
            <h1>Créer un conseiller</h1>
            <p className="text-muted">Ajoutez les informations nécessaires pour créer un nouveau conseiller.</p>
            <form onSubmit={handleSubmit}>
                <div className="mb-3">
                    <label htmlFor="login" className="form-label">Login</label>
                    <input
                        type="text"
                        className="form-control"
                        id="login"
                        name="login"
                        value={formData.login}
                        onChange={handleChange}
                        required
                    />
                </div>
                <div className="mb-3">
                    <label htmlFor="password" className="form-label">Mot de passe</label>
                    <input
                        type="password"
                        className="form-control"
                        id="password"
                        name="password"
                        value={formData.password}
                        onChange={handleChange}
                        required
                    />
                </div>
                <div className="mb-3">
                    <label htmlFor="email" className="form-label">Email</label>
                    <input
                        type="email"
                        className="form-control"
                        id="email"
                        name="email"
                        value={formData.email}
                        onChange={handleChange}
                        required
                    />
                </div>
                <div className="mb-3">
                    <label htmlFor="phoneNumber" className="form-label">Téléphone</label>
                    <input
                        type="text"
                        className="form-control"
                        id="phoneNumber"
                        name="phoneNumber"
                        value={formData.phoneNumber}
                        onChange={handleChange}
                    />
                </div>
                <div className="mb-3">
                    <label htmlFor="firstName" className="form-label">Prénom</label>
                    <input
                        type="text"
                        className="form-control"
                        id="firstName"
                        name="firstName"
                        value={formData.firstName}
                        onChange={handleChange}
                        required
                    />
                </div>
                <div className="mb-3">
                    <label htmlFor="lastName" className="form-label">Nom</label>
                    <input
                        type="text"
                        className="form-control"
                        id="lastName"
                        name="lastName"
                        value={formData.lastName}
                        onChange={handleChange}
                        required
                    />
                </div>
                <div className="mb-3">
                    <label htmlFor="address" className="form-label">Adresse</label>
                    <input
                        type="text"
                        className="form-control"
                        id="address"
                        name="address"
                        value={formData.address}
                        onChange={handleChange}
                        required
                    />
                </div>
                <button type="submit" className="btn btn-primary">Créer</button>
            </form>
            {successMessage && (
                <div className="alert alert-success mt-3">{successMessage}</div>
            )}
            {errorMessage && (
                <div className="alert alert-danger mt-3">{errorMessage}</div>
            )}
        </div>
    );
};

export default CreateInternalUserPage;