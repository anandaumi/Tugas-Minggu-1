package com.sqabatch24.javadasar;

public class Payment {
    private Cart[] carts;
    private int discount; // persen diskon (30, 50, 70)

    public Payment(Cart[] carts, int discount) {
        this.carts = carts;
        this.discount = discount;
    }

    public void summary() {
        int grandTotal = 0;

        System.out.println("===== RINGKASAN BELANJA =====");
        for (Cart cart : carts) {
            int subtotal = cart.getSubtotal();
            grandTotal += subtotal;
            System.out.println(
                "ID: " + cart.getProduct().getId() +
                " | Nama: " + cart.getProduct().getName() +
                " | Qty: " + cart.getQuantity() +
                " | Harga: " + cart.getProduct().getPrice() +
                " | Subtotal: " + subtotal
            );
        }

        // Hitung diskon
        double discountAmount = grandTotal * (discount / 100.0);
        double afterDiscount = grandTotal - discountAmount;

        System.out.println("-----------------------------------------");
        System.out.println("Harga before discount: " + grandTotal);
        System.out.println("Diskon: " + discount + "%");
        System.out.println("Harga diskon: " + discountAmount);
        System.out.println("Harga after discount: " + afterDiscount);
    }
}
