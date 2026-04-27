import Notif from "../../shared/Notif";
import {useAuth} from "../../auth/AuthContext";
import CardButton from '../../shared/CardButton';
import {useNavigate} from "react-router-dom";

const ClientDashBoard = () => {

    const {user} = useAuth();

    const navigate = useNavigate();

    const homeOptions = [
        {
            title: 'Souscrire à un contrat',
            route: '/clientContract',
            iconClass: 'bi bi-file-earmark-check',
            bgColor: 'bg-success'
        },
        {
            title: 'Voir mes contrats',
            route: '/mes-contrats',
            iconClass: 'bi bi-folder2-open',
            bgColor: 'bg-secondary'
        },
        {
            title: 'Prendre un RDV',
            route: '', iconClass: 'bi bi-calendar-check',
            bgColor: 'bg-warning'}
    ];


    return (
        <div className="container mt-4">
            <div className="d-flex justify-content-between align-items-center mb-4">
                <h1 className="h3">Tableau de bord</h1>
                <div className="position-relative">
                    <Notif userId={user.id}/>
                </div>
            </div>

            <div className="row g-4">
                {homeOptions.map((option) => (
                    <CardButton
                        key={option.route}
                        title={option.title}
                        onClick={() => navigate(option.route)}
                        iconClass={option.iconClass}
                        bgColor={option.bgColor}
                        className="dashboard-card"
                        ariaLabel={`Naviguer vers ${option.title}`}
                    />
                ))}
            </div>
        </div>
    );
};

export default ClientDashBoard;