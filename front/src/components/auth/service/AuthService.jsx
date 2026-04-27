import axios from 'axios';
import { handleError} from "../../utils/ErrorHandler";
import {APIs} from "../../../config/constants";

const API_BASE_URL = APIs.API_BASE_URL;
const END_POINT_AUTH = '/api/auth';
const API_URL = `${API_BASE_URL}${END_POINT_AUTH}`;


const register = async (userData) => {
    try {
        const response = await axios.post(`${API_URL}/register`, userData);
        return response.data;
    } catch (error) {
        handleError(error, "register");
    }
};

const login = async (email, password) => {
    try {
        const response = await axios.post(`${API_URL}/login`, { email, password });
        return response.data;
    } catch (error) {
        handleError(error, "login");
    }
};

const isTokenValid = async (token) => {
    try {
        const response = await axios.post(`${API_URL}/validate-token`, token);
        return response.data;
    } catch (error) {
        return false;
    }
};

const changePassword = async (userId, token, newPassword) => {
    try {
        const response = await axios.post(
            `${API_URL}/change-password`, { userId, token, newPassword });
        return response.data;
    } catch (error) {
        handleError(error, "changePassword");
    }
};

const resetPassword = async (userEmail) => {
    try {
        return await axios.post(`${API_URL}/reset-password`, {userEmail});
    } catch (error) {
        handleError(error, "Erreur lors de la réinitialisation du mot de passe");
    }
};


const authService = {
    login,
    register,
    isTokenValid,
    changePassword,
    resetPassword
};


export default authService;