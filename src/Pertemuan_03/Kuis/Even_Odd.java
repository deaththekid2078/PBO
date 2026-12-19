package src.Pertemuan_03.Kuis;
import java.util.Scanner;

public class Even_Odd 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan: ");
        int bilangan = input.nextInt();

        if (bilangan % 2 == 0) 
        {
            System.out.println(bilangan + " adalah bilangan genap.");

        } 

        else 
        {
            System.out.println(bilangan + " adalah bilangan ganjil.");
        }
        
        input.close();
    }
}