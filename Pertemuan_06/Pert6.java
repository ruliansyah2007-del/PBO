package Pertemuan_06;

/**
 * PERTEMUAN 6 - Implementation Encapsulation in Case Study
 * Studi kasus: Sistem Rekening Bank
 */
import java.util.ArrayList;

class RekeningBank {
    private final String nomorRekening;
    private String pemilik;
    private double saldo;
    private String pin;
    private final ArrayList<String> riwayat = new ArrayList<>();

    public RekeningBank(String nomorRekening, String pemilik, double saldoAwal, String pin) {
        this.nomorRekening = nomorRekening;
        this.pemilik = pemilik;
        this.pin = pin;
        if (saldoAwal >= 0) {
            this.saldo = saldoAwal;
        }
        riwayat.add("Rekening dibuka dengan saldo Rp" + this.saldo);
    }

    // Getter (tidak ada setter untuk saldo -> hanya diubah lewat setor/tarik)
    public String getNomorRekening() { return nomorRekening; }
    public String getPemilik()       { return pemilik; }
    public double getSaldo()         { return saldo; }

    public void setor(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah setoran harus lebih dari 0.");
            return;
        }
        saldo += jumlah;
        riwayat.add("Setor    : +Rp" + jumlah);
        System.out.println("Setoran berhasil. Saldo: Rp" + saldo);
    }

    public void tarik(double jumlah, String pinInput) {
        if (!pin.equals(pinInput)) {
            System.out.println("PIN salah! Transaksi dibatalkan.");
        } else if (jumlah <= 0) {
            System.out.println("Jumlah penarikan tidak valid.");
        } else if (jumlah > saldo) {
            System.out.println("Saldo tidak cukup. Saldo: Rp" + saldo);
        } else {
            saldo -= jumlah;
            riwayat.add("Tarik    : -Rp" + jumlah);
            System.out.println("Penarikan berhasil. Saldo: Rp" + saldo);
        }
    }

    public void ubahPin(String pinLama, String pinBaru) {
        if (pin.equals(pinLama) && pinBaru.length() == 6) {
            pin = pinBaru;
            System.out.println("PIN berhasil diubah.");
        } else {
            System.out.println("Gagal mengubah PIN.");
        }
    }

    public void cetakRiwayat() {
        System.out.println("--- Riwayat " + nomorRekening + " (" + pemilik + ") ---");
        for (String r : riwayat) {
            System.out.println(r);
        }
    }
}

public class Pert6 {
    public static void main(String[] args) {
        RekeningBank rek = new RekeningBank("1234567890", "Budi Santoso", 500000, "123456");

        rek.setor(250000);
        rek.setor(-100);                 // ditolak
        rek.tarik(100000, "000000");     // PIN salah
        rek.tarik(100000, "123456");     // berhasil
        rek.tarik(5000000, "123456");    // saldo tidak cukup
        rek.ubahPin("123456", "654321");

        // rek.saldo = 999999999;        // ERROR: saldo private

        System.out.println();
        rek.cetakRiwayat();
        System.out.println("Saldo akhir: Rp" + rek.getSaldo());
    }
}
