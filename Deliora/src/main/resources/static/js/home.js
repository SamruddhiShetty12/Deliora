// API Base URL
const API_BASE_URL = 'http://localhost:8081/api';

// Load restaurants on page load
document.addEventListener('DOMContentLoaded', function() {
    loadRestaurants();
    updateCartCount();
    checkUserLogin();
});

// Load all restaurants
function loadRestaurants() {
    fetch(`${API_BASE_URL}/restaurants`)
        .then(response => response.json())
        .then(restaurants => {
            displayRestaurants(restaurants);
        })
        .catch(error => {
            console.error('Error loading restaurants:', error);
            document.getElementById('restaurant-list').innerHTML = 
                '<p class="error-message">Failed to load restaurants. Please try again.</p>';
        });
}

// Display restaurants
function displayRestaurants(restaurants) {
    const container = document.getElementById('restaurant-list');
    
    if (restaurants.length === 0) {
        container.innerHTML = '<p>No restaurants available.</p>';
        return;
    }
    
    container.innerHTML = restaurants.map(restaurant => `
        <div class="restaurant-card" onclick="goToMenu(${restaurant.id})">
            <img src="${restaurant.image}" alt="${restaurant.name}" onerror="this.src='images/placeholder.jpg'">
            <div class="restaurant-info">
                <h3>${restaurant.name}</h3>
                <div class="restaurant-meta">
                    <span class="rating">⭐ ${restaurant.rating}</span>
                    <span>🕒 ${restaurant.eta} mins</span>
                </div>
                <p>${restaurant.description}</p>
                <p style="color: #666; font-size: 13px;">📍 ${restaurant.address}</p>
            </div>
        </div>
    `).join('');
}

// Navigate to menu page
function goToMenu(restaurantId) {
    localStorage.setItem('selectedRestaurantId', restaurantId);
    window.location.href = `menu.html?restaurantId=${restaurantId}`;
}

// Update cart count
function updateCartCount() {
    fetch(`${API_BASE_URL}/cart`)
        .then(response => response.json())
        .then(cart => {
            const itemCount = Object.keys(cart.items || {}).length;
            const cartCountElements = document.querySelectorAll('#cart-count');
            cartCountElements.forEach(el => {
                el.textContent = itemCount;
            });
        })
        .catch(error => console.error('Error updating cart count:', error));
}

// Check if user is logged in
function checkUserLogin() {
    const user = JSON.parse(localStorage.getItem('user') || 'null');
    const userNameElement = document.getElementById('user-name');
    const authLink = document.getElementById('auth-link');
    
    if (user && user.userId) {
        if (userNameElement) {
            userNameElement.textContent = `Hi, ${user.name}!`;
            userNameElement.style.color = 'white';
        }
        if (authLink) {
            authLink.textContent = 'Logout';
            authLink.href = '#';
            authLink.onclick = logout;
        }
    }
}

// Logout function
function logout(e) {
    e.preventDefault();
    localStorage.removeItem('user');
    alert('Logged out successfully!');
    window.location.href = 'home.html';
}