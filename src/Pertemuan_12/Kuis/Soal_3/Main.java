package src.Pertemuan_12.Kuis.Soal_3;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        Delivery[] layanan = 
        {
            new Regular(),
            new Express(),
            new ExpressPremium()
        };

        int jumlahTransaksi = 0;
        int totalPendapatan = 0;

        while (true) 
        {
            boolean keluar = false;

            try 
            {
                System.out.println("\n1. Reguler");
                System.out.println("2. Express");
                System.out.println("3. Express Premium");
                System.out.println("0. Keluar");
                System.out.print("Pilih layanan: ");
                int pilihan = input.nextInt();

                if (pilihan == 0) 
                {
                    keluar = true;
                } 
                
                else 
                {
                    Delivery delivery = layanan[pilihan - 1];
                    input.nextLine();

                    System.out.print("Nama pelanggan: ");
                    String nama = input.nextLine();

                    System.out.print("Berat barang: ");
                    int berat = input.nextInt();

                    delivery.setBerat(berat);
                    int total = delivery.hitungBiaya(berat);

                    System.out.println("\n===== STRUK PENGIRIMAN =====");
                    System.out.println("Nama pelanggan: " + nama);
                    System.out.println("Jenis layanan: " + delivery.getNamaLayanan());
                    System.out.println("Berat barang: " + berat + " kg");
                    System.out.println("Tarif per kg: Rp. " + delivery.getTarifPerKg());
                    System.out.println("Biaya tambahan: Rp. " + delivery.getBiayaTambahan());
                    System.out.println("Total biaya: Rp. " + total);
                    System.out.println("Transaksi berhasil.");

                    jumlahTransaksi++;
                    totalPendapatan += total;
                }

            } 
            
            catch (InputMismatchException e) 
            {
                System.out.println("Input pilihan dan berat harus berupa bilangan bulat.");
                input.nextLine();
                System.out.println("Transaksi gagal.");
            } 
            
            catch (ArrayIndexOutOfBoundsException e) 
            {
                System.out.println("Pilihan layanan tidak tersedia.");
                System.out.println("Transaksi gagal.");
            } 
            
            catch (Exception e) 
            {
                System.out.println(e.getMessage());
                System.out.println("Transaksi gagal.");
            } 
            
            finally 
            {
                if (!keluar) 
                {
                    System.out.println("Proses transaksi selesai.");
                }
            }

            if (keluar) 
            {
                break;
            }
        }

        System.out.println("\n===== LAPORAN AKHIR =====");
        System.out.println("Jumlah transaksi berhasil: " + jumlahTransaksi);
        System.out.println("Total pendapatan: Rp. " + totalPendapatan);
        System.out.println("Terima kasih. Program selesai.");

        input.close();
    }
}