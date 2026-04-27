import React from 'react';

const Contact = () => {
    return (
        <div className="container mt-5">
            <h2 className="mb-4">Nous contacter</h2>
            <p className="lead">Une question ? Un problème ? Notre équipe est à votre écoute.</p>

            <div className="row mt-4">
                <div className="col-md-6">
                    <h5>📧 Email</h5>
                    <p>support@fiabilidev.com</p>

                    <h5>📞 Téléphone</h5>
                    <p>+33 1 76 42 00 99</p>

                    <h5>📍 Adresse</h5>
                    <p>12 Rue de la Technologie, 75015 Paris, France</p>
                </div>

                <div className="col-md-6">
                    <h5>📬 Formulaire de contact</h5>
                    <p className="text-muted">Disponible prochainement sur votre espace client.</p>
                </div>
            </div>

            <p className="mt-4 text-muted">
                Notre service client est disponible du lundi au vendredi, de 9h à 18h.
            </p>
        </div>
    );
};

export default Contact;
