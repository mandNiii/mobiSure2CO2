import axios from "../../../auth/AxiosConfig";
import {handleError} from "../../../utils/ErrorHandler";
import {APIs} from "../../../../config/constants";

const API_BASE_URL = APIs.API_BASE_URL;

const END_POINT_INTERNAL_USER = '/api/internalUser';

const END_POINT_NOTIFICATION = '/api/notifications';

const API_URL_INTERNAL_USER = `${API_BASE_URL}${END_POINT_INTERNAL_USER}`;

const API_URL_NOTIFICATIONS = `${API_BASE_URL}${END_POINT_NOTIFICATION}`;

const getUsers = async () => {
    try {
        const response = await axios.get(`${API_URL_INTERNAL_USER}/getSubscribers`);
        return response.data;
    } catch (error) {
        handleError(error, "Erreur lors de la récupération des utilisateurs");
    }
};

const updateUser = async (userId, updatedUser) => {
    try {
        const response = await axios.put(`${API_URL_INTERNAL_USER}/user/${userId}`, updatedUser);
        return response.data;
    } catch (error) {
        handleError(error, "Erreur lors de la mise à jour de l'utilisateur");
    }
};

const getNotifs = async (internalUserId) => {
    try {
        const response = await axios.get(`${API_URL_NOTIFICATIONS}/user/${internalUserId}`);
        return response.data;
    } catch (error) {
        handleError(error, "Erreur lors de la récupération des notifications");
    }
};

const markNotifsAsRead = async (internalUserId) => {
    try {
        const response = await axios.put(`${API_URL_NOTIFICATIONS}/markAsRead/${internalUserId}`);
        return response.data;
    } catch (error) {
        handleError(error, "Erreur lors du read des notifications");
    }
};

const notifyAppUser = async (userId, notification) => {
    try {
        const response = await axios.post(`${API_URL_NOTIFICATIONS}/notifyAppUser/${userId}`, notification);
        return response.data;
    } catch (error) {
        handleError(error, "Erreur lors de l'envoi de la notification");
    }
}


const gestionService = {
    getUsers,
    updateUser,
    getNotifs,
    markNotifsAsRead,
    notifyAppUser
}

export default gestionService;