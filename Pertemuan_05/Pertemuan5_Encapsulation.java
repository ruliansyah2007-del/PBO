package Pertemuan_05;

/**
 * PERTEMUAN 5 - Encapsulation (Concept)
 * Konsep: private attribute, getter, setter, validasi data
 */
class Siswa {
    // private: tidak bisa diakses langsung dari luar class
    private String nama;
    private int umur;
    private double nilai;

    public Siswa(String nama, int umur, double nilai) {
        setNama(nama);
        setUmur(umur);
        setNilai(nilai);
    }

    // Getter
    public String getNama() { return nama; }
    public int getUmur()    { return umur; }
    public double getNilai(){ return nilai; }

    // Setter dengan validasi
    public void setNama(String nama) {
        if (nama == null || nama.isBlank()) {
            System.out.println("Nama tidak boleh kosong!");
        } else {
            this.nama = nama;
        }
    }

    public void setUmur(int umur) {
        if (umur < 0 || umur > 100) {
            System.out.println("Umur tidak valid: " + umur);
        } else {
            this.umur = umur;
        }
    }

    public void setNilai(double nilai) {
        if (nilai < 0 || nilai > 100) {
            System.out.println("Nilai harus 0 - 100, diterima: " + nilai);
        } else {
            this.nilai = nilai;
        }
    }

    public void tampilkan() {
        System.out.println("Nama: " + nama + " | Umur: " + umur + " | Nilai: " + nilai);
    }
}

public class Pertemuan5_Encapsulation {
    public static void main(String[] args) {
        Siswa s = new Siswa("Andi", 20, 85);
        s.tampilkan();

        // s.nilai = 500;   // ERROR: nilai bersifat private

        s.setNilai(500);    // ditolak oleh validasi
        s.setUmur(-5);      // ditolak oleh validasi
        s.setNilai(90);     // valid
        s.tampilkan();

        System.out.println("Nilai via getter: " + s.getNilai());
    }
}
