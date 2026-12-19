package src.Pertemuan_07.Kuis.Soal_2;

public class Student
{
    private String nama, nim;
    private int tugas, UTS, UAS;

    public Student(String nama, String nim)
    {
        this.nama = nama;
        this.nim = nim;
        this.tugas = 0;
        this.UTS = 0;
        this.UAS = 0;
    }

    public double nilaiakhir() 
    {
        return (this.tugas * 0.30) + (this.UTS * 0.30) + (this.UAS * 0.40);
    }

    public String status()
    {
        if (nilaiakhir() >= 60) 
        {
            return "Lulus";
        } 

        else 
        {
            return "Tidak lulus";
        }
    }

    public String getNama()
    { 
        return nama; 
    }

    public String getNim() 
    { 
        return nim; 
    }

    public int getTugas() 
    { 
        return tugas; 
    }

    public int getUTS() 
    { 
        return UTS; 
    }
    
    public int getUAS() 
    { 
        return UAS; 
    }

    public double getNilaiAkhir()
    {
        return nilaiakhir();
    }

    public String getStatus()
    {
        return status();
    }

    public void setNama(String nama)
    { 
        this.nama = nama; 
    }

    public void setNim(String nim) 
    { 
        this.nim = nim; 
    }

    public void setTugas(int tugas) 
    {
        if (tugas < 0 || tugas > 100) 
        {
            System.out.println("Nilai tugas tidak valid!");
        }

        else
        {
            this.tugas = tugas;
        }
    }

    public void setUTS(int UTS) 
    {
        if (UTS < 0 || UTS > 100) 
        {
            System.out.println("Nilai UTS tidak valid!");
        }

        else
        {
            this.UTS = UTS;
        }
    }

    public void setUAS(int UAS) 
    {
        if (UAS < 0 || UAS > 100) 
        {
            System.out.println("Nilai UAS tidak valid!");
        }
        
        else
        {
            this.UAS = UAS;
        }
    }
}