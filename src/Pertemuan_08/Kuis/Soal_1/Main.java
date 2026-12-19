package src.Pertemuan_08.Kuis.Soal_1;

public class Main 
{
    public static void main(String[] args) 
    {
        Artist lead = new Artist("Raka", "EMP-101", "Java", 6);

        System.out.println(lead.informasi());
        System.out.println(lead.kode());
        System.out.println(lead.tim());
    }
}