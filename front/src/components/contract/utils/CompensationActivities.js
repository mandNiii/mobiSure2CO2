export const getCompensationActivities = (emission) => {
    if (emission <= 100) {
        return [
            { title: "Planter un arbre", description: "Participez à une opération de reboisement local." },
            { title: "Marche quotidienne", description: "Privilégiez les trajets à pied pour les courtes distances." },
        ];
    } else if (emission <= 500) {
        return [
            { title: "Soutenir une ferme bio", description: "Aidez une ferme locale en agriculture durable." },
            { title: "Nettoyage citoyen", description: "Participez à un nettoyage de plage ou de forêt." },
        ];
    } else if (emission <= 1000) {
        return [
            { title: "Financer l’énergie solaire", description: "Contribuez à l’installation de panneaux solaires dans des écoles rurales." },
            { title: "Journée sans voiture", description: "Adoptez un jour par semaine sans voiture." },
        ];
    } else {
        return [
            { title: "Reforestation massive", description: "Soutenez un projet de reforestation en zone critique." },
            { title: "Projet durable", description: "Participez à un fonds d’investissement pour énergies vertes." },
        ];
    }
};