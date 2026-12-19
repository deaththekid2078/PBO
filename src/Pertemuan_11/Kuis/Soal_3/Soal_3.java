package src.Pertemuan_11.Kuis.Soal_3;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal_3 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        while (true) 
        {
            try 
            {
                System.out.print("Masukkan umur: ");
                int umur = input.nextInt();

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
                input.nextLine();
            } 
            
            catch (Exception e) 
            {
                System.out.println("Terjadi error lain: " + e.getMessage());
                break;
            }
        }
        
        input.close();
    }
}