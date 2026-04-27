import React from 'react';
import PropTypes from 'prop-types';

const GenericButton = ({ className, onClick, children }) => {
    return (
        <button className={`btn ${className}`} onClick={onClick}>
            {children}
        </button>
    );
};

GenericButton.propTypes = {
    className: PropTypes.string,
    onClick: PropTypes.func,
    children: PropTypes.node.isRequired
};

GenericButton.defaultProps = {
    className: 'btn-primary',
    onClick: () => {}
};

export default GenericButton;