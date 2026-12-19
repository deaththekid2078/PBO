package src.Pertemuan_12.Kuis.Soal_2;

public class Bus extends Vehicle
{
    @Override
    public String getNama() 
    {
        return "Bus";
    }

    @Override
    public int getTarif()
    {
        return 10000;
    }

    @Override
    public int hitungBiaya(int jam)
    {
        return getTarif() * jam;
    }
}