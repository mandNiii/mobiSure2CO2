import React, { useState, useEffect } from 'react';
import { Modal, Button, Form } from 'react-bootstrap';
import { FaUser, FaCreditCard, FaCalendarAlt, FaLock } from 'react-icons/fa';

const PaymentModal = ({ show, onClose, onSuccess, price }) => {
    const [form, setForm] = useState({ name: '', card: '', exp: '', cvc: '' });
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState('');
    const [validated, setValidated] = useState(false);

    useEffect(() => {
        if (!show) {
            setForm({ name: '', card: '', exp: '', cvc: '' });
            setError('');
            setValidated(false);
        }
    }, [show]);

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
        setError('');
    };

    const cardRegex = /^\d{16}$/;
    const cvcRegex = /^\d{3,4}$/;
    const expRegex = /^(0[1-9]|1[0-2])\/\d{2}$/;

    const isValid = () => {
        return (
            form.name.trim().length > 3 &&
            cardRegex.test(form.card) &&
            expRegex.test(form.exp) &&
            cvcRegex.test(form.cvc)
        );
    };

    const simulatePayment = () => {
        setValidated(true);
        if (!isValid()) {
            setError("Merci de remplir tous les champs correctement.");
            return;
        }

        setLoading(true);
        setTimeout(() => {
            const success = Math.random() <= 0.7;
            setLoading(false);
            if (success) {
                onSuccess();
            } else {
                setError("💳 Le paiement a échoué. Veuillez réessayer.");
            }
        }, 2000);
    };

    return (
        <Modal show={show} onHide={onClose} centered size="md" className="rounded-4">
            <Modal.Body className="p-4">
                <div className="d-flex justify-content-between align-items-center mb-4">
                    <h5 className="mb-0 fw-semibold">💳 Paiement sécurisé</h5>
                    <button onClick={onClose} className="btn btn-sm btn-light rounded-circle">
                        ✕
                    </button>
                </div>

                <div className="bg-light rounded-3 px-3 py-2 mb-4 d-flex justify-content-between align-items-center shadow-sm">
                    <div className="text-muted">Montant total :</div>
                    <div className="fw-bold fs-5 text-primary">{price?.toFixed(2)} €</div>
                </div>

                <Form noValidate validated={validated} className="px-1">
                    <Form.Group className="mb-3">
                        <Form.Label className="d-flex align-items-center gap-2">
                            <FaUser /> Nom complet
                        </Form.Label>
                        <Form.Control
                            type="text"
                            name="name"
                            value={form.name}
                            onChange={handleChange}
                            placeholder="Jean Dupont"
                            isInvalid={validated && form.name.trim().length <= 3}
                            className="rounded-pill shadow-sm"
                        />
                        <Form.Control.Feedback type="invalid">
                            Nom requis (min. 4 caractères)
                        </Form.Control.Feedback>
                    </Form.Group>

                    <Form.Group className="mb-3">
                        <Form.Label className="d-flex align-items-center gap-2">
                            <FaCreditCard /> Numéro de carte
                        </Form.Label>
                        <Form.Control
                            type="text"
                            name="card"
                            maxLength={16}
                            value={form.card}
                            onChange={handleChange}
                            placeholder="1234 5678 9012 3456"
                            isInvalid={validated && !cardRegex.test(form.card)}
                            className="rounded-pill shadow-sm"
                        />
                        <Form.Control.Feedback type="invalid">
                            Le numéro de carte doit contenir 16 chiffres
                        </Form.Control.Feedback>
                    </Form.Group>

                    <div className="d-flex gap-3">
                        <Form.Group className="flex-fill">
                            <Form.Label className="d-flex align-items-center gap-2">
                                <FaCalendarAlt /> Expiration
                            </Form.Label>
                            <Form.Control
                                type="text"
                                name="exp"
                                placeholder="MM/AA"
                                maxLength={5}
                                value={form.exp}
                                onChange={handleChange}
                                isInvalid={validated && !expRegex.test(form.exp)}
                                className="rounded-pill shadow-sm"
                            />
                            <Form.Control.Feedback type="invalid">
                                Format attendu : MM/AA
                            </Form.Control.Feedback>
                        </Form.Group>

                        <Form.Group className="flex-fill">
                            <Form.Label className="d-flex align-items-center gap-2">
                                <FaLock /> CVC
                            </Form.Label>
                            <Form.Control
                                type="text"
                                name="cvc"
                                placeholder="123"
                                maxLength={4}
                                value={form.cvc}
                                onChange={handleChange}
                                isInvalid={validated && !cvcRegex.test(form.cvc)}
                                className="rounded-pill shadow-sm"
                            />
                            <Form.Control.Feedback type="invalid">
                                3 ou 4 chiffres requis
                            </Form.Control.Feedback>
                        </Form.Group>
                    </div>

                    {error && (
                        <div className="text-danger mt-3 fw-medium text-center">{error}</div>
                    )}
                </Form>

                <Button
                    onClick={simulatePayment}
                    disabled={loading}
                    variant="success"
                    className="w-100 mt-4 rounded-pill py-2 fw-semibold d-flex justify-content-center align-items-center"
                >
                    {loading ? (
                        <div className="spinner-border spinner-border-sm me-2" />
                    ) : (
                        <>Payer {price?.toFixed(2)} €</>
                    )}
                </Button>
            </Modal.Body>
        </Modal>
    );
};

export default PaymentModal;