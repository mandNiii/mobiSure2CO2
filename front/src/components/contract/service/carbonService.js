import axios from "../../auth/AxiosConfig";
import { handleError } from "../../utils/ErrorHandler";
import { APIs } from "../../../config/constants";

const API_BASE_URL = APIs.API_BASE_URL;
const END_POINT_CARBON = '/api/carbon';
const API_URL_CARBON = `${API_BASE_URL}${END_POINT_CARBON}`;

/**
 * Récupère la liste des marques de véhicule (GET /vehicles/brands)
 */
const getVehicleBrands = async () => {
    try {
        const response = await axios.get(`${API_URL_CARBON}/vehicles/brands`);
        return response.data; // Liste des marques
    } catch (error) {
        handleError(error, "Erreur lors de la récupération des marques de véhicule");
    }
};

/**
 * Récupère la liste des modèles pour une marque donnée (GET /vehicles/models?make=)
 * @param {string} make - Nom de la marque
 */
const getVehicleModels = async (make) => {
    try {
        const response = await axios.get(`${API_URL_CARBON}/vehicles/models`, {
            params: { make },
        });
        return response.data; // Liste des modèles (strings)
    } catch (error) {
        handleError(error, "Erreur lors de la récupération des modèles de véhicule");
    }
};

/**
 * Récupère les codes IATA pour un pays donné (GET /airports/iata?country=)
 * @param {string} country - Nom du pays
 */
const getIataCodesForCountry = async (country) => {
    try {
        const response = await axios.get(`${API_URL_CARBON}/airports/iata`, {
            params: { country },
        });
        return response.data; // Liste de codes IATA
    } catch (error) {
        handleError(error, "Erreur lors de la récupération des codes IATA pour le pays");
    }
};

/**
 * Récupère les détails d'un aéroport via son code IATA (GET /airports/details?iata=)
 * @param {string} iata - Code IATA de l'aéroport
 */
const getAirportDetails = async (iata) => {
    try {
        const response = await axios.get(`${API_URL_CARBON}/airports/details`, {
            params: { iata },
        });
        return response.data; // Objet contenant les détails de l'aéroport
    } catch (error) {
        handleError(error, "Erreur lors de la récupération des détails de l'aéroport");
    }
};

/**
 * Estime les émissions carbone d'un trajet en véhicule à partir du modèle
 * (POST /estimate/vehicle/model)
 * @param {Object} requestBody - Données de la requête (VehicleEstimateByModelRequest)
 */
const estimateByVehicleModel = async (requestBody) => {
    try {
        const response = await axios.post(`${API_URL_CARBON}/estimate/vehicle/model`, requestBody);
        return response.data; // ApiResponse<VehicleEstimateByModelResponse>
    } catch (error) {
        handleError(error, "Erreur lors de l'estimation des émissions par modèle de véhicule");
    }
};

/**
 * Estime les émissions carbone d'un trajet en véhicule à partir d'un type + carburant
 * (POST /estimate/vehicle/type)
 * @param {Object} requestBody - Données de la requête (VehicleEstimateByTypeRequest)
 */
const estimateByVehicleType = async (requestBody) => {
    try {
        const response = await axios.post(`${API_URL_CARBON}/estimate/vehicle/type`, requestBody);
        return response.data; // ApiResponse<VehicleEstimateByTypeResponse>
    } catch (error) {
        handleError(error, "Erreur lors de l'estimation des émissions par type de véhicule");
    }
};

/**
 * Estime les émissions carbone liées à la consommation de carburant (POST /estimate/fuel)
 * @param {Object} requestBody - Données de la requête (FuelEstimateRequest)
 */
const estimateFuelConsumption = async (requestBody) => {
    try {
        const response = await axios.post(`${API_URL_CARBON}/estimate/fuel`, requestBody);
        return response.data; // ApiResponse<FuelEstimateResponse>
    } catch (error) {
        handleError(error, "Erreur lors de l'estimation des émissions de carburant");
    }
};

/**
 * Estime les émissions carbone liées à la consommation d'électricité (POST /estimate/electricity)
 * @param {Object} requestBody - Données de la requête (ElectricityEstimateRequest)
 */
const estimateElectricityUsage = async (requestBody) => {
    try {
        const response = await axios.post(`${API_URL_CARBON}/estimate/electricity`, requestBody);
        return response.data; // ApiResponse<ElectricityEstimateResponse>
    } catch (error) {
        handleError(error, "Erreur lors de l'estimation des émissions d'électricité");
    }
};

/**
 * Estime les émissions carbone pour un trajet en avion (POST /estimate/flight)
 * @param {Object} requestBody - Données de la requête (FlightEstimateRequest)
 */
const estimateFlightTravel = async (requestBody) => {
    try {
        const response = await axios.post(`${API_URL_CARBON}/estimate/flight`, requestBody);
        return response.data; // ApiResponse<FlightEstimateResponse>
    } catch (error) {
        handleError(error, "Erreur lors de l'estimation des émissions de vol");
    }
};

/**
 * Regroupement de toutes les méthodes disponibles pour l'API Carbon
 */
const carbonService = {
    getVehicleBrands,
    getVehicleModels,
    getIataCodesForCountry,
    getAirportDetails,
    estimateByVehicleModel,
    estimateByVehicleType,
    estimateFuelConsumption,
    estimateElectricityUsage,
    estimateFlightTravel,
};

export default carbonService;
