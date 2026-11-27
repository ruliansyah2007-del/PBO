package Projek;

import java.util.ArrayList;
import java.util.Scanner;

public class TiketBioskop7 {
    static final int DISKON_MEMBER = 10;
    static ArrayList<String> daftarMember = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    static int hitungTotal(int harga, int jumlah) { return harga * jumlah; }

    static boolean isMember(String nama) {
        for (String m : daftarMember) if (m.equalsIgnoreCase(nama)) return true;
        return false;
    }

    static int bacaInt(String pesan, int min, int max) {
        while (true) {
            System.out.print(pesan);
            try {
                int n = Integer.parseInt(input.nextLine().trim());
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException e) { }
            System.out.println("Input tidak valid, masukkan angka " + min + "-" + max + ".");
        }
    }

    static void tampilJadwal(Jadwal[] jadwal) {
        System.out.println("\n=========== JADWAL FILM ===========");
        System.out.printf("%-4s %-20s %-12s %-8s%n", "No", "Film", "Kategori", "Jam");
        for (int i = 0; i < jadwal.length; i++) {
            Film f = jadwal[i].getFilm();
            System.out.printf("%-4d %-20s %-12s %-8s%n", i + 1, f.getJudul(), f.getKategori(), jadwal[i].getJam());
        }
    }

    static void lihatJadwal(Jadwal[] jadwal) {
        tampilJadwal(jadwal);
        int pilih;
        while ((pilih = bacaInt("Lihat kursi jadwal no (0 = kembali): ", 0, jadwal.length)) != 0) {
            jadwal[pilih - 1].tampilkanKursi();
            System.out.println("[X] = sudah dipesan");
        }
    }

    static void tampilHarga(Film[] film) {
        System.out.println("\n======== HARGA TIKET FILM ========");
        System.out.printf("%-4s %-20s %-12s %-10s%n", "No", "Film", "Kategori", "Harga");
        for (int i = 0; i < film.length; i++)
            System.out.printf("%-4d %-20s %-12s Rp%-8d%n", i + 1, film[i].getJudul(), film[i].getKategori(), film[i].getHarga());
    }

    static void daftarBaruMember() {
        System.out.print("Nama member baru: ");
        String nama = input.nextLine().trim();
        if (nama.isEmpty()) System.out.println("Nama tidak boleh kosong.");
        else if (isMember(nama)) System.out.println(nama + " sudah terdaftar sebagai member.");
        else {
            daftarMember.add(nama);
            System.out.println("Berhasil! " + nama + " sekarang member (diskon " + DISKON_MEMBER + "%).");
        }
    }

    static void cetakTiket(String nama, boolean member, Jadwal j, ArrayList<String> kursi, int total, int diskon) {
        System.out.println("\n========== TIKET BIOSKOP ==========");
        System.out.println("Nama    : " + nama + (member ? " (MEMBER)" : ""));
        System.out.println("Film    : " + j.getFilm().getJudul() + " [" + j.getFilm().getKategori() + "]");
        System.out.println("Jadwal  : " + j.getJam() + "\nKursi   : " + String.join(", ", kursi));
        if (member) System.out.println("Diskon  : " + DISKON_MEMBER + "% (-Rp" + diskon + ")");
        System.out.println("Total   : Rp" + total + "\n===================================");
    }

    static void pesanTiket(Jadwal[] jadwal) {
        System.out.print("Nama pemesan: ");
        String nama = input.nextLine().trim();
        boolean member = isMember(nama);
        System.out.println(member ? "Status: MEMBER (diskon " + DISKON_MEMBER + "%)" : "Status: Non-member");
        tampilJadwal(jadwal);
        Jadwal j = jadwal[bacaInt("Pilih jadwal (1-" + jadwal.length + "): ", 1, jadwal.length) - 1];
        int jumlah = bacaInt("Jumlah tiket (1-5): ", 1, 5);
        ArrayList<String> kursiDipilih = new ArrayList<>();
        for (int i = 1; i <= jumlah; i++) {
            j.tampilkanKursi();
            while (true) {
                System.out.print("Pilih kursi ke-" + i + " (contoh A1): ");
                String kode = input.nextLine().trim().toUpperCase();
                if (!j.kursiValid(kode)) System.out.println("Kursi tidak ada. Gunakan baris A-D dan nomor 1-5.");
                else if (j.kursiTerisi(kode)) System.out.println("Kursi " + kode + " sudah dipesan, pilih kursi lain.");
                else { j.pesanKursi(kode); kursiDipilih.add(kode); break; }
            }
        }
        int total = hitungTotal(j.getFilm().getHarga(), jumlah);
        int diskon = member ? total * DISKON_MEMBER / 100 : 0;
        cetakTiket(nama, member, j, kursiDipilih, total - diskon, diskon);
    }

    static int hitungDiskon(int total) {
        System.out.println("    -> masuk hitungDiskon(" + total + ")");
        return total * DISKON_MEMBER / 100;
    }

    static int hitungAkhir(int harga, int jumlah) {
        System.out.println("  -> masuk hitungAkhir(" + harga + ", " + jumlah + ")");
        int total = hitungTotal(harga, jumlah);
        int akhir = total - hitungDiskon(total);
        System.out.println("  <- keluar hitungAkhir, return " + akhir);
        return akhir;
    }

    static void naikkanHarga(int harga) { harga += 5000; }
    static void naikkanHargaFilm(Film f) { f.setHarga(f.getHarga() + 5000); }

    static void demoMemori() {
        System.out.println("\n[a] Calling sequence: main -> demoMemori -> hitungAkhir -> hitungDiskon");
        System.out.println("  Hasil = " + hitungAkhir(50000, 2));
        int harga = 40000;
        naikkanHarga(harga);
        System.out.println("\n[b] Simple variable : harga tetap " + harga + " (pass by value)");
        Film film = new Film("Agak Laen", 40000);
        naikkanHargaFilm(film);
        System.out.println("[c] Reference var   : harga film jadi " + film.getHarga() + " (objek di heap berubah)");
    }

    public static void main(String[] args) {
        Film[] film = {
            new Film("Agak Laen", 40000),
            new Film3D("Inside Out 2", 50000),
            new FilmPremiere("Dune: Part Two", 45000)
        };
        Jadwal[] jadwal = {
            new Jadwal(film[0], "13:00"), new Jadwal(film[0], "16:00"),
            new Jadwal(film[1], "14:00"), new Jadwal(film[1], "19:00"),
            new Jadwal(film[2], "15:00"), new Jadwal(film[2], "18:00")
        };
        int menu;
        do {
            System.out.println("\n===== BIOSKOP =====\n1. Pesan tiket\n2. Lihat film & jadwal\n3. Lihat harga film\n4. Daftar member\n5. Demo memory management\n0. Keluar");
            menu = bacaInt("Pilih menu: ", 0, 5);
            switch (menu) {
                case 1: pesanTiket(jadwal); break;
                case 2: lihatJadwal(jadwal); break;
                case 3: tampilHarga(film); break;
                case 4: daftarBaruMember(); break;
                case 5: demoMemori(); break;
            }
        } while (menu != 0);
        System.out.println("Terima kasih.");
    }
}