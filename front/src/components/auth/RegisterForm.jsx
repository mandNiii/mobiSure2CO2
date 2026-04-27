import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import AuthService from './service/AuthService';
import '../Form.css';

const RegisterForm = () => {

    const [firstName, setFirstName] = useState('');
    const [lastName, setLastName] = useState('');
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [login, setLogin] = useState('');
    const [phoneNumber, setPhoneNumber] = useState('');
    const [address, setAddress] = useState('');
    const [error, setError] = useState(null);
    const navigate = useNavigate();


    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            await AuthService.register({
                login,
                password,
                firstName,
                lastName,
                email,
                phoneNumber,
                address,
            });
            setError(null);
            navigate('/login');
        } catch (err) {
            setError(err.message);
        }
    };


    return (
        <div className="centered-form-container">
            <div className="centered-form">
                <h2>Register</h2>
                {error && <div className="error-message">{error}</div>}
                <form onSubmit={handleSubmit}>
                    <div className="form-group">
                        <label>Login:</label>
                        <input type="text" value={login} onChange={(e) => setLogin(e.target.value)} required/>
                    </div>
                    <div className="form-group">
                        <label>Password:</label>
                        <input type="password" value={password} onChange={(e) => setPassword(e.target.value)} required/>
                    </div>
                    <div className="form-group">
                        <label>Email:</label>
                        <input type="email" value={email} onChange={(e) => setEmail(e.target.value)} required/>
                    </div>
                    <div className="form-group">
                        <label>Address:</label>
                        <input type="text" value={address} onChange={(e) => setAddress(e.target.value)} required/>
                    </div>
                    <div className="form-group">
                        <label>First Name:</label>
                        <input type="text" value={firstName} onChange={(e) => setFirstName(e.target.value)}/>
                    </div>
                    <div className="form-group">
                        <label>Last Name:</label>
                        <input type="text" value={lastName} onChange={(e) => setLastName(e.target.value)}/>
                    </div>
                    <div className="form-group">
                        <label>Phone Number:</label>
                        <input type="text" value={phoneNumber}
                               onChange={(e) => setPhoneNumber(e.target.value)}/>
                    </div>
                    <div className="button-group">
                        <button type="submit" className="button-register">Register</button>
                    </div>
                </form>
            </div>
        </div>
    );
};

export default RegisterForm;
