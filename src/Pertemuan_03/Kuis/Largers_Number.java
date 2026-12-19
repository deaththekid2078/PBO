package src.Pertemuan_03.Kuis;
import java.util.Scanner;

public class Largers_Number 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan 1: ");
        int satu = input.nextInt();

        System.out.print("Masukkan bilangan 2: ");
        int dua = input.nextInt();

        if (satu > dua) 
        {
            System.out.println("Bilangan terbesar adalah " + satu);

        } 

        else if (dua > satu) 
        {
            System.out.println("Bilangan terbesar adalah " + dua);

        } 

        else 
        {
            System.out.println("Kedua bilangan sama besar.");
        }
        
        input.close();
    }
}