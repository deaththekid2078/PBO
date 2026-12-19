package src.Pertemuan_12.Kuis.Soal_1;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        System.out.println("1. Kucing");
        System.out.println("2. Anjing");
        System.out.print("Masukkan pilihan: ");

        try 
        {
            int pilihan = input.nextInt();
            Animal animal = null;

            switch (pilihan) 
            {
                case 1:
                    animal = new Cat();
                    break;

                case 2:
                    animal = new Dog();
                    break;
                    
                default:
                    System.out.println("Pilihan hewan tidak tersedia.");
            }

            if (animal != null) 
            {
                System.out.println("Hewan yang dipilih: " + animal.getNama());
                animal.suara();
            }
        }
 
        catch (InputMismatchException e) 
        {
            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");
        } 

        finally 
        {
            input.close();
        }
    }
}