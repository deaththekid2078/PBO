package src.Pertemuan_07.Kuis.Soal_1;
import java.util.Scanner;

public class Main
{
    static Scanner input = new Scanner(System.in);
    
    static String inputString(String pesan)
    {
        System.out.print(pesan);
        return input.nextLine();
    }

    static int inputAngka(String pesan)
    {
        System.out.print(pesan);
        int angka = input.nextInt();
        input.nextLine();
        return angka;
    }

    static void tampilkanData(Book book)
    {
        book.tampilkanData();
    }

    public static void main(String[] args)
    {
        String judul1 = inputString("Masukkan Judul: ");
        String penulis1 = inputString("Masukkan Penulis: ");
        int tahun1 = inputAngka("Masukkan Tahun: ");
        Book book1 = new Book(judul1, penulis1, tahun1);

        String judul2 = inputString("Masukkan Judul: ");
        String penulis2 = inputString("Masukkan Penulis: ");
        int tahun2 = inputAngka("Masukkan Tahun: ");
        Book book2 = new Book(judul2, penulis2, tahun2);

        tampilkanData(book1);
        tampilkanData(book2);
    }
}