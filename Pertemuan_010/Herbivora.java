package Pertemuan_010;

public class Herbivora extends Hewan {

    public Herbivora(String nama, int umur, String jenis, String habitat, String keunikan) {
        super(nama, umur, jenis, habitat, keunikan);
    }

    @Override
    public String getGolongan() {
        return "Herbivora";
    }

    @Override
    public void makan() {
        System.out.println("-> " + nama + " memakan tumbuhan (rumput, daun, buah).");
    }
}