import React, { useRef, useState, useEffect } from 'react';
import { useFormContext } from '../contexts/FormContext';
import SignatureCanvas from 'react-signature-canvas';
import ContractService from '../service/ContractService';
import PaymentModal from "../../modal/PaymentModal";
import { useNavigate } from "react-router-dom";
import { delegateVehicleSpecificCo2Calculation } from "../utils/subscriptionRequestCo2Handler";
import { Spinner, Form } from "react-bootstrap";
import { generateContractPdf } from "../pdfGenerator";

const SignatureStep = () => {
    const { formData, setFormData } = useFormContext();
    const signaturePadRef = useRef(null);
    const navigate = useNavigate();

    const frozenFormDataRef = useRef(formData);
    const [loading, setLoading] = useState(false);
    const [loadingInfo, setLoadingInfo] = useState(true);
    const [successMessage, setSuccessMessage] = useState('');
    const [errorMessage, setErrorMessage] = useState('');
    const [showPayment, setShowPayment] = useState(false);
    const [finalPrice, setFinalPrice] = useState(null);
    const [shouldDownloadPDF, setShouldDownloadPDF] = useState(false);

    useEffect(() => {
        const calculateInitialPrice = async () => {
            setLoadingInfo(true);
            setErrorMessage('');
            try {
                const originalData = frozenFormDataRef.current;
                const subscriptionRequest = {
                    ...originalData,
                    contractType: parseInt(originalData.contractType),
                    deductible: parseInt(originalData.deductible),
                    options: originalData.options.map(opt => parseInt(opt)),
                };

                const co2Data = await delegateVehicleSpecificCo2Calculation(subscriptionRequest);
                if (co2Data?.data?.co2e_kg) {
                    subscriptionRequest.vehicleSpecificCo2Amount = co2Data.data.co2e_kg;
                }

                const price = await ContractService.calculateFinalPrice(subscriptionRequest);
                setFinalPrice(price);

                setFormData(prev => ({
                    ...prev,
                    vehicleSpecificCo2Amount: subscriptionRequest.vehicleSpecificCo2Amount
                }));
            } catch (e) {
                setErrorMessage("Erreur lors du calcul des informations.");
            } finally {
                setLoadingInfo(false);
            }
        };

        calculateInitialPrice();
    }, [setFormData]);

    const handleClearSignature = () => {
        signaturePadRef.current?.clear();
        setFormData(prev => ({ ...prev, signature: null }));
    };

    const handleEndSignature = () => {
        const signatureData = signaturePadRef.current.toDataURL();
        setFormData(prev => ({ ...prev, signature: signatureData }));
    };

    const fetchFinalPrice = () => {
        setShowPayment(true);
    };

    const handlePaymentSuccess = async () => {
        setShowPayment(false);
        setLoading(true);
        setErrorMessage('');
        try {
            await ContractService.subscribeToContract(formData);
            setSuccessMessage("Souscription réussie !");

            if (shouldDownloadPDF) {
                await generateContractPdf(formData);
            }

            navigate('/mes-contrats');
        } catch (error) {
            console.error("Erreur de souscription :", error);
            setErrorMessage("Échec de la souscription.");
        } finally {
            setLoading(false);
        }
    };

    return (
        <>
            <h4 className="mb-4">Signature du contrat</h4>

            <div className="card shadow-sm border-0">
                <div className="card-body">
                    <p className="text-muted">Veuillez signer ci-dessous pour finaliser votre souscription</p>

                    <div className="mb-4">
                        {loadingInfo ? (
                            <div className="d-flex align-items-center gap-3 text-info">
                                <Spinner animation="border" size="sm" />
                                <span>Calcul de votre empreinte carbone et du prix estimé...</span>
                            </div>
                        ) : (
                            <div className="rounded p-3 bg-light border d-flex justify-content-between align-items-center flex-wrap">
                                <div className="fs-5 text-primary">
                                    💰 <strong>Prix estimé :</strong> {finalPrice} €
                                </div>
                                <div className="fs-6 text-dark">
                                    🌱 <strong>Empreinte CO₂ :</strong> {formData.vehicleSpecificCo2Amount ?? 0} kg
                                </div>
                            </div>
                        )}
                    </div>

                    <div className="border rounded p-3 mb-3" style={{ background: '#f8f9fa' }}>
                        <SignatureCanvas
                            ref={signaturePadRef}
                            onEnd={handleEndSignature}
                            canvasProps={{
                                style: {
                                    width: '100%',
                                    height: '200px',
                                    background: '#fff',
                                    border: '1px solid #dee2e6'
                                }
                            }}
                        />
                    </div>

                    <Form.Check
                        type="checkbox"
                        id="downloadPdf"
                        className="mb-3"
                        label="📄 Télécharger automatiquement mon contrat en PDF après signature"
                        checked={shouldDownloadPDF}
                        onChange={(e) => setShouldDownloadPDF(e.target.checked)}
                        disabled={loadingInfo}
                    />

                    <div className="d-flex gap-2">
                        <button className="btn btn-outline-secondary btn-sm" onClick={handleClearSignature}>
                            🧹 Effacer la signature
                        </button>

                        <button
                            className="btn btn-success btn-sm"
                            disabled={loading || loadingInfo || !formData.signature}
                            onClick={fetchFinalPrice}
                        >
                            ✅ {loading ? 'Traitement...' : 'Signer et finaliser'}
                        </button>
                    </div>

                    {successMessage && <div className="alert alert-success mt-3">{successMessage}</div>}
                    {errorMessage && <div className="alert alert-danger mt-3">{errorMessage}</div>}
                </div>
            </div>

            <PaymentModal
                show={showPayment}
                onClose={() => setShowPayment(false)}
                onSuccess={handlePaymentSuccess}
                price={finalPrice}
            />
        </>
    );
};

export default SignatureStep;