import React from 'react'; 
import PrincipalSection from './section/PrincipalSection';
import ServiceSection from './section/ServiceSection';
import LeftImage from './section/LeftImage';
import AdvantageList from './section/AdvantageList';
import ScenarioSection from './section/ScenarioSection';
import Frise from './section/Frise';
import QuestionFrequent from './section/QuestionFréquente';
import Actualite from './section/Actualite';
import labelsHome from '../../labels/LabelsHome';



const Home = () => {
  return (
    <div className="container py-5">
      <PrincipalSection />
      <ServiceSection />
      <div className="mt-5 py-5 bg-light">
        <div className="row">
          <LeftImage />
          <AdvantageList />
        </div>
      </div>
      <ScenarioSection />
      <section className="component controlledTop- controlledBottom- component--full v-gutter-lg infographicVertical darkBlue bg-white_primary">
        <div className="row row--title text-center mb-4">
          <h2>{labelsHome.inCaseOfClaim.title}</h2>
        </div>
        <div className="row row--subtitle text-center mb-4">
          <p>{labelsHome.inCaseOfClaim.subtitle}</p>
        </div>
        <Frise />
        <br />
        <div className="py-5 bg-light">
          <h2 className="text-center text-primary mb-4">{labelsHome.ourCommitments.title}</h2>
          <div className="row">
            <div className="col-md-6 mb-4">
              <h5 className="text-primary">{labelsHome.ourCommitments.carbonFootprintReduction}</h5>
              <p className="text-muted">
                {labelsHome.ourCommitments.carbonFootprintReductionDescription}
              </p>
            </div>
            <div className="col-md-6 mb-4">
              <h5 className="text-primary">{labelsHome.ourCommitments.sustainableMobility}</h5>
              <p className="text-muted">
                {labelsHome.ourCommitments.sustainableMobilityDescription}
              </p>
            </div>
          </div>
        </div>
        <QuestionFrequent />
        <Actualite />
      </section>
    </div>
  );
};

export default Home;