// API Base URL
const API_BASE_URL = 'http://localhost:8081/api';

let cartData = null;

// Load order summary on page load
document.addEventListener('DOMContentLoaded', function() {
    loadOrderSummary();
    loadUserData();
    
    // Handle form submission
    document.getElementById('checkout-form').addEventListener('submit', placeOrder);
});

// Load order summary
function loadOrderSummary() {
    fetch(`${API_BASE_URL}/cart`)
        .then(response => response.json())
        .then(cart => {
            cartData = cart;
            displayOrderSummary(cart);
        })
        .catch(error => {
            console.error('Error loading cart:', error);
            alert('Failed to load order summary. Please try again.');
        });
}

// Display order summary
function displayOrderSummary(cart) {
    if (!cart.items || Object.keys(cart.items).length === 0) {
        alert('Your cart is empty!');
        window.location.href = 'home.html';
        return;
    }
    
    const summaryContainer = document.getElementById('order-summary');
    
    summaryContainer.innerHTML = Object.values(cart.items).map(item => `
        <div class="cart-item" style="padding: 10px 0; border-bottom: 1px solid #f0f0f0;">
            <div style="display: flex; justify-content: space-between;">
                <div>
                    <strong>${item.itemName}</strong>
                    <p style="font-size: 14px; color: #666;">Qty: ${item.quantity} × ₹${item.price.toFixed(2)}</p>
                </div>
                <div>
                    <strong>₹${item.subtotal.toFixed(2)}</strong>
                </div>
            </div>
        </div>
    `).join('');
    
    // Calculate totals
    const subtotal = cart.totalPrice || 0;
    const tax = subtotal * 0.05;
    const deliveryFee = 40;
    const total = subtotal + tax + deliveryFee;
    
    document.getElementById('summary-subtotal').textContent = `₹${subtotal.toFixed(2)}`;
    document.getElementById('summary-tax').textContent = `₹${tax.toFixed(2)}`;
    document.getElementById('summary-total').textContent = `₹${total.toFixed(2)}`;
}

// Load user data if logged in
function loadUserData() {
    const user = JSON.parse(localStorage.getItem('user') || 'null');
    
    if (user && user.userId) {
        document.getElementById('customer-name').value = user.name || '';
        document.getElementById('customer-phone').value = user.phone || '';
        document.getElementById('customer-email').value = user.email || '';
        document.getElementById('delivery-address').value = user.address || '';
    }
}

// Place order
function placeOrder(e) {
    e.preventDefault();
    
    if (!cartData || !cartData.items || Object.keys(cartData.items).length === 0) {
        alert('Your cart is empty!');
        return;
    }
    
    // Get user data
    const user = JSON.parse(localStorage.getItem('user') || 'null');
    const restaurantId = parseInt(localStorage.getItem('selectedRestaurantId') || '0');
    
    // Calculate total
    const subtotal = cartData.totalPrice || 0;
    const tax = subtotal * 0.05;
    const deliveryFee = 40;
    const totalAmount = subtotal + tax + deliveryFee;
    
    // Get form data
    const orderData = {
        userId: user ? user.userId : 0,
        restaurantId: restaurantId,
        totalAmount: totalAmount,
        paymentMethod: document.querySelector('input[name="payment"]:checked').value,
        deliveryAddress: document.getElementById('delivery-address').value,
        customerName: document.getElementById('customer-name').value,
        customerPhone: document.getElementById('customer-phone').value,
        customerEmail: document.getElementById('customer-email').value || null,
        specialInstructions: document.getElementById('special-instructions').value || null
    };
    
    // Place order
    fetch(`${API_BASE_URL}/orders`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(orderData)
    })
    .then(response => response.json())
    .then(result => {
        if (result.success) {
            // Store order ID
            localStorage.setItem('lastOrderId', result.orderId);
            
            // Redirect to confirmation page
            window.location.href = 'orderConfirmation.html';
        } else {
            alert(result.message || 'Failed to place order. Please try again.');
        }
    })
    .catch(error => {
        console.error('Error placing order:', error);
        alert('Failed to place order. Please try again.');
    });
}