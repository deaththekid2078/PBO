package src.Pertemuan_08.Kuis.Soal_1;

public class Employee 
{
    protected String nama, id;

    public Employee(String nama, String id) 
    {
        this.nama = nama;
        this.id = id;
    }

    public String informasi() 
    {
        return "ID: " + id + " | Nama: " + nama;
    }
}