package src.Pertemuan_08.Kuis.Soal_2;

public class Apple extends Fruits 
{
    private String variasi;

    public Apple(String nama, String warna, String variasi) 
    {
        super(nama, warna);
        this.variasi = variasi;
    }

    public String rasa() 
    {
        return nama + " variasi " + variasi + " rasanya manis dan renyah.";
    }
}