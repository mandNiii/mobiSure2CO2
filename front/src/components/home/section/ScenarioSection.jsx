import React from 'react';
import CardWithIcone from '../../shared/CardWithIcone';
import labelsHome from '../../../labels/LabelsHome';
const scenarios = Object.values(labelsHome.userScenarios).filter(scenario => scenario.name && scenario.description);

const ScenarioSection = () => {
        return (
            <div className="py-5">
                <h2 className="text-center text-primary mb-4">Nos utilisateurs, nos héros</h2>
                <div className="row">
                    {scenarios.map((scenario, index) => (
                        <CardWithIcone
                            key={index}
                            iconClass="fas fa-user"
                            title={scenario.name}
                            description={scenario.description}
                        />
                    ))}
                </div>
            </div>
    );
};

export default ScenarioSection;