// Get orderId from localStorage
      const orderId = localStorage.getItem('lastOrderId');
      
      if (orderId) {
          document.getElementById('order-id').textContent = orderId;
          
          // Fetch order details
          fetch(`/api/orders/${orderId}`)
              .then(response => response.json())
              .then(data => {
                  const order = data.order;
                  document.getElementById('order-info').innerHTML = `
                      <div class="detail-row">
                          <span>Customer:</span>
                          <span>${order.customerName}</span>
                      </div>
                      <div class="detail-row">
                          <span>Phone:</span>
                          <span>${order.customerPhone}</span>
                      </div>
                      <div class="detail-row">
                          <span>Total:</span>
                          <span>₹${order.totalAmount.toFixed(2)}</span>
                      </div>
                      <div class="detail-row">
                          <span>Status:</span>
                          <span class="status-badge">${order.status}</span>
                      </div>
                  `;
              })
              .catch(error => console.error('Error:', error));
          
          // Clear orderId from localStorage
          localStorage.removeItem('lastOrderId');
      } else {
          document.getElementById('order-info').innerHTML = '<p>No order found!</p>';
      }