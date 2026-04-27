import React, { useState, useEffect } from "react";
import GestionService from "../internal/Gestion/services/GestionService";

const Notif = ({ userId }) => {
    const [notifications, setNotifications] = useState([]);
    const [showNotif, setShowNotif] = useState(false);

    useEffect(() => {
        const fetchNotifications = async () => {
            try {
                const notifs = await GestionService.getNotifs(userId);
                setNotifications(notifs);
            } catch (error) {
                console.error("Erreur lors de la récupération des notifications :", error);
            }
        };
        fetchNotifications();
    }, [userId]);

    const markAsRead = async () => {
        if (notifications.some(n => !n.read)) {
            try {
                await GestionService.markNotifsAsRead(userId);
                setNotifications(prev =>
                    prev.map(n => ({ ...n, read: true }))
                );
            } catch (error) {
                console.error("Erreur mise à jour des notifications :", error);
            }
        }
    };

    const toggleNotif = () => {
        setShowNotif(!showNotif);
        if (!showNotif) markAsRead();
    };

    const unreadCount = notifications.filter(n => !n.read).length;

    return (
        <div className="position-relative">
            <button
                className="btn btn-primary rounded-pill d-flex align-items-center px-3 py-2"
                onClick={toggleNotif}
            >
                <i className="bi bi-bell me-2 fs-5"></i>
                Notifications
                {unreadCount > 0 && (
                    <span className="badge bg-danger rounded-circle ms-2">
                        {unreadCount}
                    </span>
                )}
            </button>

            {showNotif && (
                <div
                    className="position-absolute end-0 mt-2 bg-white border shadow-lg rounded p-3"
                    style={{ minWidth: "340px", zIndex: 1050 }}
                >
                    <div className="d-flex justify-content-between align-items-center mb-3">
                        <h6 className="mb-0 fw-bold">Notifications</h6>
                        <button className="btn-close" onClick={() => setShowNotif(false)}></button>
                    </div>

                    {notifications.length > 0 ? (
                        <div className="list-group">
                            {notifications.map((notif, idx) => (
                                <div
                                    key={idx}
                                    className={`list-group-item list-group-item-action d-flex justify-content-between ${
                                        notif.read ? "list-group-item-secondary" : "list-group-item-light"
                                    }`}
                                >
                                    <div className="d-flex align-items-start">
                                        <i
                                            className={`bi me-3 mt-1 ${
                                                notif.read ? "bi-info-circle-fill text-muted" : "bi-info-circle text-primary"
                                            }`}
                                        ></i>
                                        <div>
                                            <div className="fw-semibold">{notif.content}</div>
                                        </div>
                                    </div>
                                </div>
                            ))}
                        </div>
                    ) : (
                        <p className="text-muted text-center mb-0">Aucune notification</p>
                    )}
                </div>
            )}
        </div>
    );
};

export default Notif;