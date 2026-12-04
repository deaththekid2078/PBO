package src.Pertemuan_10.Kuis;

class Animal // Superclass 
{
    private String nama; // Atribut Private
    private String habitat; // Atribut Private
    protected int umur; // Atribut Protected

    public Animal(String nama, int umur, String habitat) // Constructor
    {
        this.nama = nama;
        this.umur = umur;
        this.habitat = habitat;
    }

    public String getNama() // Getter
    {
        return nama;
    }

    public void setNama(String nama) // Setter
    {
        this.nama = nama;
    }

    public String getHabitat() // Getter
    {
        return habitat;
    }

    public void setHabitat(String habitat) // Setter 
    {
        this.habitat = habitat;
    }

    public int getUmur() // Getter
    {
        return umur;
    }

    public void setUmur(int umur) // Setter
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