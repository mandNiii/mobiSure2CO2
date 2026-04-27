import {AUTHORITIES} from "../../config/constants";

const getEditableFields = (editorRole, targetRole) => {
    if (editorRole === AUTHORITIES.ADMIN) {
        switch (targetRole) {
            case AUTHORITIES.CLIENT:
                return ["firstName", "lastName", "email", "phoneNumber", "address"];
            case AUTHORITIES.INTERNAL:
                return ["firstName", "lastName", "email", "phoneNumber", "address"];
            default:
                return ["firstName", "lastName", "email", "address"];
        }
    } else if (editorRole === AUTHORITIES.INTERNAL) {
        if (targetRole === AUTHORITIES.CLIENT) {
            return ["firstName", "lastName", "email", "phoneNumber", "address"];
        }
        return [];
    }
    return [];
};

const FieldValidationService = {
    getEditableFields,
};

export default FieldValidationService;