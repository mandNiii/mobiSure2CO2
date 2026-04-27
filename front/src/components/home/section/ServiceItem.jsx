import React from 'react';
import PropTypes from 'prop-types';

const ServiceItem = ({ icon, title, description, isLast }) => {
    return (
        <div className="row position-relative">
            <div className="col-md-2 d-flex justify-content-center align-items-center">
                <div className="position-relative">
                    <i className={`${icon} text-primary mb-2`} style={{ fontSize: "3rem" }}></i>
                    {!isLast && (
                        <div className="d-flex flex-column align-items-center">
                            <div style={{ width: "2px", height: "50px", backgroundColor: "#007bff" }}></div>
                        </div>
                    )}
                </div>
            </div>
            <div className="col-md-10">
                <h5 className="text-primary">{title}</h5>
                <p className="text-muted">{description}</p>
            </div>
        </div>
    );
};

ServiceItem.propTypes = {
    icon: PropTypes.string.isRequired,
    title: PropTypes.string.isRequired,
    description: PropTypes.string.isRequired,
    isLast: PropTypes.bool.isRequired,
};

export default ServiceItem;