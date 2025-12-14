package com.example.ecom.payload;

public class OrderItemRequest {
    private Long productId;  // Must exist
    private int quantity;

    // getters & setters
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
