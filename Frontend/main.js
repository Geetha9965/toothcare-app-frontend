/**
 * MAIN.JS 
 * App navigation and Auth Guard
 */

const publicPages = ['index.html', 'login.html', 'signup.html'];
const currentPage = window.location.pathname.split('/').pop();

// Protect private routes
if (!publicPages.includes(currentPage) && currentPage !== '') {
    const user = localStorage.getItem('loggedInUser');
    if (!user) {
        window.location.href = 'login.html';
    }
}

// Global Logout Function
function logout() {
    localStorage.removeItem('loggedInUser');
    window.location.href = 'login.html';
}

// Update Home Page Name Profile
const userNameDisplay = document.getElementById('userNameDisplay');
if (userNameDisplay) {
    const user = localStorage.getItem('loggedInUser');
    if (user) {
        userNameDisplay.textContent = user;
    }
}

// Highlight the Active Bottom Navigation Tab automatically
document.addEventListener("DOMContentLoaded", () => {
    const pageIdMap = {
        'home.html': 'nav-home',
        'patients.html': 'nav-patients',
        'capture.html': 'nav-capture',
        'history.html': 'nav-history',
        'settings.html': 'nav-settings'
    };
    
    // Find matching ID based on current page URL
    const activeNavId = pageIdMap[currentPage];
    if (activeNavId) {
        const activeLink = document.getElementById(activeNavId);
        if (activeLink) activeLink.classList.add('active');
    }
});
