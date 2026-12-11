package Pertemuan_01;

/**
 * PERTEMUAN 1 - Introduction to Object Oriented Programming
 * Konsep: Class, Object, Attribute, Method, Constructor
 */
class Mahasiswa {
    // Attribute (state)
    String nama;
    String nim;
    String prodi;

    // Constructor
    Mahasiswa(String nama, String nim, String prodi) {
        this.nama = nama;
        this.nim = nim;
        this.prodi = prodi;
    }

    // Method (behavior)
    void perkenalan() {
        System.out.println("Halo, nama saya " + nama + " (" + nim + "), prodi " + prodi + ".");
    }

    void belajar(String mataKuliah) {
        System.out.println(nama + " sedang belajar " + mataKuliah + ".");
    }
}

class Mobil {
    String merk;
    String warna;
    int kecepatan;

    Mobil(String merk, String warna) {
        this.merk = merk;
        this.warna = warna;
        this.kecepatan = 0;
    }

    void gas(int tambahan) {
        kecepatan += tambahan;
        System.out.println(merk + " melaju dengan kecepatan " + kecepatan + " km/jam");
    }

    void rem() {
        kecepatan = 0;
        System.out.println(merk + " berhenti.");
    }
}

public class Pertemuan1_PengenalanOOP {
    public static void main(String[] args) {
        // Membuat object dari class (instansiasi)
        Mahasiswa m1 = new Mahasiswa("Budi", "20260001", "Teknik Informatika");
        Mahasiswa m2 = new Mahasiswa("Siti", "20260002", "Sistem Informasi");

        m1.perkenalan();
        m1.belajar("Object Oriented Programming");
        m2.perkenalan();
        m2.belajar("Basis Data");

        System.out.println();

        Mobil mobil = new Mobil("Toyota", "Merah");
        mobil.gas(40);
        mobil.gas(20);
        mobil.rem();
    }
}
