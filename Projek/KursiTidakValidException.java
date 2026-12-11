package Projek;

// Custom checked exception: dilempar saat kode kursi tidak ada di denah
public class KursiTidakValidException extends Exception {
    public KursiTidakValidException(String pesan) { super(pesan); }
}
