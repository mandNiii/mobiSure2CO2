import React from "react";
import {Button} from "react-bootstrap";

const ButtonIcon = ({icon, onClick, className, title}) => {
    return (
        <Button onClick={onClick} className={className} title={title}>
            <i className={icon}></i>
        </Button>

    );
}
export default ButtonIcon;