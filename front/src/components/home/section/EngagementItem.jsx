import React from 'react';
import PropTypes from 'prop-types';

const EngagementItem = ({ icon, title, description }) => {
    return (
        <div className="col-md-4 text-center">
            <i className={`${icon} text-primary mb-2`} style={{ fontSize: "3rem" }}></i>
            <h5 className="text-primary">{title}</h5>
            <p className="text-muted">{description}</p>
        </div>
    );
};

EngagementItem.propTypes = {
    icon: PropTypes.string.isRequired,
    title: PropTypes.string.isRequired,
    description: PropTypes.string.isRequired,
};

export default EngagementItem;