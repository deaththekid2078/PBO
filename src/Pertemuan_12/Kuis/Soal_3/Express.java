package src.Pertemuan_12.Kuis.Soal_3;

public class Express extends Delivery 
{
    public Express() 
    {
        super("Express");
    }

    @Override
    public int getTarifPerKg() 
    {
        return 20000;
    }

    @Override
    public int getBiayaTambahan() 
    {
        return 5000;
    }

    @Override
    public int hitungBiaya(int berat) 
    {
        return (berat * getTarifPerKg()) + getBiayaTambahan();
    }
}