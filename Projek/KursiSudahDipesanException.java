package Projek;

// Custom checked exception: dilempar saat kursi yang dipilih sudah terisi
public class KursiSudahDipesanException extends Exception {
    public KursiSudahDipesanException(String pesan) { super(pesan); }
}

