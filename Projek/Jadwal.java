package Projek;

public class Jadwal {
    static final int BARIS = 4, KOLOM = 5;
    private Film film;
    private String jam;
    private boolean[][] terisi = new boolean[BARIS][KOLOM];

    public Jadwal(Film film, String jam) { this.film = film; this.jam = jam; }

    public Film getFilm() { return film; }
    public String getJam() { return jam; }

    // Konversi kode kursi (misal "B3") ke indeks array, dipakai di satu tempat saja
    private int indeksBaris(String k) { return Character.toUpperCase(k.charAt(0)) - 'A'; }
    private int indeksKolom(String k) { return k.charAt(1) - '1'; }

    public boolean kursiValid(String k) {
        if (k == null || k.length() != 2) return false;
        int b = indeksBaris(k), c = indeksKolom(k);
        return b >= 0 && b < BARIS && c >= 0 && c < KOLOM;
    }

    public boolean kursiTerisi(String k) {
        return kursiValid(k) && terisi[indeksBaris(k)][indeksKolom(k)];
    }

    // Melempar exception jika kursi tidak valid atau sudah terisi (throws = wajib ditangani pemanggil)
    public void pesanKursi(String k) throws KursiTidakValidException, KursiSudahDipesanException {
        if (!kursiValid(k))
            throw new KursiTidakValidException("Kursi " + k + " tidak ada. Gunakan " + keteranganKursi() + ".");
        if (kursiTerisi(k))
            throw new KursiSudahDipesanException("Kursi " + k.toUpperCase() + " sudah dipesan, pilih kursi lain.");
        terisi[indeksBaris(k)][indeksKolom(k)] = true;
    }

    public int jumlahKursiKosong() {
        int n = 0;
        for (boolean[] baris : terisi)
            for (boolean k : baris) if (!k) n++;
        return n;
    }

    public static String keteranganKursi() {
        return "baris A-" + (char) ('A' + BARIS - 1) + " dan nomor 1-" + KOLOM;
    }

    public void tampilkanKursi() {
        System.out.print("\n        [ LAYAR ]\n    ");
        for (int k = 1; k <= KOLOM; k++) System.out.printf("%-5d", k);
        System.out.println();
        for (int b = 0; b < BARIS; b++) {
            System.out.print((char) ('A' + b) + "  ");
            for (int k = 0; k < KOLOM; k++) System.out.print(terisi[b][k] ? "[X]  " : "[ ]  ");
            System.out.println();
        }
    }
}
