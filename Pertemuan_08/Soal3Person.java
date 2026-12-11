package Pertemuan_08;

interface Belajar { String belajar(); }
interface Mengajar { String mengajar(); }

class Person {
    private String nama;
    Person(String nama) { this.nama = nama; }
    String peran() { return "Rakyat Biasa"; }
    void perkenalan() { System.out.println("Saya " + nama + ", " + peran()); }
}
class Student extends Person implements Belajar {
    private String nim;
    Student(String n, String nim) { super(n); this.nim = nim; }
    @Override String peran() { return "mahasiswa NIM " + nim; }
    @Override public String belajar() { return "mengerjakan tugas OOP"; }
}
class Lecturer extends Person implements Mengajar {
    Lecturer(String n) { super(n); }
    @Override String peran() { return "dosen"; }
    @Override public String mengajar() { return "mengajar mata kuliah PBO"; }
}
class AsistenDosen extends Person implements Belajar, Mengajar { // mewarisi dari 3 sumber
    AsistenDosen(String n) { super(n); }
    @Override String peran() { return "asisten dosen"; }
    @Override public String belajar() { return "kuliah S1"; }
    @Override public String mengajar() { return "membantu praktikum"; }
}

public class Soal3Person {
    public static void main(String[] args) {
        System.out.println("=== SOAL 3: PERSON ===");
        Person[] orang = { new Person("Habib Al-Mahdi"), new Student("Ringgo", "20250801144"),
        new Lecturer("Pak Hadi"), new AsistenDosen("Rafi Andiansyah") };
        for (Person p : orang) {
            p.perkenalan();
            if (p instanceof Belajar) System.out.println("  - Belajar : " + ((Belajar) p).belajar());
            if (p instanceof Mengajar) System.out.println("  - Mengajar: " + ((Mengajar) p).mengajar());
        }
    }
}