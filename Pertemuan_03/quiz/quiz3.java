package Pertemuan_03.quiz;

import java.util.Scanner;

public class quiz3 {

public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan total belanja: Rp ");
        double totalBelanja = input.nextDouble();

        double diskon;
        if (totalBelanja >= 500000) {
            diskon = 15;
        } else if (totalBelanja >= 300000) {
            diskon = 10;
        } else if (totalBelanja >= 100000) {
            diskon = 5;
        } else {
            diskon = 0;
        }

        double potongan = totalBelanja * diskon / 100;
        double totalBayar = totalBelanja - potongan;

        System.out.println("Diskon        : " + diskon + "%");
        System.out.println("Potongan      : Rp " + potongan);
        System.out.println("Total bayar   : Rp " + totalBayar);

        input.close();
    }
}