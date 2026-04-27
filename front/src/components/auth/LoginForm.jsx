import React, { useState } from "react";
import AuthService from "./service/AuthService";
import { useNavigate } from "react-router-dom";
import { useAuth } from "./AuthContext";
import "../Form.css";
import { AUTHORITIES } from "../../config/constants";
import NewPasswordModal from "../modal/NewPasswordModal";
import ForgotPasswordModal from "../modal/ForgotPasswordModal";
import {toast} from "react-toastify";

const LoginForm = () => {

    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState(null);
    const [showModal, setShowModal] = useState(false);
    const [showForgotPasswordModal, setShowForgotPasswordModal] = useState(false);
    const [userId, setUserId] = useState(null);
    const [token, setToken] = useState(null);
    const navigate = useNavigate();
    const { login } = useAuth();

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const response = await AuthService.login(email, password);
            if (response && response.token) {
                if (response.user.hasToChangePassword) {
                    setUserId(response.user.id);
                    setToken(response.token);
                    setError(null);
                    setShowModal(true);
                } else {
                    login(response.token, response.user);
                    handleRedirectByRole(response.user.role);
                }
            }
        } catch (err) {
            setError(err.message);
        }
    };

    const handleRegister = () => {
        navigate("/register");
    };

    const handleOnClose = () => {
        setShowModal(false);
        setError(null);
    };

    const handleRedirectByRole = (role) => {
        switch (role) {
            case AUTHORITIES.INTERNAL:
                navigate("/advisor");
                break;
            case AUTHORITIES.ADMIN:
                navigate("/adminHome");
                break;
            case AUTHORITIES.CLIENT:
                navigate("/clientHome");
                break;
            default:
                navigate("/home");
                break;
        }
    };

    const handlePasswordChange = async (e) => {

        e.preventDefault();
        const newPassword = e.target.newPassword.value;
        const confirmPassword = e.target.confirmPassword.value;

        if (newPassword !== confirmPassword) {
            setError("Les mots de passe ne correspondent pas.");
            return;
        }

        try {
            await AuthService.changePassword(userId, token, newPassword);
            setShowModal(false);
            setPassword("");
            toast.success("Votre mot de passe a été changé avec succès.");
            navigate("/login");
        } catch (err) {
            setError(err.message || "Une erreur s'est produite.");
        }
    };

    return (
        <div className="centered-form-container">
            <div className="centered-form">
                <h2>Login</h2>
                {error && <div className="error-message">{error}</div>}
                <form onSubmit={handleSubmit}>
                    <div className="form-group">
                        <label>Email</label>
                        <input
                            type="email"
                            value={email}
                            onChange={(e) => setEmail(e.target.value)}
                            required
                        />
                    </div>
                    <div className="form-group">
                        <label>Password</label>
                        <input
                            type="password"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)}
                            required
                        />
                    </div>
                    <div className="button-group">
                        <button type="submit" className="button-submit">Login</button>
                        <button type="button" className="button-register" onClick={handleRegister}>
                            Register
                        </button>
                    </div>
                </form>
                <button
                    className="forgot-password-link btn btn-link"
                    onClick={() => setShowForgotPasswordModal(true)}
                >
                    Mot de passe oublié ?
                </button>
            </div>
            {showModal && (
                <NewPasswordModal
                    onSubmit={handlePasswordChange}
                    onClose={handleOnClose}
                    error={error}
                />
            )}
            {showForgotPasswordModal && (
                <ForgotPasswordModal
                    show={showForgotPasswordModal}
                    onClose={() => setShowForgotPasswordModal(false)}
                />
            )}
        </div>
    );
};

export default LoginForm;