import {AUTHORITIES} from "../../config/constants";

export const normalizeRole = role => {
    const roleMapping = {
        [AUTHORITIES.CLIENT]: "Client",
        [AUTHORITIES.ADMIN]: "Admin",
        [AUTHORITIES.INTERNAL]: "Advisor"
    };
    return roleMapping[role] || "Unknown Role";
};