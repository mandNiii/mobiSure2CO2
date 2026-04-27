import React, { useEffect, useState } from 'react';
import AssistanceService from './AssistanceService';
import { toast } from 'react-toastify';
import { BsChatLeftText, BsSend, BsClockHistory } from 'react-icons/bs';

const CommentSection = ({ assistanceFile }) => {
    const [comment, setComment] = useState('');
    const [comments, setComments] = useState([]);
    const [submitting, setSubmitting] = useState(false);

    useEffect(() => {
        if (assistanceFile) {
            setComments(assistanceFile.comments || []);
        }
    }, [assistanceFile]);

    const handleAddComment = async () => {
        if (!comment.trim()) return;

        setSubmitting(true);
        try {
            await AssistanceService.addComment(assistanceFile.id, comment);
            const updatedFile = await AssistanceService.getAssistanceFile(assistanceFile.id);
            setComments(updatedFile.comments || []);
            setComment('');
            toast.success('💬 Commentaire ajouté');
        } catch (error) {
            toast.error("Erreur lors de l'ajout du commentaire");
        } finally {
            setSubmitting(false);
        }
    };

    return (
        <div className="mt-4">

            <div className="bg-white border rounded shadow-sm p-3 mb-4">
                <h6 className="mb-3 text-primary fw-semibold d-flex align-items-center">
                    <BsChatLeftText className="me-2" /> Ajouter un commentaire
                </h6>
                <textarea
                    className="form-control mb-3"
                    rows="3"
                    placeholder="Rédigez un commentaire pour cette assistance..."
                    value={comment}
                    onChange={(e) => setComment(e.target.value)}
                    disabled={submitting}
                    style={{ resize: 'none' }}
                />
                <div className="text-end">
                    <button
                        className="btn btn-outline-primary d-flex align-items-center gap-2"
                        onClick={handleAddComment}
                        disabled={submitting || comment.trim() === ''}
                    >
                        {submitting ? (
                            <>
                                <span className="spinner-border spinner-border-sm" role="status" aria-hidden="true" />
                                Envoi...
                            </>
                        ) : (
                            <>
                                <BsSend /> Envoyer
                            </>
                        )}
                    </button>
                </div>
            </div>

            {/* Liste des commentaires */}
            <div className="bg-light border rounded shadow-sm p-3">
                <h6 className="text-secondary fw-semibold mb-3 d-flex align-items-center">
                    <BsClockHistory className="me-2" /> Historique des commentaires
                </h6>
                {comments.length === 0 ? (
                    <div className="text-muted fst-italic">Aucun commentaire pour l’instant.</div>
                ) : (
                    <ul className="list-unstyled">
                        {comments.map((c, index) => (
                            <li
                                key={index}
                                className="border-start border-3 border-primary ps-3 py-2 mb-2 bg-white rounded"
                            >
                                <span className="d-block text-dark">{c}</span>
                                <small className="text-muted">Commentaire #{index + 1}</small>
                            </li>
                        ))}
                    </ul>
                )}
            </div>
        </div>
    );
};

export default CommentSection;