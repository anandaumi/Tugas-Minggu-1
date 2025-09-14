package com.sqabatch24.javadasar;

public class Cart {
    private Product product;
    private byte quantity;

    public Cart(Product product, byte quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public byte getQuantity() {
        return quantity;
    }

    public int getSubtotal() {
        return product.getPrice() * quantity;
    }
}
