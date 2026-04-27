import React from 'react';

const CardWithIcone = ({ iconClass, title, description }) => {
    return (
        <div className="col-md-4">
            <i className={iconClass} style={{ fontSize: "3rem" }}></i>
            <h5 className="mt-3">{title}</h5>
            <p className="text-muted">{description}</p>
        </div>
    );
};

export default CardWithIcone;