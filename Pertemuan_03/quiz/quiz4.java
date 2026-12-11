package Pertemuan_03.quiz;

import java.util.Scanner;

public class quiz4 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan kode hari (0-6): ");
        int kode = input.nextInt();

        switch (kode) {
            case 0: System.out.println("Minggu"); break;
            case 1: System.out.println("Senin"); break;
            case 2: System.out.println("Selasa"); break;
            case 3: System.out.println("Rabu"); break;
            case 4: System.out.println("Kamis"); break;
            case 5: System.out.println("Jumat"); break;
            case 6: System.out.println("Sabtu"); break;
            default: System.out.println("Kode tidak valid");
        }

        input.close();
    }
}