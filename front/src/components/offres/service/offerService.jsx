import axios from "../../auth/AxiosConfig";
import {handleError} from "../../utils/ErrorHandler";
import {APIs} from "../../../config/constants";

const API_BASE_URL = APIs.API_BASE_URL;
const END_POINT_CONTRACTS = '/api/contract-templates';
const END_POINT_NOTIFICATIONS = '/api/notifications';
const END_POINT_NOTIFYALLADVISORS = '/notifyAllAdvisors';

const API_URL_CONTRACT = `${API_BASE_URL}${END_POINT_CONTRACTS}`;
const API_URL_NOTIFICATIONS = `${API_BASE_URL}${END_POINT_NOTIFICATIONS}`;
const getoffers  = async () => {
    try {
        const response = await axios.get(`${API_URL_CONTRACT}`);
        return response.data;
    } catch (error) {
        handleError(error, "récupération des contracts");
    }
};

const notifyAllAdvisors  = async (message) => {
    try {
        const response = await axios.post(`${API_URL_NOTIFICATIONS}${END_POINT_NOTIFYALLADVISORS}`, message, {
            headers: { "Content-Type": "text/plain" },
        });
        return response.data;
    } catch (error) {
        handleError(error, "Échec de l'envoi de la notification aux conseillers");
    }
};



const OfferServices = {
    getoffers,
    notifyAllAdvisors,
    
};

export default OfferServices;