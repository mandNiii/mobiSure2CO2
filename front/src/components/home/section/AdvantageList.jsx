import React from 'react';
import labelsHome from '../../../labels/LabelsHome';

const AdvantageList = () => {
    const advantages = [
        {
            icon: "bi-bicycle",
            title: labelsHome.whyChooseUs.newTransportModes,
            description: labelsHome.whyChooseUs.newTransportModesDescription
        },
        {
            icon: "bi-people",
            title: labelsHome.whyChooseUs.personalizedServices,
            description: labelsHome.whyChooseUs.personalizedServicesDescription
        },
        {
            icon: "bi-globe",
            title: labelsHome.whyChooseUs.co2Reduction,
            description: labelsHome.whyChooseUs.co2ReductionDescription
        },
        {
            icon: "bi-heart-pulse",
            title: labelsHome.whyChooseUs.medicalAssistance,
            description: labelsHome.whyChooseUs.medicalAssistanceDescription
        },
        {
            icon: "bi-train-front",
            title: labelsHome.whyChooseUs.multimodalCoverage,
            description: labelsHome.whyChooseUs.multimodalCoverageDescription
        }
    ];

    return (
        <div className="col-md-6 d-flex flex-column justify-content-center">
            <h2 className="text-primary mb-4">{labelsHome.whyChooseUs.title}</h2>
            <div className="list-group">
                {advantages.map((advantage, index) => (
                    <div key={index} className="list-group-item d-flex align-items-center border-0 shadow-sm mb-3">
                        <i className={`bi ${advantage.icon} text-success me-3`} style={{ fontSize: "2rem" }}></i>
                        <div>
                            <h5 className="mb-2">{advantage.title}</h5>
                            <p className="mb-0">{advantage.description}</p>
                        </div>
                    </div>
                ))}
            </div>
        </div>
    );
};

export default AdvantageList;