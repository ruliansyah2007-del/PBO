package Pertemuan_010;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlah;
        do {
            System.out.print("Jumlah hewan (minimal 2): ");
            jumlah = Integer.parseInt(input.nextLine());
            if (jumlah < 2) {
                System.out.println("Jumlah minimal 2.");
            }
        } while (jumlah < 2);

        Hewan[] daftarHewan = new Hewan[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\n=== Hewan ke-" + (i + 1) + " ===");
            System.out.println("1. Herbivora");
            System.out.println("2. Karnivora");
            System.out.println("3. Omnivora");

            int pilihan;
            do {
                System.out.print("Pilih golongan: ");
                pilihan = Integer.parseInt(input.nextLine());
                if (pilihan < 1 || pilihan > 3) {
                    System.out.println("Pilihan tidak valid.");
                }
            } while (pilihan < 1 || pilihan > 3);

            System.out.print("Nama     : ");
            String nama = input.nextLine();
            System.out.print("Umur     : ");
            int umur = Integer.parseInt(input.nextLine());
            System.out.print("Jenis    : ");
            String jenis = input.nextLine();
            System.out.print("Habitat  : ");
            String habitat = input.nextLine();
            System.out.print("Keunikan : ");
            String keunikan = input.nextLine();

            switch (pilihan) {
                case 1:
                    daftarHewan[i] = new Herbivora(nama, umur, jenis, habitat, keunikan);
                    break;
                case 2:
                    daftarHewan[i] = new Karnivora(nama, umur, jenis, habitat, keunikan);
                    break;
                default:
                    daftarHewan[i] = new Omnivora(nama, umur, jenis, habitat, keunikan);
                    break;
            }
        }

        System.out.println("\n=== DAFTAR HEWAN ===");
        for (Hewan h : daftarHewan) {
            h.info();
            h.makan();
            System.out.println("--------------------------------------------------");
        }

        input.close();
    }
}