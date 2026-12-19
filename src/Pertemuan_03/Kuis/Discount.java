package src.Pertemuan_03.Kuis;
import java.util.Scanner;

public class Discount 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan total: Rp. ");
        double total = input.nextDouble();
        double diskon;

        if (total >= 500000) 
        {
            diskon = 0.30;

        } 

        else if (total >= 100000) 
        {
            diskon = 0.15;

        } 

        else 
        {
            diskon = 0.0;
        }

        double jumlah = total * diskon;
        System.out.println("Total Pembelian: Rp. " + total);
        System.out.println("Diskon: " + (diskon * 100) + "%");
        System.out.println("Jumlah Diskon: Rp. " + jumlah);
        System.out.println("Total Bayar: Rp " + total);
        
        input.close();
    }
}