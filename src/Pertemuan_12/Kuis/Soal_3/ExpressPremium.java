package src.Pertemuan_12.Kuis.Soal_3;

public class ExpressPremium extends Express 
{
    public ExpressPremium() 
    {
        super();
        namaLayanan = "Express Premium";
    }

    @Override
    public int getBiayaTambahan() 
    {
        return super.getBiayaTambahan() + 10000;
    }

    @Override
    public int hitungBiaya(int berat) 
    {
        return super.hitungBiaya(berat) + 10000;
    }
}