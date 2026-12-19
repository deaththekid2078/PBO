package src.Pertemuan_03.Kuis;
import java.util.Scanner;

public class Day 
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        System.out.println("1. Minggu");
        System.out.println("2. Senin");
        System.out.println("3. Selasa");
        System.out.println("4. Rabu");
        System.out.println("5. Kamis");
        System.out.println("6. Jumat");
        System.out.println("7. Sabtu");
        System.out.print("Masukkan kode hari: ");
        int hari = input.nextInt();

        switch (hari) 
        {
            case 1:
                System.out.println("Hari: Minggu");
                break;

            case 2:
                System.out.println("Hari: Senin");
                break;

            case 3:
                System.out.println("Hari: Selasa");
                break;

            case 4:
                System.out.println("Hari: Rabu");
                break;

            case 5:
                System.out.println("Hari: Kamis");
                break;

            case 6:
                System.out.println("Hari: Jumat");
                break;

            case 7:
                System.out.println("Hari: Sabtu");
                break;

            default:
                System.out.println("Kode hari tidak valid.");
        }
        
        input.close();
    }
}