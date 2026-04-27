import axios from "../../auth/AxiosConfig";
import {handleError} from "../../utils/ErrorHandler";
import {APIs} from "../../../config/constants";

const API_BASE_URL = APIs.API_BASE_URL;
const END_POINT_OPTIONS = '/api/available-options';


const getAvailableOptionById = async (optionId) => {
    try {
        const response = await axios.get(`${API_BASE_URL}${END_POINT_OPTIONS}/${optionId}`);
        return response.data;
    } catch (error) {
        handleError(error, "récupération des options");
    }
}

const OptionService = {
    getAvailableOptionById
};

export default OptionService;