package src.Pertemuan_10.Kuis;
import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah hewan: ");
        int jumlah = input.nextInt();
        input.nextLine();

        Animal[] daftar = new Animal[jumlah];

        for (int i = 0; i < jumlah; i++) 
        {
            System.out.println("--- Data Hewan ke-" + (i + 1) + " ---");
            System.out.println("Pilih Jenis: 1. Kucing | 2. Anjing | 3. Ikan");
            System.out.print("Pilihan: ");
            int pilihan = input.nextInt();
            input.nextLine();

            System.out.print("Nama hewan: ");
            String nama = input.nextLine();

            System.out.print("Umur: ");
            int umur = input.nextInt();
            input.nextLine();

            System.out.print("Habitat: ");
            String habitat = input.nextLine();

            System.out.print("Ras: ");
            String ras = input.nextLine();

            switch (pilihan) 
            {
                case 1:
                    daftar[i] = new Cat(nama, umur, habitat, ras);
                    break;

                case 2:
                    daftar[i] = new Dog(nama, umur, habitat, ras);
                    break;

                case 3: 
                    daftar[i] = new Fish(nama, umur, habitat, ras);
                    break;

                case 4: 
                    System.out.println("Pilihan tidak valid, default diisi");
                    daftar[i] = new Animal(nama, umur, habitat);
                    break;
            }
        }

        System.out.println("=== HASIL DESKRIPSI HEWAN ===");

        for (Animal animal : daftar) 
        {
            animal.tampilkanDeskripsi();
        }

        input.close();
    }
}