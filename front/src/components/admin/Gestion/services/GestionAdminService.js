import axios from "../../../auth/AxiosConfig";
import { handleError } from "../../../utils/ErrorHandler";
import { APIs } from "../../../../config/constants";

const API_BASE_URL = APIs.API_BASE_URL;
const END_POINT_ADMIN = "/api/admin";

const API_URL = `${API_BASE_URL}${END_POINT_ADMIN}`;

const getAllUsers = async () => {
    try {
        const response = await axios.get(`${API_URL}/allUsers`);
        return response.data;
    } catch (error) {
        handleError(error, "Erreur lors de la récupération des utilisateurs");
    }
};

const updateUser = async (userId, updatedUser) => {
    try {
        const response = await axios.put(`${API_URL}/user/${userId}`, updatedUser);
        return response.data;
    } catch (error) {
        handleError(error, "Erreur lors de la mise à jour de l'utilisateur");
    }
};

const deleteUser = async (userId) => {
    try {
        return await axios.delete(`${API_URL}/user/${userId}`);
    } catch (error) {
        handleError(error, "Erreur lors de la suppression de l'utilisateur");
    }
};

const createInternalUser = async (internalUser) => {
    try {
        return await axios.post(`${API_URL}/internalUser`, internalUser);
    } catch (error) {
        handleError(error, "Erreur lors de la création du conseiller");
    }
};

const gestionAdminService = {
    getAllUsers,
    updateUser,
    deleteUser,
    createInternalUser,
};

export default gestionAdminService;