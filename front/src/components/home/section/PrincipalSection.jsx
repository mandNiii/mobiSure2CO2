import React from 'react';
import labelsHome from '../../../labels/LabelsHome';
import CardWithIcone from '../../shared/CardWithIcone';
import GenericButton from '../../shared/GenericButton';

const PrincipalSection = () => {
    return (
        <div className="text-center mb-5">
          <h1 className="display-4 text-primary">{labelsHome.welcome.title}</h1>
          <p className="lead text-muted">{labelsHome.welcome.subtitle}</p>
          <div className="py-5">
          <h2 className="text-center text-primary mb-4">{labelsHome.howItWorks.title}</h2>
          <div className="row text-center">

            <CardWithIcone 
                iconClass="bi bi-file-earmark-text text-success" 
                title={labelsHome.howItWorks.getQuoteButton} 
                description={labelsHome.howItWorks.getQuoteButtonDescription} 
            />
            <CardWithIcone 
                iconClass="bi bi-sliders text-success" 
                title={labelsHome.howItWorks.customizeInsurance}
                description={labelsHome.howItWorks.customeElementDescription}
            />
            <CardWithIcone 
                iconClass="bi bi-shield-check text-success" 
                title={labelsHome.howItWorks.immediateCoverage} 
                description={labelsHome.howItWorks.immediateCoverageDescription}
            />
            
            </div>
            <a href="/createDevis">
                    <GenericButton className="btn-primary btn-lg mt-3">
                        {labelsHome.howItWorks.getQuoteButton}
                    </GenericButton>
            </a>
            </div>
          </div>
    );
};

export default PrincipalSection;