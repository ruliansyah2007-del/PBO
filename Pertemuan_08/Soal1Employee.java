package Pertemuan_08;

class Employee {
    private String nama;
    private int gaji;
    Employee(String nama, int gaji) { this.nama = nama; this.gaji = gaji; }
    String jabatan() { return "Karyawan"; }
    int hitungGaji() { return gaji; }
    void tampil() { System.out.println(nama + " - " + jabatan() + " - Rp" + hitungGaji()); }
}
class CEO extends Employee {
    CEO(String n, int g) { super(n, g); }
    @Override String jabatan() { return "CEO"; }
    @Override int hitungGaji() { return super.hitungGaji() + 5000000; } // + tunjangan
}
class Manager extends Employee {
    Manager(String n, int g) { super(n, g); }
    @Override String jabatan() { return "Manager"; }
    @Override int hitungGaji() { return super.hitungGaji() + 2000000; } // + bonus
}
class Engineer extends Employee { // class turunan tambahan
    Engineer(String n, int g) { super(n, g); }
    @Override String jabatan() { return "Engineer"; }
    @Override int hitungGaji() { return super.hitungGaji() + 1000000; } // + bonus proyek
}

public class Soal1Employee {
    public static void main(String[] args) {
        System.out.println("=== SOAL 1: EMPLOYEE ===");
        Employee[] pegawai = { new CEO("Ruliansyah", 20000000), new Manager("Rafi Andiansyah", 15000000),
        new Engineer("Erlang Syaputra Ginting", 8000000) };
        for (Employee e : pegawai) e.tampil();
    }
}