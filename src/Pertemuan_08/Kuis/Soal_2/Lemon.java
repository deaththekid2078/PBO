package src.Pertemuan_08.Kuis.Soal_2;

public class Lemon extends Fruits 
{
    private String rasaAsam;

    public Lemon(String nama, String warna, String rasaAsam) 
    {
        super(nama, warna);
        this.rasaAsam = rasaAsam;
    }

    public String rasa() 
    {
        return nama + " memiliki tingkat keasaman " + rasaAsam + ".";
    }
}