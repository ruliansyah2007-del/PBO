package Pertemuan_03;

import java.util.Scanner;

public class TiketBioskop3 {
 public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int menu;

        do {
            System.out.println("\n=== PEMESANAN TIKET BIOSKOP ===");
            System.out.println("1. Pesan tiket");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            menu = input.nextInt();
            input.nextLine();

            if (menu == 1) {
                System.out.print("Nama pemesan: ");
                String nama = input.nextLine();

                System.out.println("1. Agak Laen (Rp40.000)");
                System.out.println("2. Pengabdi Setan 2 (Rp45.000)");
                System.out.println("3. Inside Out 2 (Rp50.000)");
                System.out.print("Pilih film: ");
                int pilih = input.nextInt();

                String film;
                int harga;
                switch (pilih) {
                    case 1:
                        film = "Agak Laen";
                        harga = 40000;
                        break;
                    case 2:
                        film = "Pengabdi Setan 2";
                        harga = 45000;
                        break;
                    case 3:
                        film = "Inside Out 2";
                        harga = 50000;
                        break;
                    default:
                        film = "";
                        harga = 0;
                }

                if (harga == 0) {
                    input.nextLine();
                    System.out.println("Film tidak valid.");
                    continue;
                }

                System.out.print("Jumlah tiket (1-5): ");
                int jumlah = input.nextInt();
                while (jumlah < 1 || jumlah > 5) {
                    System.out.print("Jumlah harus 1-5: ");
                    jumlah = input.nextInt();
                }
                input.nextLine();

                String kursi = "";
                for (int i = 1; i <= jumlah; i++) {
                    System.out.print("Kursi tiket ke-" + i + ": ");
                    kursi += input.nextLine() + " ";
                }

                System.out.print("Member? (y/n): ");
                String member = input.nextLine();

                int total = harga * jumlah;
                int diskon = 0;
                if (member.equalsIgnoreCase("y")) {
                    diskon = total / 10;
                } else if (jumlah >= 4) {
                    diskon = total / 20;
                }

                System.out.println("\n=========== TIKET ===========");
                System.out.println("Nama   : " + nama);
                System.out.println("Film   : " + film);
                System.out.println("Kursi  : " + kursi);
                System.out.println("Total  : Rp" + total);
                System.out.println("Diskon : Rp" + diskon);
                System.out.println("Bayar  : Rp" + (total - diskon));
            } else if (menu != 0) {
                System.out.println("Menu tidak valid.");
            }
        } while (menu != 0);

        System.out.println("Terima kasih.");
        input.close();
    }
}