package src.Pertemuan_10.Kuis;

public class Cat extends Animal
{
    private String ras;

    public Cat(String nama, int umur, String habitat, String ras) 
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
        return "Mamalia darat berbulu lebat, memiliki cakar yang dapat ditarik, dan penglihatan malam yang tajam.";
    }

    @Override
    public void tampilkanDeskripsi()
    {
        System.out.println("[Kucing - Ras " + ras + "] " + getIdentitasDasar());
        System.out.println("Deskripsi: " + getDeskripsiFisik() + "\n");
    }
}