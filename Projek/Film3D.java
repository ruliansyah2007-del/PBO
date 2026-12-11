package Projek;

public class Film3D extends Film {
    private static final int BIAYA_3D = 10000;

    public Film3D(String judul, int harga) { super(judul, harga); }

    @Override
    public int getHarga() { return super.getHarga() + BIAYA_3D; }

    @Override
    public String getKategori() { return "3D"; }
}