import React, { useState } from 'react';
import {
    Grid,
    Paper,
    Avatar,
    TextField,
    Button,
    FormLabel,
    FormControl,
    RadioGroup,
    FormControlLabel,
    Radio
} from '@material-ui/core';
import LoupeIcon from '@mui/icons-material/Loupe';
import './Register.css';
import axios from "axios";
import {useNavigate} from "react-router-dom";

const SignUp = () => {
    const [password, setPassword] = useState('');
    const [confirmPassword, setConfirmPassword] = useState('');
    const [passwordsMatch, setPasswordsMatch] = useState(true);
    const [email, setEmail] = useState('');
    const [emailError, setEmailError] = useState('');
    const [userName, setUserName] = useState('');
    const [passwordError, setPasswordError] = useState('');
    const emailRegex = /^[A-Z0-9._%+-]+@[A-Z0-9.-]+\.[A-Z]{2,}$/i;
    const navigate = useNavigate();

    const handleChangeName = (event) => {
        setUserName(event.target.value);
    };

    const validatePassword = (value) => {
        const strongPasswordRegex = /^(?=.*[A-Za-z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}$/;
        return strongPasswordRegex.test(value);
    };

    const handleChangePassword = (event) => {
        const newPassword = event.target.value;
        setPassword(newPassword);
        setPasswordsMatch(newPassword === confirmPassword);
        if (!validatePassword(newPassword)) {
            setPasswordError('Password must contain at least 1 capital letter, 1 number, 1 special character and be at least 8 characters long.');
        } else {
            setPasswordError('');
        }
    };

    const handleChangeConfirmPassword = (event) => {
        setConfirmPassword(event.target.value);
        setPasswordsMatch(event.target.value === password);
    };

    const handleEmailChange = (e) => {
        const newEmail = e.target.value;
        setEmail(newEmail);
        if (!emailRegex.test(newEmail)) {
            setEmailError('Invalid email format!');
        } else {
            setEmailError('');
        }
    };

    const allRequiredFieldsComplete =
        userName.trim() !== '' &&
        email.trim() !== '' &&
        password.trim() !== '' &&
        confirmPassword.trim() !== '' &&
        passwordsMatch &&
        emailError.length === 0;

    const handleSignUp = async () => {
        if (allRequiredFieldsComplete) {
            try{
                const response = await axios.post('http://localhost:8080/product/register', {
                    name: userName,
                    email: email,
                    password: password,
                });
                navigate('/login');
            } catch (error) {
                console.error('Get error:', error);
                alert('An error occurred. Please try again later.'+ error);
            }

        }
    };

    return (
        <div className="centerStyle">
            <Paper elevation={10} className="paperStyle">
                <Grid align='center'>
                    <Avatar className="avatarStyle"><LoupeIcon/></Avatar>
                    <h2>Sign Up</h2>
                </Grid>
                <TextField
                    label='Name'
                    placeholder='Enter name'
                    fullWidth
                    required
                    value={userName}
                    onChange={handleChangeName}
                />
                <TextField
                    label='Email'
                    placeholder='Enter email'
                    fullWidth
                    required
                    value={email}
                    onChange={handleEmailChange}
                    error={emailError.length > 0}
                    helperText={emailError}
                />
                <TextField
                    label='Password'
                    placeholder='Enter password'
                    type='password'
                    fullWidth
                    required
                    value={password}
                    error={passwordError.length > 0}
                    helperText={passwordError}
                    onChange={handleChangePassword}
                />
                <TextField
                    label='Confirm Password'
                    placeholder='Confirm your password'
                    type='password'
                    fullWidth
                    required
                    value={confirmPassword}
                    onChange={handleChangeConfirmPassword}
                />
                {passwordsMatch === false && (
                    <p style={{ color: 'red' }}>Passwords do not match!</p>
                )}
                {!allRequiredFieldsComplete && (
                    <p style={{ color: 'red' }}>Not all required fields are complete!</p>
                )}
                <Button
                    type='submit'
                    variant="contained"
                    className="btnStyle"
                    fullWidth
                    onClick={handleSignUp}
                >Sign up</Button>
            </Paper>
        </div>
    );
}

export default SignUp;
