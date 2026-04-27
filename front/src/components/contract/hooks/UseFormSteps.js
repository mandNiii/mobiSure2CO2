import { useState } from 'react';

/**
 * Hook to manage form steps
 */
export default function useFormSteps(totalSteps) {

    const [currentStep, setCurrentStep] = useState(1);

    const nextStep = () => {
        setCurrentStep((prev) => Math.min(prev + 1, totalSteps));
    };

    const prevStep = () => {
        setCurrentStep((prev) => Math.max(prev - 1, 1));
    };

    const isFirstStep = currentStep === 1;
    const isLastStep = currentStep === totalSteps;

    return {
        currentStep,
        nextStep,
        prevStep,
        isFirstStep,
        isLastStep,
    };
}