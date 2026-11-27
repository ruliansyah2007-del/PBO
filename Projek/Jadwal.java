package Projek;

public class Jadwal {
    static final int BARIS = 4, KOLOM = 5;
    private Film film;
    private String jam;
    private boolean[][] terisi = new boolean[BARIS][KOLOM];

    public Jadwal(Film film, String jam) { this.film = film; this.jam = jam; }

    public Film getFilm() { return film; }
    public String getJam() { return jam; }
    public boolean kursiValid(String k) { return k.matches("[A-D][1-5]"); }
    public boolean kursiTerisi(String k) { return terisi[k.charAt(0) - 'A'][k.charAt(1) - '1']; }
    public void pesanKursi(String k) { terisi[k.charAt(0) - 'A'][k.charAt(1) - '1'] = true; }

    public void tampilkanKursi() {
        System.out.print("\n        [ LAYAR ]\n   ");
        for (int k = 1; k <= KOLOM; k++) System.out.printf("%-5d", k);
        System.out.println();
        for (int b = 0; b < BARIS; b++) {
            System.out.print((char) ('A' + b) + "  ");
            for (int k = 0; k < KOLOM; k++) System.out.print(terisi[b][k] ? "[X]  " : "[ ]  ");
            System.out.println();
        }
    }
}