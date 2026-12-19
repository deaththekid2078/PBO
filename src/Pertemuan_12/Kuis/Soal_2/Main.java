package src.Pertemuan_12.Kuis.Soal_2;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        
        boolean berhasil = false;

        while (!berhasil) 
        {
            System.out.println("1. Motor");
            System.out.println("2. Mobil");
            System.out.println("3. Bus");

            try 
            {
                System.out.print("Pilih jenis kendaraan: ");
                int pilihan = input.nextInt();
                Vehicle vehicle;

                switch (pilihan) 
                {
                    case 1:
                        vehicle = new Bike();
                        break;

                    case 2:
                        vehicle = new Car();
                        break;

                    case 3:
                        vehicle = new Bus();
                        break;
                        
                    default:
                        throw new IllegalArgumentException("Pilihan kendaraan tidak tersedia.");
                }

                System.out.print("Masukkan lama parkir: ");
                int jam = input.nextInt();

                if (jam <= 0) 
                {
                    throw new IllegalArgumentException("Lama parkir harus lebih dari 0.");
                }

                System.out.println();
                System.out.println("==== STRUK PARKIR ====");
                System.out.println("Jenis kendaraan: " + vehicle.getNama());
                System.out.println("Tarif per jam: Rp. " + vehicle.getTarif());
                System.out.println("Lama parkir: " + jam + " jam");
                System.out.println("Total biaya: Rp. " + vehicle.hitungBiaya(jam));
                System.out.println();

                berhasil = true;
            } 

            catch (InputMismatchException e) 
            {
                input.nextLine();
                System.out.println("Input harus berupa angka.");
            } 

            catch (IllegalArgumentException e) 
            {
                System.out.println(e.getMessage());
            } 

            finally 
            {
                System.out.println("Proses pengecekan parkir selesai.");
            }

            if (!berhasil) 
            {
                System.out.println("Silakan masukkan kembali data.\n");
            }
        }

        input.close();
    }
}