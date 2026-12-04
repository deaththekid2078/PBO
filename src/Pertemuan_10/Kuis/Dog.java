package src.Pertemuan_10.Kuis;

class Dog extends Animal // Sub-Class 2
{
    private String ras;

    public Dog(String nama, int umur, String habitat, String ras) 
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
        return "Mamalia darat dengan indra penciuman dan pendengaran yang sangat sensitif serta struktur rahang yang kuat.";
    }

    @Override
    public void tampilkanDeskripsi() 
    {
        System.out.println("[Anjing - Ras " + ras + "] " + getIdentitasDasar());
        System.out.println("Deskripsi: " + getDeskripsiFisik() + "\n");
    }
}