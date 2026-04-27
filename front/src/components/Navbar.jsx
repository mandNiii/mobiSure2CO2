import React from 'react';
import {Link, useNavigate} from 'react-router-dom';
import { useAuth } from './auth/AuthContext';
import { Container, Navbar, Button, Nav } from "react-bootstrap";
import "./Navbar.css";
import AccountInfo from "./account/AccountInfo";
import {AUTHORITIES} from "../config/constants";

const AppNavbar = () => {

    const { isAuthenticated, logout, user } = useAuth();

    const navigate = useNavigate();

    const handleLogout = () => {
        logout();
    };

    const handleHomeRedirect = () => {
        if (user.role === AUTHORITIES.ADMIN) {
            navigate("/adminHome");
        } else if (user.role === AUTHORITIES.INTERNAL) {
            navigate("/advisor");
        } else if (user.role === AUTHORITIES.CLIENT) {
            navigate("/clientHome");
        } else {
            navigate("/home");
        }
    };

    return (
        <Navbar
            collapseOnSelect
            expand="lg"
            className="custom-navbar"
            variant="dark"
        >
            <Container>
                <Navbar.Brand as={Link} to="/" className="navbar-brand">
                    AssurMob
                </Navbar.Brand>
                <Navbar.Toggle aria-controls="basic-navbar-nav" />
                <Navbar.Collapse id="basic-navbar-nav">
                    <Nav className="me-auto">
                        <Nav.Link as={Link} to="/about" className="nav-link-custom">
                            About
                        </Nav.Link>
                        <Nav.Link as={Link} to="/contact" className="nav-link-custom">
                            Contact
                        </Nav.Link>
                    </Nav>
                    <Nav className="ms-auto d-flex align-items-center">
                        {!isAuthenticated ? (
                            <>
                                <Button
                                    as={Link}
                                    to="/login"
                                    variant="outline-light"
                                    className="me-2"
                                >
                                    Login
                                </Button>
                                <Button
                                    as={Link}
                                    to="/register"
                                    variant="outline-light"
                                >
                                    Créer un compte
                                </Button>
                            </>
                        ) : (
                            <>
                                <Button
                                    variant="outline-light"
                                    className="me-2"
                                    onClick={handleHomeRedirect}
                                >
                                    Home
                                </Button>
                                <Button
                                    variant="outline-danger"
                                    className="me-3"
                                    onClick={handleLogout}
                                >
                                    Logout
                                </Button>
                                <div>
                                    <AccountInfo />
                                </div>
                            </>
                        )}
                    </Nav>
                </Navbar.Collapse>
            </Container>
        </Navbar>
    );
};

export default AppNavbar;