import axios from "../../auth/AxiosConfig";
import {handleError} from "../../utils/ErrorHandler";
import {APIs} from "../../../config/constants";

const API_BASE_URL = APIs.API_BASE_URL;
const FILES = '/files';
const END_POINT_ASSISTANCE = '/api/assistances';

const API_URL_ASSISTANCE_FILES = `${API_BASE_URL}${END_POINT_ASSISTANCE}${FILES}`;
const API_URL_ASSISTANCE = `${API_BASE_URL}${END_POINT_ASSISTANCE}`;

const createAssistanceFile = async (data) => {
    try {
        const response = await axios.post(API_URL_ASSISTANCE_FILES, data);
        return response.data;
    } catch (error) {
        handleError(error, "création de l'AssistanceFile");
    }
};

const assignAssistance = async (assistanceId, employeeId, status) => {
    try {
        const response = await axios.post(`${API_URL_ASSISTANCE}/${assistanceId}/${employeeId}/status`, status, {
            headers: {
                'Content-Type': 'application/json'
            }
        });
        return response.data;
    } catch (error) {
        handleError(error, "mise à jour du statut de la demande d'assistance");
    }
};
const closeAssistanceFile = async (fileId) => {
    try {
        const response = await axios.put(`${API_URL_ASSISTANCE_FILES}/${fileId}/close`);
        return response.data;
    } catch (error) {
        console.error('Error closing assistance file:', error);
        throw error;
    }
};

const getAssistances = async () => {
    try {
        const response = await axios.get(API_URL_ASSISTANCE);
        return response.data;
    } catch (error) {
        handleError(error, "récupération des demandes d'assistance");
    }
};

const getAssistanceFile = async (assistanceFileId) => {
    try {
        const response = await axios.get(`${API_URL_ASSISTANCE_FILES}/${assistanceFileId}`);
        return response.data;
    } catch (error) {
        handleError(error, "récupération de dossier d'assistance");
    }
};

const recordAction = async (assistanceId, action) => {
    try {
        const response = await axios.post(`${API_URL_ASSISTANCE}/${assistanceId}/actions`, {action});
        return response.data;
    } catch (error) {
        handleError(error, "enregistrement de l'action");
    }
};

const addComment = async (assistanceId, comment) => {
    try {
        const response = await axios.post(`${API_URL_ASSISTANCE}/${assistanceId}/commentaire/${comment}`);
        return response.data;
    } catch (error) {
        handleError(error, "ajout du commentaire");
    }
};

const notifyClient = async (clientId, message) => {
    try {
        const response = await axios.post(`${API_URL_ASSISTANCE}/notify`, {clientId, message});
        return response.data;
    } catch (error) {
        handleError(error, "notification du client");
    }
};

const AssistanceService = {
    createAssistanceFile,
    getAssistances,
    closeAssistanceFile,
    assignAssistance,
    recordAction,
    notifyClient,
    addComment,
    getAssistanceFile,
};

export default AssistanceService;