package src.Pertemuan_07.Kuis.Soal_1;

public class Book
{
    private String judul, penulis;
    private int tahun;

    public Book(String judul, String penulis, int tahun)
    {
        this.judul = judul;
        this.penulis = penulis;
        this.tahun = tahun;
    }

    public void tampilkanData() 
    {
        System.out.println("\n======================");
        System.out.println("===== DATA BUKU ======");
        System.out.println("======================");
        System.out.println("Judul: " + this.judul);
        System.out.println("Penulis: " + this.penulis);
        System.out.println("Tahun: " + this.tahun);
        System.out.println("======================\n");
    }
}