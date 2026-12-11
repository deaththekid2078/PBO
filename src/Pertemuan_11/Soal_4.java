package src.Pertemuan_11;

public class Soal_4 
{
    // Method dengan deklarasi 'throws Exception'
    public static void tarikSaldo(int saldo, int jumlah) throws Exception 
    {
        if (jumlah <= 0) 
        {
            // Melempar exception jika jumlah penarikan <= 0
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        } 
        else if (jumlah > saldo) 
        {
            // Melempar exception jika jumlah penarikan melebihi saldo
            throw new Exception("Saldo tidak mencukupi");
        } 
        else 
        {
            // Jika valid, tampilkan sisa saldo
            System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
        }
    }

    public static void main(String[] args) 
    {
        try 
        {
            // Menguji dengan kasus gagal sesuai instruksi soal
            tarikSaldo(50000, 100000);
        }
        catch (Exception e) 
        {
            // Menampilkan pesan error dari exception yang dilempar
            System.out.println("Error: " + e.getMessage());
        }
    }
}