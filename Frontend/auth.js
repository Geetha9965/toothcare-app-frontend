/**
 * AUTH.JS
 * Handles connectivity to Flask backend for user accounts
 */

const BASE_URL = 'http://127.0.0.1:5000';

function showAlert(element, message, type) {
    element.textContent = message;
    element.classList.remove('hidden', 'alert-success', 'alert-error');
    element.classList.add(`alert-${type}`);
}

// SETUP LOGIN FORM LISTENER
const loginForm = document.getElementById('loginForm');
if (loginForm) {
    loginForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        
        const email = document.getElementById('email').value;
        const password = document.getElementById('password').value;
        const statusAlert = document.getElementById('statusAlert');
        const btnText = document.getElementById('btnText');
        const btnLoader = document.getElementById('btnLoader');
        const loginBtn = document.getElementById('loginBtn');

        // UI Loading State
        btnText.classList.add('hidden');
        btnLoader.classList.remove('hidden');
        loginBtn.disabled = true;

        try {
            const response = await fetch(`${BASE_URL}/login`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ email, password })
            });

            const data = await response.json();

            if (response.ok) {
                showAlert(statusAlert, 'Login successful!', 'success');
                // Store user securely in local storage
                localStorage.setItem('loggedInUser', data.user || email);
                
                // Route navigation inside App
                setTimeout(() => window.location.href = 'home.html', 1000);
            } else {
                showAlert(statusAlert, data.message || 'Invalid credentials.', 'error');
                btnText.classList.remove('hidden');
                btnLoader.classList.add('hidden');
                loginBtn.disabled = false;
            }
        } catch (error) {
            showAlert(statusAlert, 'Cannot connect to server.', 'error');
            btnText.classList.remove('hidden');
            btnLoader.classList.add('hidden');
            loginBtn.disabled = false;
        }
    });
}

// SETUP SIGNUP FORM LISTENER
const signupForm = document.getElementById('signupForm');
if (signupForm) {
    signupForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        
        const name = document.getElementById('name').value;
        const email = document.getElementById('email').value;
        const password = document.getElementById('password').value;
        const statusAlert = document.getElementById('statusAlert');
        const btnText = document.getElementById('btnText');
        const btnLoader = document.getElementById('btnLoader');
        const signupBtn = document.getElementById('signupBtn');

        // UI Loading State
        btnText.classList.add('hidden');
        btnLoader.classList.remove('hidden');
        signupBtn.disabled = true;

        try {
            const response = await fetch(`${BASE_URL}/signup`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ name, email, password })
            });

            const data = await response.json();

            if (response.ok) {
                showAlert(statusAlert, 'Account created successfully! Redirecting...', 'success');
                setTimeout(() => window.location.href = 'login.html', 1500);
            } else {
                showAlert(statusAlert, data.message || 'User already exists.', 'error');
                btnText.classList.remove('hidden');
                btnLoader.classList.add('hidden');
                signupBtn.disabled = false;
            }
        } catch (error) {
            showAlert(statusAlert, 'Cannot connect to server.', 'error');
            btnText.classList.remove('hidden');
            btnLoader.classList.add('hidden');
            signupBtn.disabled = false;
        }
    });
}
