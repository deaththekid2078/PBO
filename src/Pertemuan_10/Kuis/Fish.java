package src.Pertemuan_10.Kuis;

class Fish extends Animal // Sub-Class 3
{
    private String ras;

    public Fish(String nama, int umur, String habitat, String ras) 
    {
        super(nama, umur, habitat);
        this.ras = ras;
    }

    public String getRas() 
    {
        return ras;
    }

    public void setRas(String ras) 
    {
        this.ras = ras;
    }

    private String getDeskripsiFisik() 
    {
        return "Vertebrata akuatik yang bernapas menggunakan insang, tubuh bersisik, dan bergerak menggunakan sirip.";
    }

    @Override
    public void tampilkanDeskripsi() 
    {
        System.out.println("[Ikan - Ras " + ras + "] " + getIdentitasDasar());
        System.out.println("Deskripsi: " + getDeskripsiFisik() + "\n");
    }
}