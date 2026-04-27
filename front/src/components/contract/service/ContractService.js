import axios from "../../auth/AxiosConfig";
import {handleError} from "../../utils/ErrorHandler";
import {APIs} from "../../../config/constants";

const API_BASE_URL = APIs.API_BASE_URL;
const END_POINT_CONTRACTS = '/api/contracts';
const END_POINT_CONTRACTS_TEMPLATES = '/api/contract-templates';
const END_POINT_ASSISTANCES = '/api/assistances';
const END_POINT_SUBSCRIBE = '/api/subscriptions';
const END_POINT_CALCULATE_FINAL_PRICE = '/final-price';

const API_URL_CONTRACTS = `${API_BASE_URL}${END_POINT_CONTRACTS}`;
const API_URL_CONTRACTS_TEMPLATES = `${API_BASE_URL}${END_POINT_CONTRACTS_TEMPLATES}`;
const API_URL_ASSISTANCES = `${API_BASE_URL}${END_POINT_ASSISTANCES}`;
const API_URL_SUBSCRIBE = `${API_BASE_URL}${END_POINT_SUBSCRIBE}`;
const API_URL_CALCULATE_FINAL_PRICE = `${API_BASE_URL}${END_POINT_SUBSCRIBE}${END_POINT_CALCULATE_FINAL_PRICE}`;

const getContractsByClient = async (clientId) => {
    try {
        const response = await axios.get(`${API_URL_CONTRACTS}/client/${clientId}`);
        return response.data;
    } catch (error) {
        handleError(error, "récupération des contrats");
    }
};

const getAssistancesByContractId = async (contractId) => {
    try {
        const response = await axios.get(`${API_URL_CONTRACTS}/${contractId}/assistances`);
        return response.data;
    } catch (error) {
        handleError(error, "récupération des demandes d'assistance");
    }
};

const createAssistanceRequest = async (data) => {
    try {
        const response = await axios.post(API_URL_ASSISTANCES, data);
        return response.data;
    } catch (error) {
        handleError(error, "création de la demande d'assistance");
    }
};

const getMyDevis = async (clientId) => {
    try {
        const response = await axios.get(`${API_BASE_URL}/getMyDevis?clientId=${clientId}`);
        return response.data;
    } catch (error) {
        handleError(error, "récupération des devis");
    }
  };

const getContractTemplates = async () => {
    try {
        const response = await axios.get(API_URL_CONTRACTS_TEMPLATES);
        return response.data;
    } catch (error) {
        handleError(error, "récupération des templates de contrats");
    }
};

const subscribeToContract = async (subscriptionRequest) => {
    try {
        return await axios.post(API_URL_SUBSCRIBE, subscriptionRequest);
    } catch (error) {
        handleError(error, "souscription a un contrats");
    }
}

const calculateFinalPrice = async (formData) => {
    try {
        const response = await axios.post(`${API_URL_CALCULATE_FINAL_PRICE}`, formData);
        return response.data;
    } catch (error) {
        handleError(error, "calcul du prix final");
    }
};

const cancelContract = async (referenceNumber) => {
    try {
        return await axios.post(`${API_URL_CONTRACTS}/${referenceNumber}/cancel`);
    } catch (error) {
        handleError(error, "annulation du contrat");
    }
};

const getContractByReference = async (referenceNumber) => {
    try {
        const response = await axios.get(`${API_URL_CONTRACTS}/${referenceNumber}/contractStatus`);
        return response.data;
    } catch (error) {
        handleError(error, "récupération du contrat");
    }
}

const ContractService = {
    getContractsByClient,
    getAssistancesByContractId,
    createAssistanceRequest,
    getMyDevis,
    getContractTemplates,
    subscribeToContract,
    calculateFinalPrice,
    cancelContract,
    getContractByReference
};

export default ContractService;