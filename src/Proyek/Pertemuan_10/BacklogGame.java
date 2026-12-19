package src.Proyek.Pertemuan_10;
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

    static void tampilkanMenuPlatform() 
    {
        System.out.println("\n----- Pilih Platform -----");
        System.out.println("1. Steam");
        System.out.println("2. PlayStation");
        System.out.println("3. Others");
        System.out.println("--------------------------");
    }

    static void tampilkanMenuStatus() 
    {
        System.out.println("\n----- Pilih Status -----");
        System.out.println("1. Completed");
        System.out.println("2. Playing");
        System.out.println("3. Backlog");
        System.out.println("4. Wishlist");
        System.out.println("------------------------");
    }

    static String buatBintang(int rating) 
    {
        String bintang = " ";

        for (int i = 1; i <= 5; i++) 
        {
            if (i <= rating) 
            {
                bintang += "*";
            } 
            
            else 
            {
                bintang += " ";
            }
        }

        return bintang;
    }

    // Fungsi menampilkan data yang dimiliki semua jenis game
    // Parameter bertipe Game, sehingga objek anak juga bisa dikirim ke sini
    static void tampilkanDataUmum(Game game) 
    {
        System.out.println("\n==========================================");
        System.out.println("===== Sistem Manajemen Backlog Game ======");
        System.out.println("==========================================");
        System.out.println("Judul: " + game.getJudul()); // Ekspresi
        System.out.println("Platform: " + game.getPlatform());
        System.out.println("Status: " + game.getStatus());
    }

    
    static void tampilkanData(Played game) // Fungsi menampilkan game yang sudah dimainkan
    {
        tampilkanDataUmum(game);

        System.out.println("Rating: " + game.getRating() + "/5 |" + buatBintang(game.getRating()));
        System.out.println("Ulasan: " + game.getUlasan());
        System.out.println("==========================================\n");
    }

    
    static void tampilkanData(NotPlayed game) // Fungsi menampilkan game yang belum dimainkan
    {
        tampilkanDataUmum(game);

        System.out.println("==========================================\n");
    }

    public static void main(String[] args) // Fungsi main
    {
        String judul = inputString("Masukkan Judul Game: ");

        tampilkanMenuPlatform();
        int kodePlatform = inputAngka("Masukkan kode platform (1-3): ");

        tampilkanMenuStatus();
        int kodeStatus = inputAngka("Masukkan kode status (1-4): ");

        if (kodeStatus == 1 || kodeStatus == 2) 
        {
            Played game = new Played(judul);

            game.setPlatform(kodePlatform);
            game.setStatus(kodeStatus);
            game.setRating(inputAngka("Rating bintang (1-5): "));
            game.setUlasan(inputString("Ulasan singkat (maks 200 karakter): "));
            tampilkanData(game);
        } 

        else if (kodeStatus == 3 || kodeStatus == 4) 
        {
            NotPlayed game = new NotPlayed(judul);

            game.setPlatform(kodePlatform);
            game.setStatus(kodeStatus);
            tampilkanData(game);
        } 

        else 
        {
            System.out.println("Kode status tidak valid. Program dihentikan.");
        }
    }
}