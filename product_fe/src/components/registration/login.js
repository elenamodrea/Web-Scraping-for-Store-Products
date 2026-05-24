import React, { useState } from 'react';
import { Grid, Paper, Avatar, TextField, Button, Typography, Link } from '@material-ui/core';
import LoginIcon from '@mui/icons-material/Login';
import { useNavigate } from 'react-router-dom';
import './Login.css';
import axios from 'axios';

const Login = () => {
    const navigate = useNavigate();
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');

    const handleLogin = async () => {
        if (!email || !password) {
            alert('Please enter both email and password.');
        }
        try {
            const response = await axios.post('http://localhost:8080/product/login', {
                email: email,
                password: password,
            });
            const token = response.data.token;
            sessionStorage.setItem('token', token);
            sessionStorage.setItem('userId', response.data.userId);
            sessionStorage.setItem('name', response.data.name);
            sessionStorage.setItem('accessedBefore', 'true')
            console.log(sessionStorage.getItem('token'));
            console.log(sessionStorage.getItem('name'));
            navigate('/');
        } catch (error) {
            console.error('Login error:', error);
            alert('An error occurred. Please try again later.');
        }
    };

    return (
         <div className="centerStyle" >
            <Paper className="paperStyle" elevation={10} >
                <Grid align='center'>
                    <Avatar className="avatarStyle"><LoginIcon /></Avatar>
                    <h2>Sign In</h2>
                </Grid>
                <TextField label='Email' placeholder='Enter email' fullWidth required onChange={(e) => setEmail(e.target.value)} />
                <TextField label='Password' placeholder='Enter password' type='password' fullWidth required onChange={(e) => setPassword(e.target.value)} />

                <Button type='submit' variant="contained" className="btnStyle" fullWidth onClick={handleLogin}>
                    Sign in
                </Button>

                <Typography className="spacingStyle"> Do you have an account ?
                    <Link to="/register" onClick={() => navigate('/register')}>
                        Sign Up
                    </Link>
                </Typography>
            </Paper>
        </div>
    );
}
export default Login;
