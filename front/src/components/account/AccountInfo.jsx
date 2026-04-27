import React from "react";
import { useNavigate } from "react-router-dom";
import { useAuth } from "../auth/AuthContext";
import { FontAwesomeIcon } from "@fortawesome/react-fontawesome";
import { faUserCircle } from "@fortawesome/free-solid-svg-icons";

import "./AccountInfo.css";
import {AUTHORITIES} from "../../config/constants";

const AccountInfo = () => {

    const { user } = useAuth();
    const navigate = useNavigate();

    const handleProfileClick = () => {
        navigate("/profile");
    };

    if (!user) {
        console.error("User data is missing in AccountInfo.");
        return null;
    }

    const getRoleText = () => {
        if (user.role === AUTHORITIES.CLIENT) {
            return `Assuré : ${user.firstName} ${user.lastName}`;
        }
        if (user.role === AUTHORITIES.INTERNAL) {
            return `Conseiller : ${user.firstName} ${user.lastName}`;
        }
        return "Utilisateur inconnu";
    };

    return (
        <div
            className="account-info d-flex align-items-center ms-auto"
            onClick={handleProfileClick}
            title={getRoleText()}
        >
            <FontAwesomeIcon
                icon={faUserCircle}
                className="user-icon"
            />
            <span className="ms-2 text-light fw-bold">Mon profile</span>
        </div>
    );
};

export default AccountInfo;