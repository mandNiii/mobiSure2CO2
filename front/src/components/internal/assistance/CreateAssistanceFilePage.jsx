import React from 'react';
import { useParams } from 'react-router-dom';
import AssistanceFileForm from './AssistanceFileForm';

const CreateAssistanceFilePage = () => {
    const { assistanceId } = useParams();

    return (
        <div className="container mt-5">
            <h2 className="text-center mb-4">Créer un AssistanceFile</h2>
            <AssistanceFileForm assistanceId={assistanceId} onClose={() => window.history.back()} />
        </div>
    );
};

export default CreateAssistanceFilePage;