import React from 'react';
import PropTypes from 'prop-types';
import { useFormContext } from '../contexts/FormContext';

const InsuredPersonsStep = ({ isUserConnected }) => {

    const { formData, setFormData } = useFormContext();
    const insuredPersons = formData.insuredPersons || [];

    const addInsuredPerson = () => {
        setFormData({
            ...formData,
            insuredPersons: [
                ...insuredPersons,
                {
                    firstName: '',
                    lastName: '',
                    email: '',
                    phoneNumber: '',
                    isMainInsured: false
                }
            ]
        });
    };

    const removeInsuredPerson = (index) => {
        if (index === 0) return; // avoid removing main insured
        const updated = insuredPersons.filter((_, i) => i !== index);
        setFormData({ ...formData, insuredPersons: updated });
    };

    const handleInsuredPersonChange = (index, field, value) => {
        const updated = [...insuredPersons];

        updated[index] = {
            ...updated[index],
            [field]: value
        };

        updated.forEach((person, i) => {
            person.isMainInsured = i === 0;
        });

        setFormData({ ...formData, insuredPersons: updated });
    };

    const mainPerson = insuredPersons[0] || {};
    const additionalPersons = insuredPersons.slice(1);

    return (
        <>
            <div className="mb-4">
                <h5 className="mb-3">Assuré principal</h5>
                <div className="card">
                    <div className="card-body">
                        <div className="row g-3">
                            <div className="col-md-6">
                                <input
                                    type="text"
                                    className="form-control"
                                    placeholder="Prénom"
                                    value={mainPerson.firstName || ''}
                                    onChange={(e) => handleInsuredPersonChange(0, 'firstName', e.target.value)}
                                    required
                                    disabled={isUserConnected}
                                />
                            </div>
                            <div className="col-md-6">
                                <input
                                    type="text"
                                    className="form-control"
                                    placeholder="Nom"
                                    value={mainPerson.lastName || ''}
                                    onChange={(e) => handleInsuredPersonChange(0, 'lastName', e.target.value)}
                                    required
                                    disabled={isUserConnected}
                                />
                            </div>
                            <div className="col-md-6">
                                <input
                                    type="email"
                                    className="form-control"
                                    placeholder="Email"
                                    value={mainPerson.email || ''}
                                    onChange={(e) => handleInsuredPersonChange(0, 'email', e.target.value)}
                                    required
                                    disabled={isUserConnected}
                                />
                            </div>
                            <div className="col-md-6">
                                <input
                                    type="tel"
                                    className="form-control"
                                    placeholder="Téléphone"
                                    value={mainPerson.phoneNumber || ''}
                                    onChange={(e) => handleInsuredPersonChange(0, 'phoneNumber', e.target.value)}
                                    required
                                    disabled={isUserConnected}
                                />
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            {additionalPersons.length > 0 && (
                <div className="mb-4">
                    <h5 className="mb-3">Personnes supplémentaires</h5>
                    {additionalPersons.map((person, index) => (
                        <div className="card mb-3" key={index}>
                            <div className="card-body">
                                <div className="d-flex justify-content-between align-items-center mb-3">
                                    <h6 className="card-title mb-0">Personne {index + 1}</h6>
                                    <button
                                        type="button"
                                        className="btn btn-danger btn-sm"
                                        onClick={() => removeInsuredPerson(index + 1)}
                                    >
                                        <i className="bi bi-trash"></i> Retirer
                                    </button>
                                </div>
                                <div className="row g-3">
                                    <div className="col-md-6">
                                        <input
                                            type="text"
                                            className="form-control"
                                            placeholder="Prénom"
                                            value={person.firstName || ''}
                                            onChange={(e) => handleInsuredPersonChange(index + 1, 'firstName', e.target.value)}
                                            required
                                        />
                                    </div>
                                    <div className="col-md-6">
                                        <input
                                            type="text"
                                            className="form-control"
                                            placeholder="Nom"
                                            value={person.lastName || ''}
                                            onChange={(e) => handleInsuredPersonChange(index + 1, 'lastName', e.target.value)}
                                            required
                                        />
                                    </div>
                                    <div className="col-md-6">
                                        <input
                                            type="email"
                                            className="form-control"
                                            placeholder="Email"
                                            value={person.email || ''}
                                            onChange={(e) => handleInsuredPersonChange(index + 1, 'email', e.target.value)}
                                            required
                                        />
                                    </div>
                                    <div className="col-md-6">
                                        <input
                                            type="tel"
                                            className="form-control"
                                            placeholder="Téléphone"
                                            value={person.phoneNumber || ''}
                                            onChange={(e) => handleInsuredPersonChange(index + 1, 'phoneNumber', e.target.value)}
                                            required
                                        />
                                    </div>
                                </div>
                            </div>
                        </div>
                    ))}
                </div>
            )}

            <div className="d-grid gap-2">
                <button
                    type="button"
                    className="btn btn-primary"
                    onClick={addInsuredPerson}
                >
                    <i className="bi bi-plus-circle me-2"></i>
                    Ajouter une personne à assurer
                </button>
            </div>

            {additionalPersons.length === 0 && (
                <div className="text-center text-muted mt-4">
                    <p>Aucune personne supplémentaire ajoutée pour le moment.</p>
                </div>
            )}
        </>
    );
};

InsuredPersonsStep.propTypes = {

    isUserConnected: PropTypes.bool
};

InsuredPersonsStep.defaultProps = {
    isUserConnected: false
};

export default InsuredPersonsStep;