package src.Proyek.Pertemuan_11;
import java.util.Scanner;

public class BacklogGame 
{
    static Scanner input = new Scanner(System.in); // Satu Scanner dipakai bersama oleh semua fungsi

    static String inputString(String pesan) // Fungsi input teks
    {
        System.out.print(pesan);
        return input.nextLine();
    }
    
    static int inputAngka(String pesan) // Fungsi input angka
    {
        System.out.print(pesan);
        int angka = input.nextInt();
        input.nextLine(); // Buang sisa enter
        return angka;
    }

    static void tampilkanMenuPlatform() // Fungsi menampilkan menu platform
    {
        System.out.println("\n----- Pilih Platform -----");
        System.out.println("1. Steam");
        System.out.println("2. PlayStation");
        System.out.println("3. Xbox");
        System.out.println("--------------------------");
    }

    static void tampilkanMenuStatus() // Fungsi menampilkan menu status
    {
        System.out.println("\n----- Pilih Status -----");
        System.out.println("1. Completed");
        System.out.println("2. Playing");
        System.out.println("3. Backlog");
        System.out.println("4. Wishlist");
        System.out.println("------------------------");
    }

    static void tampilkanGame(Game game) // Polymorphism
    {
        game.tampilkanInfo();
    }

    public static void main(String[] args) // Fungsi Main
    {
        String judul = inputString("Masukkan Judul Game: ");

        tampilkanMenuPlatform();
        int kodePlatform = inputAngka("Masukkan kode platform (1-3): ");

        tampilkanMenuStatus();
        int kodeStatus = inputAngka("Masukkan kode status (1-4): ");

        Game game;

        if (kodeStatus == 1 || kodeStatus == 2) 
        {
            Played dimainkan = new Played(judul);

            dimainkan.setPlatform(kodePlatform);
            dimainkan.setStatus(kodeStatus);
            dimainkan.setRating(inputAngka("Rating (0-5): "));

            int jam = inputAngka("Time Played - Hour: ");
            int menit = inputAngka("Time Played - Minute (0-59): ");
            
            dimainkan.setWaktuMain(jam, menit);
            dimainkan.setUlasan(inputString("Review (0-200): "));
            game = dimainkan;
        } 

        else if (kodeStatus == 3 || kodeStatus == 4) 
        {
            NotPlayed belum = new NotPlayed(judul);

            belum.setPlatform(kodePlatform);
            belum.setStatus(kodeStatus);
            game = belum;
        } 
        
        else 
        {
            System.out.println("Kode status tidak valid. Program dihentikan.");
            return;
        }

        tampilkanGame(game); // Tampilkan hasil akhir
    }
}