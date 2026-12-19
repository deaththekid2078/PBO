package src.Pertemuan_08.Kuis.Soal_1;

public class Developer extends Employee 
{
    protected String bahasa;

    public Developer(String nama, String id, String bahasa) 
    {
        super(nama, id);
        this.bahasa = bahasa;
    }

    public String kode() 
    {
        return nama + " menulis kode menggunakan " + bahasa + ".";
    }
}