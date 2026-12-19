package src.Proyek.Pertemuan_11;

public class NotPlayed extends Game // Sub-Class
{
    public NotPlayed(String judul) 
    {
        super(judul);
    }

    @Override // Method Overriding: menimpa tampilkanInfo() milik class Game
    public void tampilkanInfo() 
    {
        super.tampilkanInfo();
        
        System.out.println("Belum dimainkan, belum ada rating dan ulasan.");
        System.out.println("==========================================\n");
    }
}