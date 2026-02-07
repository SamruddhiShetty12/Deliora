package com.deliora.model;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "orders")
public class Order {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "orderId")
    private Integer orderId;
    
    @Column(name = "userId")
    private Integer userId;
    
    @Column(name = "restaurantId", nullable = false)
    private Integer restaurantId;
    
    @Column(name = "totalAmount", nullable = false)
    private Double totalAmount;
    
    @Column(nullable = false)
    private String status = "Pending";
    
    @Column(name = "paymentMethod", nullable = false)
    private String paymentMethod;
    
    @Column(name = "deliveryAddress", nullable = false, columnDefinition = "TEXT")
    private String deliveryAddress;
    
    @Column(name = "customerName", nullable = false)
    private String customerName;
    
    @Column(name = "customerPhone", nullable = false)
    private String customerPhone;
    
    @Column(name = "customerEmail")
    private String customerEmail;
    
    @Column(name = "specialInstructions", columnDefinition = "TEXT")
    private String specialInstructions;
    
    @Column(name = "orderDate", updatable = false)
    private Timestamp orderDate;
    
    @PrePersist
    protected void onCreate() {
        orderDate = new Timestamp(System.currentTimeMillis());
    }
    
    // Constructors
    public Order() {
    }
    
    // Getters and Setters
    public Integer getOrderId() {
        return orderId;
    }
    
    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }
    
    public Integer getUserId() {
        return userId;
    }
    
    public void setUserId(Integer userId) {
        this.userId = userId;
    }
    
    public Integer getRestaurantId() {
        return restaurantId;
    }
    
    public void setRestaurantId(Integer restaurantId) {
        this.restaurantId = restaurantId;
    }
    
    public Double getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public String getDeliveryAddress() {
        return deliveryAddress;
    }
    
    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public String getCustomerPhone() {
        return customerPhone;
    }
    
    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }
    
    public String getCustomerEmail() {
        return customerEmail;
    }
    
    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }
    
    public String getSpecialInstructions() {
        return specialInstructions;
    }
    
    public void setSpecialInstructions(String specialInstructions) {
        this.specialInstructions = specialInstructions;
    }
    
    public Timestamp getOrderDate() {
        return orderDate;
    }
    
    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }
}