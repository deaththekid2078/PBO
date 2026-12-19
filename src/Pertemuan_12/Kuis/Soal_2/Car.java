package src.Pertemuan_12.Kuis.Soal_2;

public class Car extends Vehicle
{
    @Override
    public String getNama() 
    {
        return "Mobil";
    }

    @Override
    public int getTarif()
    {
        return 5000;
    }

    @Override
    public int hitungBiaya(int jam)
    {
        return getTarif() * jam;
    }   
}