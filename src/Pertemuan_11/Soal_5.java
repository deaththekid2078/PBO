package src.Pertemuan_11;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal_5 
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