# Jawaban Latihan Pertemuan 11: Exception Handling

**Nama:** Ruliansyah<br>
**NIM:** 20250801172<br>
**Kelas:** CR002

---

## Soal 1 — Tebak Output (`try`, `catch`, `finally`)

```java
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
```

### Output

```
A
C
D
E
```

### Apakah "B" tercetak?

**Tidak.** Array `angka` hanya memiliki indeks 0 sampai 2, sehingga `angka[3]` melempar `ArrayIndexOutOfBoundsException`. Ketika exception terjadi, sisa baris di dalam blok `try` (termasuk `System.out.println("B")`) dilewati dan eksekusi langsung pindah ke blok `catch` yang mencetak "C". Blok `finally` selalu dijalankan, sehingga "D" tercetak. Karena exception sudah ditangani, program berjalan normal kembali dan mencetak "E".

---

## Soal 2 — Identifikasi Jenis Exception

| No | Kode | Exception |
|----|------|-----------|
| 1 | `int hasil = 15 / 0;` | `ArithmeticException` |
| 2 | `String nama = null; System.out.println(nama.length());` | `NullPointerException` |
| 3 | `int nilai = Integer.parseInt("sepuluh");` | `NumberFormatException` |
| 4 | `int[] data = {1, 2}; System.out.println(data[5]);` | `ArrayIndexOutOfBoundsException` |

**Penjelasan singkat:**

1. Pembagian bilangan bulat dengan nol tidak diperbolehkan.
2. Memanggil method pada variabel yang bernilai `null`.
3. Teks `"sepuluh"` tidak bisa dikonversi menjadi angka.
4. Indeks 5 berada di luar batas array yang hanya berukuran 2.

---

## Soal 3 — Cari dan Perbaiki Bug (Debugging)

### Kesalahan 1: Urutan blok `catch` salah

`catch (Exception e)` ditulis sebelum `catch (InputMismatchException e)`. Karena `InputMismatchException` adalah turunan (subclass) dari `Exception`, blok catch kedua tidak akan pernah tercapai. Java menganggap hal ini sebagai **compile error** (*exception has already been caught*). Catch yang lebih spesifik harus ditulis lebih dulu, baru catch yang lebih umum.

### Kesalahan 2: Terjadi infinite loop

Ketika user memasukkan huruf, `sc.nextInt()` gagal, tetapi input yang salah tersebut **tetap tertinggal di buffer Scanner**. Pada perulangan berikutnya, `nextInt()` membaca input yang sama lagi dan gagal terus-menerus, sehingga pesan error tercetak tanpa henti. Solusinya adalah membuang input yang salah dengan `sc.nextLine()` di dalam blok catch.

### Kode Perbaikan

```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine(); // buang input yang salah dari buffer
            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
                sc.nextLine();
            }
        }
        sc.close();
    }
}
```

---

## Soal 4 — Penggunaan `throw` dan `throws`

```java
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000); // uji kasus gagal
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

### Output

```
Error: Saldo tidak mencukupi
```

### Perbedaan `throw` dan `throws`

- **`throw`** digunakan **di dalam** method untuk benar-benar melempar sebuah objek exception.
- **`throws`** ditulis **pada deklarasi** method untuk memberi tahu bahwa method tersebut dapat melempar exception, sehingga pemanggilnya wajib menangani exception tersebut (misalnya dengan `try-catch`).

---

## Soal 5 — Praktik Ngoding (Multi-catch + Loop + `finally`)

```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan a: ");
                int a = sc.nextInt();
                System.out.print("Masukkan b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil " + a + " / " + b + " = " + hasil);
                break; // keluar dari loop jika pembagian berhasil
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa bilangan bulat!");
                sc.nextLine(); // buang input yang salah
            } catch (ArithmeticException e) {
                System.out.println("b tidak boleh bernilai 0!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

### Contoh Output

```
Masukkan a: sepuluh
Input harus berupa bilangan bulat!
--- Proses pengecekan selesai ---
Masukkan a: 10
Masukkan b: 0
b tidak boleh bernilai 0!
--- Proses pengecekan selesai ---
Masukkan a: 10
Masukkan b: 2
Hasil 10 / 2 = 5
--- Proses pengecekan selesai ---
```

### Penjelasan

- `InputMismatchException` menangani input yang bukan angka, dan `sc.nextLine()` membersihkan buffer agar tidak terjadi infinite loop.
- `ArithmeticException` menangani pembagian dengan nol.
- `while (true)` membuat user diminta mengulang input sampai pembagian berhasil, lalu `break` menghentikan loop.
- Blok `finally` selalu dijalankan di setiap percobaan, bahkan saat `break` dipanggil, sehingga pesan `--- Proses pengecekan selesai ---` selalu tercetak.
