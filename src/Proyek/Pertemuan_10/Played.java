package src.Proyek.Pertemuan_10;

public class Played extends Game // Sub-Class
{
    private int rating;
    private String ulasan;

    public Played(String judul) 
    {
        super(judul); // Memanggil constructor class induk
        this.rating = 0;
        this.ulasan = " ";
    }

    public int getRating() 
    {
        return rating;
    }

    public String getUlasan() 
    {
        return ulasan;
    }

    public void setRating(int rating) 
    {
        if (rating < 1 || rating > 5) 
        {
            System.out.println("Rating harus antara 1 sampai 5!");
        } 

        else 
        {
            this.rating = rating;
        }
    }

    public void setUlasan(String ulasan) 
    {
        if (ulasan.length() > 200) 
        {
            System.out.println("Ulasan tidak boleh lebih dari 200 karakter!");
        } 
        
        else 
        {
            this.ulasan = ulasan;
        }
    }
}