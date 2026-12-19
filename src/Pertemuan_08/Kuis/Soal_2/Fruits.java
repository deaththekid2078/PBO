package src.Pertemuan_08.Kuis.Soal_2;

public class Fruits 
{
    protected String nama, warna;

    public Fruits(String nama, String warna) 
    {
        this.nama = nama;
        this.warna = warna;
    }

    public String deskripsi() 
    {
        return "Buah " + nama + " berwarna " + warna + ".";
    }
}