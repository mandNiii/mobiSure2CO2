import React from 'react';
import { ToastContainer } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';

import '../styles/ClientContractForm.css';

import useFormSteps from '../hooks/UseFormSteps';

import InsuredPersonsStep from '../steps/InsuredPersonsStep';
import ContractTypeStep from '../steps/ContractTypeStep';
import CoverageDatesStep from '../steps/CoverageDatesStep';
import CoverageDetailsStep from '../steps/CoverageDetailsStep';
import OptionsStep from '../steps/OptionsStep';
import SignatureStep from '../steps/SignatureStep';

const STEPS = [
    { id: 1, name: 'Assurés', component: InsuredPersonsStep },
    { id: 2, name: 'Type de véhicule', component: ContractTypeStep },
    { id: 3, name: 'Dates', component: CoverageDatesStep },
    { id: 4, name: 'Couverture', component: CoverageDetailsStep },
    { id: 5, name: 'Options', component: OptionsStep },
    { id: 6, name: 'Signature', component: SignatureStep },
];

export default function MultiStepForm() {

    const totalSteps = STEPS.length;

    const {
        currentStep,
        nextStep,
        prevStep,
        isFirstStep,
        isLastStep
    } = useFormSteps(totalSteps);

    const ActiveStepComponent = STEPS[currentStep - 1].component;

    const handleSubmit = async (e) => {
        e.preventDefault();

        if (!isLastStep) {
            nextStep();
        }
    };

    return (
        <div className="container my-5">
            <div className="card shadow">
                <div className="card-header bg-primary text-white">
                    <h3 className="mb-0">Nouveau Contrat d'Assurance</h3>

                    <div className="progress-steps mt-4">
                        {STEPS.map((step) => (
                            <div
                                key={step.id}
                                className={`progress-step ${currentStep >= step.id ? 'active' : ''}`}
                            >
                                <div className="progress-step-circle">
                                    {currentStep > step.id ? <i className="bi bi-check" /> : step.id}
                                </div>
                                <span className="progress-step-label">{step.name}</span>
                            </div>
                        ))}
                        <div
                            className="progress-line"
                            style={{ width: `${((currentStep - 1) / (totalSteps - 1)) * 100}%` }}
                        />
                    </div>
                </div>

                <div className="card-body">
                    <form onSubmit={handleSubmit}>

                        <ActiveStepComponent />

                        <div className="mt-4 d-flex justify-content-between">
                            {!isFirstStep && (
                                <button
                                    type="button"
                                    className="btn btn-secondary"
                                    onClick={prevStep}
                                >
                                    <i className="bi bi-arrow-left"></i> Précédent
                                </button>
                            )}

                            {!isLastStep && (
                                <button
                                    type="submit"
                                    className="btn btn-primary ms-auto"
                                >
                                    Suivant <i className="bi bi-arrow-right"></i>
                                </button>
                            )}
                        </div>
                    </form>
                </div>
            </div>
            <ToastContainer />
        </div>
    );
}