# Jawaban Latihan Exception Handling Java

Dokumentasi ini berisi penyelesaian dan penjelasan dari 5 soal latihan mengenai konsep *Exception Handling* dalam bahasa pemrograman Java.

---

## Soal 1: Tebak Output (try, catch, finally)

## Kode Program Java
```java
public class Soall
{
    public static void main(String[] args) 
    {
        int[] angka = {10, 20, 30};
        try 
        {
            System.out.println("A"); 
            System.out.println(angka[3]);
            System.out.println("B"); 
        } 
        catch (ArrayIndexOutOfBoundsException e) 
        { 
            System.out.println("C"); 
        } 
        finally 
        { 
            System.out.println("D"); 
        } 
        System.out.println("E");
    }
}
```

### Output Program
```text
A
C
D
E
```

### Status Baris B
**Tidak ikut tercetak.**

### Alasan
* Array `angka` dideklarasikan dengan panjang 3 elemen (`{10, 20, 30}`), sehingga indeks yang valid hanyalah `0`, `1`, dan `2`.
* Perintah `System.out.println("A");` dijalankan dan langsung mencetak `A`.
* Perintah `System.out.println(angka[3]);` mencoba mengakses indeks ke-3 yang berada di luar batas array, sehingga memicu terjadinya *exception* bertipe `ArrayIndexOutOfBoundsException`.
* Karena terjadi *error* pada baris tersebut, eksekusi di dalam blok `try` langsung dihentikan dan program melompat ke blok `catch`. Akibatnya, baris `System.out.println("B");` di bawahnya dilewati dan tidak ikut tercetak.

---

## Soal 2: Identifikasi Jenis Exception

| Potongan Kode | Jenis Exception | Penjelasan |
| :--- | :--- | :--- |
| `int hasil = 15 / 0;` | `ArithmeticException` | Terjadi karena operasi pembagian bilangan bulat (*integer*) dengan angka nol (`0`) tidak terdefinisi dalam matematika maupun Java. |
| `String nama = null;`<br>`System.out.println(nama.length());` | `NullPointerException` | Terjadi karena program mencoba memanggil metode `.length()` pada variabel referensi (`nama`) yang bernilai `null` (tidak merujuk ke objek mana pun di memori). |
| `int nilai = Integer.parseInt("sepuluh");` | `NumberFormatException` | Terjadi karena metode `Integer.parseInt()` gagal mengonversi string `"sepuluh"` menjadi tipe data numerik (`int`), sebab isinya berupa huruf, bukan format angka yang valid seperti `"10"`. |
| `int[] data = {1, 2};`<br>`System.out.println(data[5]);` | `ArrayIndexOutOfBoundsException` | Terjadi karena program mencoba mengakses indeks array ke-5, padahal panjang array `data` hanya 2 elemen (indeks yang valid hanyalah `0` dan `1`). |

---

## Soal 3: Cari dan Perbaiki Bug (Debugging)

## Kode Program Java
```java
Scanner sc new Scanner(System.in);
while (true) 
{
    try 
    {
        System.out.print("Masukkan umur: ");
        int umur sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } 
    catch (Exception e) 
    {
        System.out.println("Terjadi error lain.");
    } 
    catch (InputMismatchException e) 
    { 
        System.out.println("Harus berupa angka!");
    }
}
```

### 1. Urutan Blok `catch` Terbalik (Error Kompilasi)
* **Penyebab:** Blok `catch (Exception e)` diletakkan sebelum `catch (InputMismatchException e)`. Di Java, `Exception` adalah induk (*superclass*) dari `InputMismatchException`. Jika `Exception` diletakkan lebih dulu, semua *error* akan langsung tertangkap olehnya, sehingga blok `InputMismatchException` di bawahnya menjadi *unreachable code* (kode yang tidak akan pernah dieksekusi) dan menyebabkan gagal kompilasi.

### 2. Terjadi *Infinite Loop* (Perulangan Tanpa Henti) saat Input Salah
* **Penyebab:** Ketika pengguna memasukkan karakter selain angka (misalnya huruf), metode `sc.nextInt()` akan melemparkan `InputMismatchException` tanpa menghapus input yang salah tersebut dari *buffer* `Scanner`. Akibatnya, pada iterasi `while (true)` berikutnya, `sc.nextInt()` akan terus membaca input salah yang sama berulang kali tanpa meminta input baru dari pengguna.

### Perbaikan
Balik urutan blok `catch` (dari yang paling spesifik ke paling umum) dan tambahkan `sc.nextLine()` di dalam blok `catch` untuk membersihkan *buffer* `Scanner`.

### Kode Perbaikan
```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        while (true) 
        {
            try 
            {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                if (umur <= 0) 
                {
                    System.out.println("Umur harus lebih dari 0!");
                    continue;
                }
                System.out.println("Umur: " + umur);
                break;
            } 
            catch (InputMismatchException e) 
            {
                System.out.println("Harus berupa angka!");
                sc.nextLine();
            } 
            catch (Exception e) 
            {
                System.out.println("Terjadi error lain: " + e.getMessage());
                break;
            }
        }
        sc.close();
    }
}
```

### Output Program
```text
Masukkan umur: dua puluh
Harus berupa angka!
Masukkan umur: -5
Umur harus lebih dari 0!
Masukkan umur: 20
Umur: 20
```

---

## Soal 4: Penggunaan `throw` dan `throws`

### Penjelasan Logika Program
1. **Deklarasi Method (`throws`):** Menggunakan kata kunci `throws Exception` pada *signature method* `tarikSaldo` untuk menandakan bahwa *method* ini berpotensi melemparkan eksepsi yang harus ditangani oleh pemanggilnya.
2. **Validasi Kondisi (`throw`):** Memeriksa apakah `jumlah <= 0` atau `jumlah > saldo`. Jika salah satu terpenuhi, program secara manual melemparkan objek `new Exception("pesan")` dengan kata kunci `throw`.
3. **Penanganan di `main()` (`try-catch`):** Memanggil *method* `tarikSaldo` di dalam blok `try` dan menangkap *error*-nya di blok `catch (Exception e)` untuk menampilkan pesan menggunakan `e.getMessage()`.

### Kode Program Java
```java
public class LatihanException 
{
    // Method dengan deklarasi 'throws Exception'
    public static void tarikSaldo(int saldo, int jumlah) throws Exception 
    {
        if (jumlah <= 0) 
        {
            // Melempar exception jika jumlah penarikan <= 0
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        } 
        else if (jumlah > saldo) 
        {
            // Melempar exception jika jumlah penarikan melebihi saldo
            throw new Exception("Saldo tidak mencukupi");
        } 
        else 
        {
            // Jika valid, tampilkan sisa saldo
            System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
        }
    }

    public static void main(String[] args) 
    {
        try 
        {
            // Menguji dengan kasus gagal sesuai instruksi soal
            tarikSaldo(50000, 100000);
        }
        catch (Exception e) 
        {
            // Menampilkan pesan error dari exception yang dilempar
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

### Output Program (Kasus `tarikSaldo(50000, 100000)`)
```text
Error: Saldo tidak mencukupi
```

---

## Soal 5: Praktik Ngoding (multi-catch + loop + finally)

### Penjelasan Logika Program
* **Perulangan `while (true)`:** Digunakan agar program terus meminta input ulang dari pengguna selama terjadi kesalahan (*exception*). Perulangan hanya akan berhenti menggunakan perintah `break` jika pembagian berhasil dilakukan tanpa *error*.
* **Blok `try`:** Berisi proses pembacaan dua bilangan bulat (`a` dan `b`) menggunakan `Scanner`, diikuti dengan operasi pembagian `a / b` dan menampilkan hasilnya.
* **Penanganan `InputMismatchException`:** Menangkap *error* jika pengguna memasukkan karakter selain bilangan bulat (misalnya huruf atau simbol). Pada blok `catch` ini, dipanggil `scanner.nextLine()` untuk membersihkan *buffer* input yang salah agar tidak terjadi *infinite loop*.
* **Penanganan `ArithmeticException`:** Menangkap *error* jika pengguna memasukkan angka `0` untuk variabel `b` (pembagian dengan nol tidak diperbolehkan pada tipe data `int` di Java).
* **Blok `finally`:** Blok ini akan selalu dieksekusi di setiap akhir percobaan (baik pembagian berhasil maupun gagal) untuk mencetak pesan `--- Proses pengecekan selesai ---`.

### Kode Program Java
```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class PembagianAman 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);

        while (true) 
        {
            try 
            {
                System.out.print("Masukkan bilangan bulat pertama (a): ");
                int a = scanner.nextInt();

                System.out.print("Masukkan bilangan bulat kedua (b): ");
                int b = scanner.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian a / b = " + hasil);

                // Keluar dari perulangan jika pembagian berhasil
                break;

            } 
            catch (InputMismatchException e) 
            {
                System.out.println("Error: Input harus berupa bilangan bulat! Silakan coba lagi.");
                // Membersihkan buffer scanner agar tidak terjadi infinite loop
                scanner.nextLine();

            } 
            catch (ArithmeticException e) 
            {
                System.out.println("Error: Bilangan kedua (b) tidak boleh bernilai 0! Silakan coba lagi.");

            } 
            finally 
            {
                System.out.println("--- Proses pengecekan selesai ---\n");
            }
        }
        scanner.close();
    }
}
```

### Output Program
```text
Masukkan bilangan bulat pertama (a): abc
Error: Input harus berupa bilangan bulat! Silakan coba lagi.
--- Proses pengecekan selesai ---

Masukkan bilangan bulat pertama (a): 10
Masukkan bilangan bulat kedua (b): 0
Error: Bilangan kedua (b) tidak boleh bernilai 0! Silakan coba lagi.
--- Proses pengecekan selesai ---

Masukkan bilangan bulat pertama (a): 10
Masukkan bilangan bulat kedua (b): 2
Hasil pembagian a / b = 5
--- Proses pengecekan selesai ---
```