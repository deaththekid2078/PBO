package src.Pertemuan_10.Kuis;

class Animal 
{
    private String nama;
    private String habitat;
    protected int umur;

    public Animal(String nama, int umur, String habitat) 
    {
        this.nama = nama;
        this.umur = umur;
        this.habitat = habitat;
    }

    public String getNama() 
    {
        return nama;
    }

    public void setNama(String nama) 
    {
        this.nama = nama;
    }

    public String getHabitat() 
    {
        return habitat;
    }

    public void setHabitat(String habitat) 
    {
        this.habitat = habitat;
    }

    public int getUmur() 
    {
        return umur;
    }

    public void setUmur(int umur) 
    {
        if (umur >= 0) 
        {
            this.umur = umur;
        }
    }

    // Method protected untuk format identitas dasar yang diwariskan ke Subclass
    protected String getIdentitasDasar() 
    {
        return "Nama: " + nama + " | Usia: " + umur + " tahun | Habitat: " + habitat;
    }

    // Method public utama untuk Polymorphism
    public void tampilkanDeskripsi() 
    {
        System.out.println("Deskripsi umum hewan.");
    }
}