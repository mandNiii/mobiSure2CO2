import React from 'react';
import {BrowserRouter as Router, Routes, Route, Navigate} from 'react-router-dom';
import LoginForm from "./components/auth/LoginForm";
import RegisterForm from "./components/auth/RegisterForm";
import Home from './components/home/Home';
import PrivateRoute from "./components/auth/PrivateRoute";
import {AuthProvider} from "./components/auth/AuthContext";
import Navbar from "./components/Navbar";
import ProfilePage from './components/account/ProfilePage';
import InternalHome from './components/internal/InternalHome';
import GestionInternalUser from './components/internal/Gestion/GestionInternalUser';
import GestionAdmin from "./components/admin/Gestion/GestionAdmin";
import AdminHome from "./components/admin/AdminHome";
import MesDevisWidget from './components/client/dashboard/widgets/MesDevisWidget';
import MesSinistres from './components/client/dashboard/sinistre/MesSinistre';
import Offers from './components/offres/Offers';
import CreateInternalUserPage from "./components/admin/Gestion/CreateInternalUserPage";
import {AUTHORITIES} from "./config/constants";
import { ToastContainer } from "react-toastify";
import 'react-toastify/dist/ReactToastify.css';
import ClientContractForm from './components/contract/ClientContractForm';
import DevisForm from './components/devis/DevisForm';
import MesContracts from './components/client/dashboard/contracts/MesContracts';
import ClientDashBoard from './components/client/dashboard/ClientDashBoard';
import AssistanceRequest from './components/client/dashboard/assistances/AssistanceRequest';
import AssistanceInternalRequests from './components/internal/assistance/AssistanceInternalRequest';
import CreateAssistanceFilePage from './components/internal/assistance/CreateAssistanceFilePage';
import About from "./components/home/About";
import Contact from "./components/home/Contact";

const App = () => {
    return (
        <AuthProvider>
            <Router>
                <div>
                    <ToastContainer position="top-center" autoClose={5000} theme="light" />
                    <Navbar />
                    <Routes>
                        <Route path="/login" element={<LoginForm />} />
                        <Route path="/register" element={<RegisterForm />} />
                        <Route path="/home" element={<Home />} />
                        <Route path="/about" element={<About/>} />
                        <Route path="/contact" element={<Contact />} />
                        <Route path="/" element={<Navigate to="/home" />} />

                        <Route path="/clientHome" element={<PrivateRoute element={<ClientDashBoard />} requiredRoles={[AUTHORITIES.CLIENT]} />} />
                        <Route path="/mes-devis" element={<MesDevisWidget />}/>
                        <Route path="/mes-sinistres" element={<PrivateRoute element={<MesSinistres />} requiredRoles={[AUTHORITIES.CLIENT]} />} />
                        <Route path="/offres" element={<PrivateRoute element={<Offers />} requiredRoles={[AUTHORITIES.CLIENT]} />} />
                        <Route path="/mes-contrats" element={<PrivateRoute element={<MesContracts />} requiredRoles={[AUTHORITIES.CLIENT]} />} />
                        <Route path="/demande-assistance/:contractId" element={<PrivateRoute element={<AssistanceRequest />} requiredRoles={[AUTHORITIES.CLIENT]} />} />

                        <Route path="/advisor" element={<PrivateRoute element={<InternalHome />} requiredRoles={[AUTHORITIES.INTERNAL]} />}/>
                        <Route path="/gestionInternalUser" element={<PrivateRoute element={<GestionInternalUser />} requiredRoles={[AUTHORITIES.INTERNAL]} />}/>
                        <Route path="/profile" element={<PrivateRoute element={<ProfilePage />}
                                                                     requiredRole={[AUTHORITIES.INTERNAL, AUTHORITIES.CLIENT, AUTHORITIES.ADMIN]} />} />
                        <Route path="/advisor/assistances" element={<PrivateRoute element={<AssistanceInternalRequests />} requiredRoles={[AUTHORITIES.INTERNAL]} />} />
                        <Route path="/advisor/assistances/:assistanceId/create-file" element={<PrivateRoute element={<CreateAssistanceFilePage />} requiredRoles={[AUTHORITIES.INTERNAL]} />} />
                        <Route path="/adminHome" element={<PrivateRoute element={<AdminHome />} requiredRoles={[AUTHORITIES.ADMIN]} />} />
                        <Route path="/gestionAdmin" element={<PrivateRoute element={<GestionAdmin />} requiredRoles={[AUTHORITIES.ADMIN]} />} />
                        <Route path="/createInternalUser" element={<PrivateRoute element={<CreateInternalUserPage />} requiredRoles={[AUTHORITIES.ADMIN]} />} />
                   
                        <Route path="/clientContract" element={<PrivateRoute element={ <ClientContractForm />} requiredRoles={[AUTHORITIES.CLIENT]} /> } />
                        <Route path="/createDevis" element={<DevisForm />} />
                    </Routes>

                </div>
            </Router>
        </AuthProvider>
    );
};

export default App;