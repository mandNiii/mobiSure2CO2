import React from 'react';
import {Navigate} from 'react-router-dom';
import { useAuth } from './AuthContext';

const PrivateRoute = ({ element, requiredRoles }) => {

    const { isAuthenticated, isAuthChecked, user } = useAuth();

    // Ne jamais retirer ce check, sinon on pourrait afficher la page avant que l'authentification ne soit vérifiée
    if (!isAuthChecked) {
        return null;
    }

    if (!isAuthenticated) {
        return <Navigate to="/home" />;
    }

    if (requiredRoles && (!user || !requiredRoles.includes(user.role))) {
        return <Navigate to="/home" />;
    }

    return element;

};

export default PrivateRoute;