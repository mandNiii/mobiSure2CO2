import React from "react";

const NewPasswordModal = ({ onSubmit, onClose, error }) => (
    <div className="modal show d-block" style={{ backgroundColor: "rgba(0, 0, 0, 0.5)" }}>
        <div className="modal-dialog modal-dialog-centered">
            <div className="modal-content">
                <div className="modal-header">
                    <h5 className="modal-title">Changer votre mot de passe</h5>
                    <button type="button" className="btn-close" onClick={onClose}></button>
                </div>
                <div className="modal-body">
                    {error && <div className="alert alert-danger">{error}</div>}
                    <p className="text-danger fst-italic">
                        Veuillez changer votre mot de passe temporaire par un nouveau pour pouvoir accéder à votre compte.
                    </p>
                    <form onSubmit={onSubmit}>
                        <div className="mb-3">
                            <label htmlFor="newPassword" className="form-label">Nouveau mot de passe</label>
                            <input
                                type="password"
                                className="form-control"
                                id="newPassword"
                                name="newPassword"
                                required
                            />
                        </div>
                        <div className="mb-3">
                            <label htmlFor="confirmPassword" className="form-label">Confirmer le mot de passe</label>
                            <input
                                type="password"
                                className="form-control"
                                id="confirmPassword"
                                name="confirmPassword"
                                required
                            />
                        </div>
                        <div className="text-end">
                            <button type="submit" className="btn btn-success">Confirmer</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
);

export default NewPasswordModal;