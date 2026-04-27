import React from 'react';

const About = () => {
    return (
        <div className="container mt-5">
            <h2 className="mb-4">À propos de Fiabilidev</h2>
            <p className="lead">
                Fiabilidev est une plateforme innovante dédiée à la souscription, la gestion et le suivi de vos contrats d'assurance de manière simple, rapide et transparente.
            </p>

            <p>
                Notre objectif est de révolutionner l'expérience client dans le domaine de l'assurance en proposant une interface intuitive, des services personnalisés et un accompagnement humain à chaque étape.
            </p>

            <h4 className="mt-4">Nos engagements</h4>
            <ul className="list-unstyled ms-3">
                <li>✅ <strong>Transparence :</strong> vous êtes informé en temps réel de toutes les étapes de votre contrat.</li>
                <li>✅ <strong>Réactivité :</strong> une équipe de conseillers disponible pour vous accompagner.</li>
                <li>✅ <strong>Responsabilité :</strong> nous vous aidons à mesurer et compenser votre empreinte carbone.</li>
            </ul>

            <p className="mt-4">
                Grâce à une technologie robuste et une approche centrée sur l’utilisateur, Fiabilidev vous permet de gérer vos assurances en toute confiance.
            </p>
        </div>
    );
};

export default About;