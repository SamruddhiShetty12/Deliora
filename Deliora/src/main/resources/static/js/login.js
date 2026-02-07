// API Base URL
const API_BASE_URL = 'http://localhost:8081/api';

// Handle login form submission
document.getElementById('login-form').addEventListener('submit', function(e) {
    e.preventDefault();
    
    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;
    
    const loginData = {
        email: email,
        password: password
    };
    
    fetch(`${API_BASE_URL}/users/login`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(loginData)
    })
    .then(response => response.json())
    .then(result => {
        if (result.success) {
            // Store user data
            const user = {
                userId: result.userId,
                name: result.name,
                email: result.email,
                phone: result.phone,
                address: result.address
            };
            localStorage.setItem('user', JSON.stringify(user));
            
            // Redirect to home
            window.location.href = 'home.html';
        } else {
            // Show error
            showError(result.message || 'Invalid email or password');
        }
    })
    .catch(error => {
        console.error('Login error:', error);
        showError('Login failed. Please try again.');
    });
});

// Show error message
function showError(message) {
    const errorDiv = document.getElementById('error-message');
    errorDiv.textContent = message;
    errorDiv.style.display = 'block';
    
    setTimeout(() => {
        errorDiv.style.display = 'none';
    }, 5000);
}