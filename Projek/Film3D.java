package Projek;

public class Film3D extends Film {
    public Film3D(String judul, int harga) { super(judul, harga); }

    @Override
    public int getHarga() { return super.getHarga() + 10000; }

    @Override
    public String getKategori() { return "3D"; }
}