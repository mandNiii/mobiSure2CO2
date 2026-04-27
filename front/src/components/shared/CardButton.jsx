import React from 'react';


const CardButton = ({ title, onClick, className = '', iconClass = '', bgColor = '', ariaLabel = '' }) => {
    return (
        <div className={`col-md-6 col-lg-4 ${className}`}>
            <button
                className="card text-center h-100 border-0 shadow-sm"
                onClick={onClick}
                style={{ cursor: 'pointer', background: 'white', width: '100%' }}
                aria-label={ariaLabel || title}
            >
                <div className="card-body d-flex flex-column align-items-center">
                    {iconClass && (
                        <div className={`rounded-circle d-flex align-items-center justify-content-center ${bgColor}`} style={{ width: '60px', height: '60px' }}>
                            <i className={`${iconClass} text-white`} style={{ fontSize: "2rem" }} aria-hidden="true"></i>
                        </div>
                    )}
                    <h6 className="card-title mt-3">{title}</h6>
                </div>
            </button>
        </div>
    );
};


export default CardButton;