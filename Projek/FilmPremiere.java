package Projek;

public class FilmPremiere extends Film3D {
    public FilmPremiere(String judul, int harga) { super(judul, harga); }

    @Override
    public int getHarga() { return super.getHarga() + 10000; }

    @Override
    public String getKategori() { return "Premiere 3D"; }
}