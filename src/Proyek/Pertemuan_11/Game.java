package src.Proyek.Pertemuan_11;

public class Game // Superclass
{
    private String judul;
    private String platform;
    private String status;

    public Game(String judul) 
    {
        this.judul = judul;
        this.platform = "Belum diisi";
        this.status = "Backlog";
    }

    public String getJudul() 
    {
        return judul;
    }

    public String getPlatform() 
    {
        return platform;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setPlatform(int kodePlatform) 
    {
        switch (kodePlatform) 
        {
            case 1:
                this.platform = "Steam";
                break;

            case 2:
                this.platform = "PlayStation";
                break;

            case 3:
                this.platform = "Xbox";
                break;

            default:
                System.out.println("Kode platform tidak valid!");
                break;
        }
    }

    public void setStatus(int kodeStatus) 
    {
        switch (kodeStatus) 
        {
            case 1:
                this.status = "Completed";
                break;

            case 2:
                this.status = "Playing";
                break;

            case 3:
                this.status = "Backlog";
                break;

            case 4:
                this.status = "Wishlist";
                break;
                
            default:
                System.out.println("Kode status tidak valid!");
                break;
        }
    }

    public void tampilkanInfo() // Method ini akan ditimpa (override) oleh class anak
    {
        System.out.println("\n==========================================");
        System.out.println("===== Sistem Manajemen Backlog Game ======");
        System.out.println("==========================================");
        System.out.println("Judul: " + judul); // Ekspresi
        System.out.println("Platform: " + platform);
        System.out.println("Status: " + status);
    }
}