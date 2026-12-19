package src.Pertemuan_12.Kuis.Soal_3;

public class Regular extends Delivery 
{
    public Regular() 
    {
        super("Reguler");
    }

    @Override
    public int getTarifPerKg() 
    {
        return 10000;
    }

    @Override
    public int getBiayaTambahan() 
    {
        return 0;
    }

    @Override
    public int hitungBiaya(int berat) 
    {
        return (berat * getTarifPerKg()) + getBiayaTambahan();
    }
}