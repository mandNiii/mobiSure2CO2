import React from 'react';
import CardWithIcone from '../../shared/CardWithIcone';
import labelsHome from '../../../labels/LabelsHome';

const ServiceSection = () => {
    return (
      <div className="row text-center">
        <h2 className="text-center text-primary mb-4">{labelsHome.services.title}</h2>
        <CardWithIcone 
          iconClass="fas fa-bus" 
          title={labelsHome.services.multimodalInsurance} 
          description={labelsHome.services.multimodalInsuranceDescription} 
        />
        <CardWithIcone 
          iconClass="fas fa-hands-helping" 
          title={labelsHome.services.assistanceServices} 
          description={labelsHome.services.assistanceServicesDescription} 
        />
        <CardWithIcone 
          iconClass="fas fa-tree" 
          title={labelsHome.services.carbonCompensation} 
          description={labelsHome.services.carbonCompensationDescription} 
        />
      </div>
    );
};

export default ServiceSection;