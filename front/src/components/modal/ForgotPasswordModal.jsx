import React, { useState } from "react";
import AuthService from "../auth/service/AuthService";
import { toast } from "react-toastify";

const ForgotPasswordModal = ({ show, onClose }) => {
    const [email, setEmail] = useState("");
    const [isSubmitting, setIsSubmitting] = useState(false);

    const handleSubmit = async (e) => {
        e.preventDefault();
        setIsSubmitting(true);
        try {
            // we add a delay to simulate the request even when the email is invalid
            // to avoid revealing existing emails :-)
            await Promise.all([
                AuthService.resetPassword(email),
                new Promise((resolve) => setTimeout(resolve, 2000)),
            ]);
            toast.success(
                "Si l'adresse e-mail est valide, un e-mail de réinitialisation vous sera envoyé."
            );
            onClose();
        } catch (error) {
            toast.error("Erreur lors de la demande de réinitialisation.");
        } finally {
            setIsSubmitting(false);
        }
    };

    if (!show) return null;

    return (
        <div
            className="modal d-flex align-items-center justify-content-center show"
            style={{ backgroundColor: "rgba(0, 0, 0, 0.5)" }}
        >
            <div className="modal-dialog modal-lg">
                <div className="modal-content border-0 shadow">
                    <div className="modal-header bg-light border-bottom-0">
                        <h5 className="modal-title text-primary">
                            <i className="bi bi-envelope-at me-2"></i>
                            Réinitialiser le mot de passe
                        </h5>
                        <button type="button" className="btn-close" onClick={onClose}></button>
                    </div>
                    <div className="modal-body">
                        <form onSubmit={handleSubmit}>
                            <div className="mb-4">
                                <label
                                    htmlFor="email"
                                    className="form-label text-secondary fw-semibold"
                                >
                                    Entrez l'adresse e-mail associée à votre compte pour recevoir un mot de passe temporaire.
                                </label>
                                <input
                                    type="email"
                                    id="email"
                                    className="form-control p-3"
                                    placeholder="exemple@domaine.com"
                                    value={email}
                                    onChange={(e) => setEmail(e.target.value)}
                                    required
                                />
                            </div>
                            <div className="d-flex justify-content-end gap-2">
                                <button
                                    type="submit"
                                    className="btn btn-primary px-4"
                                    disabled={isSubmitting}
                                >
                                    {isSubmitting ? "Envoi..." : "Envoyer"}
                                </button>
                                <button
                                    type="button"
                                    className="btn btn-outline-secondary px-4"
                                    onClick={onClose}
                                >
                                    Annuler
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    );
};

export default ForgotPasswordModal;
