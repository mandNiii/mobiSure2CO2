import axios from "../../auth/AxiosConfig";
import { handleError } from "../../utils/ErrorHandler";
import { APIs } from "../../../config/constants";

const API_BASE_URL = APIs.API_BASE_URL;
const END_POINT_DEVIS = '/api/devis';
const API_URL = `${API_BASE_URL}${END_POINT_DEVIS}`;

const createDevis = async (devisData) => {
    try {
        const response = await axios.post(`${API_URL}`, devisData);
        return response.data;
    } catch (error) {
        handleError(error, "création du devis");
    }
};

const DevisService = {
    createDevis
};

export default DevisService;