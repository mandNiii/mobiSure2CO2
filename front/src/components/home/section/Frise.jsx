import React from 'react';
import ServiceItem from './ServiceItem';
import labelsHome from '../../../labels/LabelsHome';

const services = Object.values(labelsHome.inCaseOfClaim).filter(serv => serv.title && serv.description);

const Frise = () => {
    return (
        <>
        <div className="container">
            {services.map((service, index) => (
                <ServiceItem
                    key={index}
                    icon={service.icon}
                    title={service.title}
                    description={service.description}
                    isLast={index === services.length - 1}
                />
            ))}
        </div>
        <div className="row row--cta text-center mt-4">
        <a className="btn btn-primary w-auto mx-auto" href="/clientContract" target="_self">
          Découvrir tous nos services en cas de sinistre
        </a>
        </div>
        </>
    );
};

export default Frise;