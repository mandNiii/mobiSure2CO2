import React, { createContext, useContext, useState } from 'react';

const FormContext = createContext(null);

/**
 * Custom provider to manage form data
 */
export function FormProvider({ children, initialFormData }) {

    const [formData, setFormData] = useState(initialFormData);

    return (
        <FormContext.Provider value={{ formData, setFormData }}>
            {children}
        </FormContext.Provider>
    );
}

/**
 * Hook to access form data from context
 */
export function useFormContext() {

    const context = useContext(FormContext);

    if (!context) {
        throw new Error("useFormContext must be used within a FormProvider");
    }

    return context;
}