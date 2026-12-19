package src.Proyek.Pertemuan_6;

class Game // Superclass
{
    private String judul, platform, status; // Atribut private
    private int rating;

    public Game(String judul) // Constructor
    {
        this.judul = judul;
        this.platform = "";
        this.rating = 0;
        this.status = "";
    }

    public String getJudul() // Getter: membaca nilai atribut
    {
        return judul;
    }

    public String getPlatform() 
    {
        return platform;
    }

    public int getRating() 
    {
        return rating;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setRating(int rating) // Setter: mengubah nilai atribut
    {
        if (rating < 1 || rating > 5) 
        {
            System.out.println("Rating tidak valid!");
        }

        else 
        {
            this.rating = rating;
        }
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
                this.platform = "Others";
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
}