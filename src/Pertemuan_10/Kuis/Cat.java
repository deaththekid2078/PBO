package src.Pertemuan_10.Kuis;

class Cat extends Animal // Sub-Class 1
{
    private String ras;

    public Cat(String nama, int umur, String habitat, String ras) 
    {
        super(nama, umur, habitat); // Meneruskan data ke Constructor Animal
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

    private String getDeskripsiFisik() // Method hanya untuk Class ini
    {
        return "Mamalia darat berbulu lebat, memiliki cakar yang dapat ditarik, dan penglihatan malam yang tajam.";
    }

    @Override // Mengubah perilaku Method
    public void tampilkanDeskripsi()
    {
        System.out.println("[Kucing - Ras " + ras + "] " + getIdentitasDasar());
        System.out.println("Deskripsi: " + getDeskripsiFisik() + "\n");
    }
}