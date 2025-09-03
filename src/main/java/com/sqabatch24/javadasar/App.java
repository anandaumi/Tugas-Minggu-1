package com.sqabatch24.javadasar;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ){
        //membuat variable dengan tipe data bilangan bulat (int)
        int umur;
        //mengisi nilai ke variable
        umur = 24;//int literal (nilai murni/asli) jika ada math operation maka jadi expression
        int y = 3;
        int x = umur - y;//int literal nya umur & y, expressionnya 

        //membuat variable lalu mengisi nilai di awal
        String nama = "Ananda Melati";//String literal (nilai murni/asli) jika ada math operation maka jadi expression

        //mencetak "isi" variable
        System.out.println("nama: " + nama + " umur: " + umur + " tahun");

    }
}
