package com.sqabatch24.javadasar;

/**
 * Hello world!
 *
 */
public class App {// tipe data class (class) tipe data yang akan digunakna untuk tipe data custom
    public static void main( String[] args ){
        byte umur = 24;
        short data = 32000;
        int dataInt = 2_000_000;
        long dataLong = 1_000_000_000;
        float dataFloat = 3.14f; //-3.4 x 10^38
        double dataDouble = 3.14;
//--------------- yang diatas namanya tipe data primitif ------------------
        char a = '@';
        System.out.println(a);

        String message = "Ayam\ndulu,\ttelur \bdulu?"; // escape karakter (\n,\t,\b)
        System.out.println(message);

        Mobile mobil = new Mobile();// mobil = objek
        mobil.harga = 1000000;
        mobil.merek = "rc";
    }
}
