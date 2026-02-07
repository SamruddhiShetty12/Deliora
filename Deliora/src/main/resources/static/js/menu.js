// API Base URL
const API_BASE_URL = 'http://localhost:8081/api';

// Get restaurant ID from URL
const urlParams = new URLSearchParams(window.location.search);
const restaurantId = urlParams.get('restaurantId') || localStorage.getItem('selectedRestaurantId');

// Load menu on page load
document.addEventListener('DOMContentLoaded', function() {
    if (!restaurantId) {
        alert('No restaurant selected!');
        window.location.href = 'home.html';
        return;
    }
    
    loadRestaurantInfo();
    loadMenu();
    updateCartCount();
});

// Load restaurant information
function loadRestaurantInfo() {
    fetch(`${API_BASE_URL}/restaurants/${restaurantId}`)
        .then(response => response.json())
        .then(restaurant => {
            document.getElementById('restaurant-info').innerHTML = `
                <div style="background: white; padding: 20px; border-radius: 12px; margin-bottom: 20px;">
                    <h2>${restaurant.name}</h2>
                    <div style="display: flex; gap: 20px; margin-top: 10px; color: #666;">
                        <span>⭐ ${restaurant.rating}</span>
                        <span>🕒 ${restaurant.eta} mins</span>
                        <span>📍 ${restaurant.address}</span>
                    </div>
                    <p style="margin-top: 10px; color: #999;">${restaurant.description}</p>
                </div>
            `;
        })
        .catch(error => console.error('Error loading restaurant info:', error));
}

// Load menu items
function loadMenu() {
    fetch(`${API_BASE_URL}/menu/restaurant/${restaurantId}`)
        .then(response => response.json())
        .then(menuItems => {
            displayMenu(menuItems);
        })
        .catch(error => {
            console.error('Error loading menu:', error);
            document.getElementById('menu-list').innerHTML = 
                '<p class="error-message">Failed to load menu. Please try again.</p>';
        });
}

// Display menu items
function displayMenu(menuItems) {
    const container = document.getElementById('menu-list');
    
    if (menuItems.length === 0) {
        container.innerHTML = '<p>No menu items available.</p>';
        return;
    }
    
    container.innerHTML = menuItems.map(item => `
        <div class="menu-card">
            <img src="${item.image}" alt="${item.itemName}" onerror="this.src='images/placeholder.jpg'">
            <div class="menu-info">
                <h4>${item.itemName}</h4>
                <p>${item.description || 'Delicious food item'}</p>
                <div class="menu-footer">
                    <span class="price">₹${item.price.toFixed(2)}</span>
                    <button class="add-to-cart-btn" onclick="addToCart(${item.id}, '${item.itemName}', ${item.price})">
                        Add to Cart
                    </button>
                </div>
                ${item.rating ? `<div style="margin-top: 5px; color: #ff9800; font-size: 14px;">⭐ ${item.rating}</div>` : ''}
            </div>
        </div>
    `).join('');
}

// Add item to cart
function addToCart(menuId, itemName, price) {
    const cartData = {
        menuId: menuId,
        quantity: 1
    };
    
    fetch(`${API_BASE_URL}/cart/add`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(cartData)
    })
    .then(response => response.json())
    .then(cart => {
        // Show success message
        showNotification(`${itemName} added to cart!`);
        updateCartCount();
    })
    .catch(error => {
        console.error('Error adding to cart:', error);
        alert('Failed to add item to cart. Please try again.');
    });
}

// Update cart count
function updateCartCount() {
    fetch(`${API_BASE_URL}/cart`)
        .then(response => response.json())
        .then(cart => {
            const itemCount = Object.keys(cart.items || {}).length;
            document.getElementById('cart-count').textContent = itemCount;
        })
        .catch(error => console.error('Error updating cart count:', error));
}

// Show notification
function showNotification(message) {
    const notification = document.createElement('div');
    notification.textContent = message;
    notification.style.cssText = `
        position: fixed;
        top: 80px;
        right: 20px;
        background: #4CAF50;
        color: white;
        padding: 15px 25px;
        border-radius: 8px;
        box-shadow: 0 4px 12px rgba(0,0,0,0.2);
        z-index: 1000;
        animation: slideIn 0.3s ease;
    `;
    
    document.body.appendChild(notification);
    
    setTimeout(() => {
        notification.style.animation = 'slideOut 0.3s ease';
        setTimeout(() => notification.remove(), 300);
    }, 2000);
}