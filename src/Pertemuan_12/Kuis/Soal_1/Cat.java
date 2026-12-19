package src.Pertemuan_12.Kuis.Soal_1;

public class Cat extends Animal 
{
    @Override
    public String getNama() 
    {
        return "Kucing";
    }

    @Override
    public void suara() 
    {
        System.out.println("Suara Hewan: Meong Meong");
    }
}