
// API Base URL
const API_BASE_URL = 'http://localhost:8081/api';

// Handle registration form submission
document.getElementById('register-form').addEventListener('submit', function(e) {
    e.preventDefault();
    
    const password = document.getElementById('password').value;
    const confirmPassword = document.getElementById('confirm-password').value;
    
    // Check if passwords match
    if (password !== confirmPassword) {
        showError('Passwords do not match!');
        return;
    }
    
    const userData = {
        name: document.getElementById('name').value,
        email: document.getElementById('email').value,
        phone: document.getElementById('phone').value,
        password: password,
        address: document.getElementById('address').value || null
    };
    
    fetch(`${API_BASE_URL}/users/register`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(userData)
    })
    .then(response => response.json())
    .then(result => {
        if (result.success) {
            // Store user data
            const user = {
                userId: result.userId,
                name: result.name,
                email: result.email
            };
            localStorage.setItem('user', JSON.stringify(user));
            
            // Show success and redirect
            alert('Registration successful!');
            window.location.href = 'home.html';
        } else {
            showError(result.message || 'Registration failed');
        }
    })
    .catch(error => {
        console.error('Registration error:', error);
        showError('Registration failed. Please try again.');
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
