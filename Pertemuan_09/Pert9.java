package Pertemuan_09;

/**
 * PERTEMUAN 9 - Inheritance Details (Case Study)
 * Studi kasus: Sistem Kepegawaian
 *
 * Konsep yang dibahas:
 * 1. extends          -> pewarisan class
 * 2. super()          -> memanggil constructor parent
 * 3. super.method()   -> memanggil method parent
 * 4. protected        -> atribut bisa diakses oleh subclass
 * 5. Method overriding (@Override)
 * 6. Multilevel inheritance (Pegawai -> Manager -> Direktur)
 * 7. Polymorphism & instanceof
 */

// ===================== PARENT CLASS =====================
class Pegawai {
    protected String nama;
    protected String id;
    protected double gajiPokok;

    public Pegawai(String nama, String id, double gajiPokok) {
        this.nama = nama;
        this.id = id;
        this.gajiPokok = gajiPokok;
    }

    public double hitungGaji() {
        return gajiPokok;
    }

    public String getJabatan() {
        return "Pegawai";
    }

    public void tampilkanInfo() {
        System.out.println("ID      : " + id);
        System.out.println("Nama    : " + nama);
        System.out.println("Jabatan : " + getJabatan());
        System.out.println("Gaji    : Rp" + hitungGaji());
    }
}

// ===================== CHILD CLASS 1 =====================
class Programmer extends Pegawai {
    private String bahasa;
    private int jumlahProyek;

    public Programmer(String nama, String id, double gajiPokok, String bahasa, int jumlahProyek) {
        super(nama, id, gajiPokok);          // memanggil constructor parent
        this.bahasa = bahasa;
        this.jumlahProyek = jumlahProyek;
    }

    @Override
    public double hitungGaji() {
        // gaji pokok + bonus Rp500.000 per proyek
        return super.hitungGaji() + (jumlahProyek * 500000);
    }

    @Override
    public String getJabatan() {
        return "Programmer (" + bahasa + ")";
    }

    // method khusus Programmer
    public void coding() {
        System.out.println(nama + " sedang menulis kode " + bahasa + ".");
    }
}

// ===================== CHILD CLASS 2 =====================
class Manager extends Pegawai {
    protected int jumlahBawahan;

    public Manager(String nama, String id, double gajiPokok, int jumlahBawahan) {
        super(nama, id, gajiPokok);
        this.jumlahBawahan = jumlahBawahan;
    }

    @Override
    public double hitungGaji() {
        // tunjangan Rp1.000.000 per bawahan
        return super.hitungGaji() + (jumlahBawahan * 1000000);
    }

    @Override
    public String getJabatan() {
        return "Manager";
    }

    public void rapat() {
        System.out.println(nama + " memimpin rapat dengan " + jumlahBawahan + " bawahan.");
    }
}

// ===================== CHILD CLASS 3 (MULTILEVEL) =====================
class Direktur extends Manager {
    private double bonusTahunan;

    public Direktur(String nama, String id, double gajiPokok, int jumlahBawahan, double bonusTahunan) {
        super(nama, id, gajiPokok, jumlahBawahan);   // ke constructor Manager
        this.bonusTahunan = bonusTahunan;
    }

    @Override
    public double hitungGaji() {
        // gaji Manager + bonus
        return super.hitungGaji() + bonusTahunan;
    }

    @Override
    public String getJabatan() {
        return "Direktur";
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();                         // pakai method parent
        System.out.println("Bonus   : Rp" + bonusTahunan);
    }
}

// ===================== CHILD CLASS 4 =====================
class Magang extends Pegawai {
    public Magang(String nama, String id) {
        super(nama, id, 1500000);
    }

    @Override
    public String getJabatan() {
        return "Magang";
    }
}

// ===================== MAIN =====================
public class Pert9 {
    public static void main(String[] args) {
        // Polymorphism: array bertipe Pegawai berisi berbagai subclass
        Pegawai[] daftar = {
            new Programmer("Budi", "P001", 8000000, "Java", 3),
            new Manager("Siti", "M001", 12000000, 5),
            new Direktur("Pak Hadi", "D001", 25000000, 10, 50000000),
            new Magang("Rina", "I001")
        };

        System.out.println("===== DAFTAR PEGAWAI =====");
        double totalGaji = 0;
        for (Pegawai p : daftar) {
            p.tampilkanInfo();            // method yang dipanggil sesuai object aslinya
            System.out.println("--------------------------");
            totalGaji += p.hitungGaji();
        }
        System.out.println("Total pengeluaran gaji: Rp" + totalGaji);

        // instanceof + casting untuk memanggil method khusus subclass
        System.out.println("\n===== AKTIVITAS =====");
        for (Pegawai p : daftar) {
            if (p instanceof Programmer) {
                ((Programmer) p).coding();
            } else if (p instanceof Manager) {      // Direktur juga termasuk Manager
                ((Manager) p).rapat();
            } else {
                System.out.println(p.nama + " sedang belajar dan membantu tim.");
            }
        }

        // Pengecekan hierarki
        Direktur d = (Direktur) daftar[2];
        System.out.println("\nDirektur adalah Manager?  " + (d instanceof Manager));
        System.out.println("Direktur adalah Pegawai?  " + (d instanceof Pegawai));
    }
}
