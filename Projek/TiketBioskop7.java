package Projek;

import java.util.ArrayList;
import java.util.Scanner;

public class TiketBioskop7 {
    static final int DISKON_MEMBER = 10;
    static final int MAKS_TIKET = 5;
    static DaftarMember daftarMember = new DaftarMember();
    static Scanner input = new Scanner(System.in);

    static int hitungTotal(int harga, int jumlah) { return harga * jumlah; }

    // Rumus diskon cukup ditulis di satu tempat
    static int potonganMember(int total) { return total * DISKON_MEMBER / 100; }

    static int bacaInt(String pesan, int min, int max) {
        while (true) {
            System.out.print(pesan);
            try {
                int n = Integer.parseInt(input.nextLine().trim());
                if (n >= min && n <= max) return n;
                System.out.println("Angka harus di antara " + min + "-" + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka (" + min + "-" + max + ").");
            }
        }
    }

    static String bacaTeks(String pesan) {
        while (true) {
            System.out.print(pesan);
            String s = input.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Input tidak boleh kosong.");
        }
    }

    static void tampilJadwal(Jadwal[] jadwal) {
        System.out.println("\n=========== JADWAL FILM ===========");
        System.out.printf("%-4s %-20s %-12s %-8s %-6s%n", "No", "Film", "Kategori", "Jam", "Sisa");
        for (int i = 0; i < jadwal.length; i++) {
            Film f = jadwal[i].getFilm();
            System.out.printf("%-4d %-20s %-12s %-8s %-6d%n", i + 1, f.getJudul(), f.getKategori(),
                    jadwal[i].getJam(), jadwal[i].jumlahKursiKosong());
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
        String nama = input.nextLine();
        try {
            daftarMember.tambah(nama);
            System.out.println("Berhasil! " + nama.trim() + " sekarang member (diskon " + DISKON_MEMBER + "%).");
        } catch (IllegalArgumentException e) {
            System.out.println("[Gagal] " + e.getMessage());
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
        String nama = bacaTeks("Nama pemesan: ");
        boolean member = daftarMember.isMember(nama);
        System.out.println(member ? "Status: MEMBER (diskon " + DISKON_MEMBER + "%)" : "Status: Non-member");
        tampilJadwal(jadwal);
        Jadwal j = jadwal[bacaInt("Pilih jadwal (1-" + jadwal.length + "): ", 1, jadwal.length) - 1];

        // Mencegah loop tak berujung: jumlah tiket dibatasi sisa kursi
        int sisa = j.jumlahKursiKosong();
        if (sisa == 0) {
            System.out.println("Maaf, jadwal " + j.getJam() + " sudah penuh.");
            return;
        }
        int maks = Math.min(MAKS_TIKET, sisa);
        int jumlah = bacaInt("Jumlah tiket (1-" + maks + "): ", 1, maks);

        ArrayList<String> kursiDipilih = new ArrayList<>();
        for (int i = 1; i <= jumlah; i++) {
            j.tampilkanKursi();
            while (true) {
                System.out.print("Pilih kursi ke-" + i + " (contoh A1): ");
                String kode = input.nextLine().trim().toUpperCase();
                try {
                    j.pesanKursi(kode);           // bisa melempar 2 jenis exception
                    kursiDipilih.add(kode);
                    break;
                } catch (KursiTidakValidException e) {
                    System.out.println("[Error] " + e.getMessage());
                } catch (KursiSudahDipesanException e) {
                    System.out.println("[Error] " + e.getMessage());
                }
            }
        }
        int total = hitungTotal(j.getFilm().getHarga(), jumlah);
        int diskon = member ? potonganMember(total) : 0;
        cetakTiket(nama, member, j, kursiDipilih, total - diskon, diskon);
    }

    // ===== Bagian demo memory management =====
    static int hitungDiskon(int total) {
        System.out.println("    -> masuk hitungDiskon(" + total + ")");
        return potonganMember(total);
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

    // ===== Bagian demo exception handling =====
    static void tampilError(Exception e) {
        System.out.println("  Ditangkap -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
    }

    static void demoException() {
        System.out.println("\n===== DEMO EXCEPTION HANDLING =====");

        System.out.println("\n[1] ArithmeticException + finally");
        try {
            int totalBayar = 100000, jumlahTiket = 0;
            System.out.println("  Harga per tiket = " + totalBayar / jumlahTiket);
        } catch (ArithmeticException e) {
            tampilError(e);
        } finally {
            System.out.println("  finally: blok ini selalu dijalankan, ada error atau tidak");
        }

        System.out.println("\n[2] ArrayIndexOutOfBoundsException");
        try {
            String[] baris = {"A", "B", "C", "D"};
            System.out.println("  Baris ke-5 = " + baris[4]);
        } catch (ArrayIndexOutOfBoundsException e) {
            tampilError(e);
        }

        System.out.println("\n[3] NullPointerException");
        try {
            Film belumDibuat = null;
            System.out.println("  Judul = " + belumDibuat.getJudul());
        } catch (NullPointerException e) {
            System.out.println("  Ditangkap -> NullPointerException: objek Film masih null");
        }

        System.out.println("\n[4] NumberFormatException");
        try {
            int jumlah = Integer.parseInt("lima");
            System.out.println("  Jumlah = " + jumlah);
        } catch (NumberFormatException e) {
            tampilError(e);
        }

        System.out.println("\n[5] throw IllegalArgumentException (dari constructor Film)");
        try {
            new Film("Film Gratis", -1000);
        } catch (IllegalArgumentException e) {
            tampilError(e);
        }

        System.out.println("\n[6] Custom exception + multi-catch");
        Jadwal demo = new Jadwal(new Film("Demo", 30000), "10:00");
        String[] percobaan = {"A1", "A1", "Z9"};
        for (String kode : percobaan) {
            try {
                demo.pesanKursi(kode);
                System.out.println("  Kursi " + kode + " berhasil dipesan");
            } catch (KursiTidakValidException | KursiSudahDipesanException e) {
                tampilError(e);
            }
        }
    }

    public static void main(String[] args) {
        Film[] film = {
            new Film("Agak Laen", 40000),
            new Film3D("Inside Out 2", 50000),
            new Film("Dune: Part Two", 45000)
        };
        Jadwal[] jadwal = {
            new Jadwal(film[0], "13:00"), new Jadwal(film[0], "16:00"),
            new Jadwal(film[1], "14:00"), new Jadwal(film[1], "19:00"),
            new Jadwal(film[2], "15:00"), new Jadwal(film[2], "18:00")
        };
        int menu = -1;
        try {
            do {
                System.out.println("\n===== BIOSKOP =====\n1. Pesan tiket\n2. Lihat film & jadwal\n3. Lihat harga film"
                        + "\n4. Daftar member baru\n5. Lihat daftar member\n6. Demo memory management"
                        + "\n7. Demo exception handling\n0. Keluar");
                menu = bacaInt("Pilih menu: ", 0, 7);
                try {
                    switch (menu) {
                        case 1: pesanTiket(jadwal); break;
                        case 2: lihatJadwal(jadwal); break;
                        case 3: tampilHarga(film); break;
                        case 4: daftarBaruMember(); break;
                        case 5: daftarMember.tampilkan(); break;
                        case 6: demoMemori(); break;
                        case 7: demoException(); break;
                    }
                } catch (Exception e) {
                    // Jaring pengaman: error tak terduga tidak membuat program berhenti
                    System.out.println("Terjadi kesalahan tak terduga: " + e.getMessage());
                }
            } while (menu != 0);
        } finally {
            input.close();
            System.out.println("Terima kasih.");
        }
    }
}
