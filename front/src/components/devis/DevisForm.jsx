import React, { useState } from "react";
import { ToastContainer, toast } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";
import "bootstrap/dist/css/bootstrap.min.css";

const DevisForm = () => {
    const [formData, setFormData] = useState({
        fullName: "",
        email: "",
        phoneNumber: "",
        vehicleType: "",
        vehicleBrand: "",
        vehicleModel: "",
        vehicleYear: "",
        estimatedMileage: "",
        coverageType: "",
        deductible: "",
        options: [],
        startDate: "",
    });

    const vehicleTypes = ["Automobile", "Moto", "Vélo", "Trottinette"];
    const coverageTypes = ["Responsabilité civile", "Intermédiaire", "Tous risques"];
    const optionsAvailable = [
        { id: "assistance", name: "Assistance 24/7" },
        { id: "replacement", name: "Véhicule de remplacement" },
        { id: "protection", name: "Protection juridique" },
    ];

    const handleChange = (e) => {
        const { name, value, type, checked } = e.target;
        setFormData((prev) => ({
            ...prev,
            [name]: type === "checkbox"
                ? checked
                    ? [...prev.options, value]
                    : prev.options.filter((opt) => opt !== value)
                : value,
        }));
    };

    const handleSubmit = (e) => {
        e.preventDefault();
        toast.success("Votre demande de devis a été envoyée !");
    };

    return (
        <div className="container my-5">
            <div className="card shadow">
                <div className="card-header bg-primary text-white">
                    <h3 className="mb-0">Demande de Devis d'Assurance</h3>
                </div>
                <div className="card-body">
                    <form onSubmit={handleSubmit}>
                        {/* Informations Client */}
                        <div className="mb-3">
                            <label className="form-label">Nom complet</label>
                            <input type="text" className="form-control" name="fullName" value={formData.fullName} onChange={handleChange} required />
                        </div>
                        <div className="mb-3">
                            <label className="form-label">Email</label>
                            <input type="email" className="form-control" name="email" value={formData.email} onChange={handleChange} required />
                        </div>
                        <div className="mb-3">
                            <label className="form-label">Téléphone</label>
                            <input type="tel" className="form-control" name="phoneNumber" value={formData.phoneNumber} onChange={handleChange} required />
                        </div>

                        {/* Type de Véhicule */}
                        <div className="mb-3">
                            <label className="form-label">Type de véhicule</label>
                            <select className="form-select" name="vehicleType" value={formData.vehicleType} onChange={handleChange} required>
                                <option value="">Sélectionner...</option>
                                {vehicleTypes.map((type) => (
                                    <option key={type} value={type}>{type}</option>
                                ))}
                            </select>
                        </div>

                        {/* Détails Véhicule */}
                        <div className="mb-3">
                            <label className="form-label">Marque</label>
                            <input type="text" className="form-control" name="vehicleBrand" value={formData.vehicleBrand} onChange={handleChange} required />
                        </div>
                        <div className="mb-3">
                            <label className="form-label">Modèle</label>
                            <input type="text" className="form-control" name="vehicleModel" value={formData.vehicleModel} onChange={handleChange} required />
                        </div>
                        <div className="mb-3">
                            <label className="form-label">Année de mise en circulation</label>
                            <input type="number" className="form-control" name="vehicleYear" value={formData.vehicleYear} onChange={handleChange} required />
                        </div>
                        <div className="mb-3">
                            <label className="form-label">Kilométrage estimé par an</label>
                            <input type="number" className="form-control" name="estimatedMileage" value={formData.estimatedMileage} onChange={handleChange} required />
                        </div>

                        {/* Type de Couverture */}
                        <div className="mb-3">
                            <label className="form-label">Type de couverture</label>
                            <select className="form-select" name="coverageType" value={formData.coverageType} onChange={handleChange} required>
                                <option value="">Sélectionner...</option>
                                {coverageTypes.map((type) => (
                                    <option key={type} value={type}>{type}</option>
                                ))}
                            </select>
                        </div>

                        {/* Franchise */}
                        <div className="mb-3">
                            <label className="form-label">Franchise souhaitée (€)</label>
                            <input type="number" className="form-control" name="deductible" value={formData.deductible} onChange={handleChange} required />
                        </div>

                        {/* Options */}
                        <div className="mb-3">
                            <label className="form-label">Options supplémentaires</label>
                            {optionsAvailable.map((option) => (
                                <div key={option.id} className="form-check">
                                    <input className="form-check-input" type="checkbox" name="options" value={option.id} onChange={handleChange} />
                                    <label className="form-check-label">{option.name}</label>
                                </div>
                            ))}
                        </div>

                        {/* Date de début */}
                        <div className="mb-3">
                            <label className="form-label">Date de début</label>
                            <input type="date" className="form-control" name="startDate" value={formData.startDate} onChange={handleChange} required />
                        </div>

                        {/* Bouton Soumettre */}
                        <div className="mt-4">
                            <button type="submit" className="btn btn-primary w-100">
                                Obtenir un devis
                            </button>
                        </div>
                    </form>
                </div>
            </div>
            <ToastContainer />
        </div>
    );
};

export default DevisForm;
