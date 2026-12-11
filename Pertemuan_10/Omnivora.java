package Pertemuan_010;

public class Omnivora extends Hewan {

    public Omnivora(String nama, int umur, String jenis, String habitat, String keunikan) {
        super(nama, umur, jenis, habitat, keunikan);
    }

    @Override
    public String getGolongan() {
        return "Omnivora";
    }

    @Override
    public void makan() {
        System.out.println("-> " + nama + " memakan tumbuhan sekaligus daging.");
    }
}