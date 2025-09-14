package com.sqabatch24.javadasar;

public class App {
    public static void main(String[] args) {
        Product produk01 = new Product();
        produk01.setId("P001");
        produk01.setName("Produk 1");
        produk01.setPrice(28000);

        Product produk02 = new Product();
        produk02.setId("P002");
        produk02.setName("Produk 2");
        produk02.setPrice(32000);

        Product produk03 = new Product();
        produk03.setId("P003");
        produk03.setName("Produk 3");
        produk03.setPrice(45000);

        Cart[] carts = {
            new Cart(produk01, (byte) 9),
            new Cart(produk02, (byte) 1),
            new Cart(produk03, (byte) 3),
        };

        int pilihanDiskon = 30;
        Payment paymentSummary = new Payment(carts, pilihanDiskon);
        paymentSummary.summary();
    }
}
