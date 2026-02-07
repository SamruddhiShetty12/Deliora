// API Base URL
const API_BASE_URL = 'http://localhost:8081/api';

// Load cart on page load
document.addEventListener('DOMContentLoaded', function() {
    loadCart();
});

// Load cart from server
function loadCart() {
    fetch(`${API_BASE_URL}/cart`)
        .then(response => response.json())
        .then(cart => {
            displayCart(cart);
        })
        .catch(error => {
            console.error('Error loading cart:', error);
            alert('Failed to load cart. Please try again.');
        });
}

// Display cart items
function displayCart(cart) {
    const emptyCart = document.getElementById('empty-cart');
    const cartContent = document.getElementById('cart-content');
    const cartItemsContainer = document.getElementById('cart-items');
    
    if (!cart.items || Object.keys(cart.items).length === 0) {
        emptyCart.style.display = 'block';
        cartContent.style.display = 'none';
        return;
    }
    
    emptyCart.style.display = 'none';
    cartContent.style.display = 'block';
    
    // Display items
    cartItemsContainer.innerHTML = Object.values(cart.items).map(item => `
        <div class="cart-item">
            <div class="item-details">
                <h4>${item.itemName}</h4>
                <p class="item-price">₹${item.price.toFixed(2)} each</p>
            </div>
            <div class="quantity-controls">
                <button class="quantity-btn" onclick="updateQuantity(${item.menuId}, ${item.quantity - 1})">-</button>
                <span style="min-width: 30px; text-align: center; font-weight: bold;">${item.quantity}</span>
                <button class="quantity-btn" onclick="updateQuantity(${item.menuId}, ${item.quantity + 1})">+</button>
            </div>
            <div>
                <p class="item-price">₹${item.subtotal.toFixed(2)}</p>
                <button class="remove-btn" onclick="removeItem(${item.menuId})">Remove</button>
            </div>
        </div>
    `).join('');
    
    // Calculate totals
    const subtotal = cart.totalPrice || 0;
    const tax = subtotal * 0.05;
    const deliveryFee = 40;
    const total = subtotal + tax + deliveryFee;
    
    document.getElementById('subtotal').textContent = `₹${subtotal.toFixed(2)}`;
    document.getElementById('tax').textContent = `₹${tax.toFixed(2)}`;
    document.getElementById('total').textContent = `₹${total.toFixed(2)}`;
}

// Update item quantity
function updateQuantity(menuId, quantity) {
    if (quantity < 1) {
        removeItem(menuId);
        return;
    }
    
    const updateData = {
        menuId: menuId,
        quantity: quantity
    };
    
    fetch(`${API_BASE_URL}/cart/update`, {
        method: 'PUT',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(updateData)
    })
    .then(response => response.json())
    .then(cart => {
        displayCart(cart);
    })
    .catch(error => {
        console.error('Error updating cart:', error);
        alert('Failed to update cart. Please try again.');
    });
}

// Remove item from cart
function removeItem(menuId) {
    if (!confirm('Remove this item from cart?')) {
        return;
    }
    
    fetch(`${API_BASE_URL}/cart/remove/${menuId}`, {
        method: 'DELETE'
    })
    .then(response => response.json())
    .then(cart => {
        displayCart(cart);
    })
    .catch(error => {
        console.error('Error removing item:', error);
        alert('Failed to remove item. Please try again.');
    });
}

// Proceed to checkout
function proceedToCheckout() {
    window.location.href = 'checkout.html';
}