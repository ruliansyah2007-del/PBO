package Pertemuan_010;

public abstract class Hewan {
    protected String nama;
    protected int umur;
    protected String jenis;
    protected String habitat;
    protected String keunikan;

    public Hewan(String nama, int umur, String jenis, String habitat, String keunikan) {
        this.nama = nama;
        this.umur = umur;
        this.jenis = jenis;
        this.habitat = habitat;
        this.keunikan = keunikan;
    }

    public abstract String getGolongan();

    public abstract void makan();

    public void makan(String makanan) {
        System.out.println("-> " + nama + " makan " + makanan + ".");
    }

    public void info() {
    System.out.println("=== " + nama + " (" + getGolongan() + ") ===");
    System.out.println("Umur     : " + umur + " tahun");
    System.out.println("Jenis    : " + jenis);
    System.out.println("Habitat  : " + habitat);
    System.out.println("Keunikan : " + keunikan);
}
    }
