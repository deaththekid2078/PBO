package src.Pertemuan_12.Kuis.Soal_1;

public class Dog extends Animal 
{
    @Override
    public String getNama() 
    {
        return "Anjing";
    }

    @Override
    public void suara() 
    {
        System.out.println("Suara Hewan: Guk guk");
    }
}