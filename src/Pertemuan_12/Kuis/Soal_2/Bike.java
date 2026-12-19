package src.Pertemuan_12.Kuis.Soal_2;

public class Bike extends Vehicle
{
    @Override
    public String getNama()
    {
        return "Motor";
    }

    @Override
    public int getTarif()
    {
        return 2000;
    }

    @Override
    public int hitungBiaya(int jam)
    {
        return getTarif() * jam;
    }
}