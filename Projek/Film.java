package Projek;

public class Film {
    private String judul;
    private int harga;

    public Film(String judul, int harga) {
        this.judul = judul;
        this.harga = harga;
    }

    public String getJudul() { return judul; }
    public int getHarga() { return harga; }
    public String getKategori() { return "Reguler"; }
    public void setHarga(int harga) { if (harga > 0) this.harga = harga; }
}