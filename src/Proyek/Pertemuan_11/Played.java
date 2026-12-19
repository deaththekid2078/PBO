package src.Proyek.Pertemuan_11;

public class Played extends Game // Sub-Class
{
    private int rating;
    private int jamMain;
    private int menitMain;
    private String ulasan;

    public Played(String judul) 
    {
        super(judul); // Memanggil constructor class induk
        this.rating = 0;
        this.jamMain = 0;
        this.menitMain = 0;
        this.ulasan = "";
    }

    public int getRating() 
    {
        return rating;
    }

    public int getJamMain() 
    {
        return jamMain;
    }

    public int getMenitMain()
    {
        return menitMain;
    }

    public String getUlasan() 
    {
        return ulasan;
    }

    public void setRating(int rating) 
    {
        if (rating < 0 || rating > 5) 
        {
            System.out.println("Rating tidak valid!");
        } 

        else 
        {
            this.rating = rating;
        }
    }

    public void setWaktuMain(int jam, int menit) 
    {
        if (jam < 0) 
        {
            System.out.println("Jam tidak valid!");
        } 

        else if (menit < 0 || menit > 59) 
        {
            System.out.println("Menit tidak valid!");
        } 

        else 
        {
            this.jamMain = jam;
            this.menitMain = menit;
        }
    }

    public void setUlasan(String ulasan) 
    {
        if (ulasan.length() > 200) 
        {
            System.out.println("Ulasan tidak boleh lebih dari 200!");
        } 

        else 
        {
            this.ulasan = ulasan;
        }
    }

    private String buatBintang() // Mengubah angka rating menjadi bintang
    {
        String bintang = "";

        for (int i = 1; i <= 5; i++) 
        {
            if (i <= rating) 
            {
                bintang += "*";
            } 

            else 
            {
                bintang += " ";
            }
        }

        return bintang;
    }

    @Override // Method Overriding: menimpa tampilkanInfo() milik class Game
    public void tampilkanInfo() 
    {
        super.tampilkanInfo();
        
        System.out.println("Rating: " + rating + "/5 | " + buatBintang());
        System.out.println("Waktu main: " + jamMain + " jam " + menitMain + " menit");
        System.out.println("Ulasan: " + ulasan);
        System.out.println("==========================================\n");
    }
}