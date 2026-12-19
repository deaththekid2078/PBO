package src.Pertemuan_07.Kuis.Soal_2;
import java.util.Scanner;

public class Main
{
    static Scanner input = new Scanner(System.in);

    static String inputString(String pesan)
    {
        System.out.print(pesan);
        return input.nextLine();
    }

    static int inputAngka(String pesan)
    {
        System.out.print(pesan);
        int angka = input.nextInt();
        input.nextLine();
        return angka;
    }

    static void tampilkanData(Student student)
    {
        System.out.println("\n============================");
        System.out.println("===== NILAI MAHASISWA ======");
        System.out.println("============================");
        System.out.println("Nama: " + student.getNama());
        System.out.println("NIM: " + student.getNim());
        System.out.println("Nilai Tugas: " + student.getTugas());
        System.out.println("Nilai UTS: " + student.getUTS());
        System.out.println("Nilai UAS: " + student.getUAS());
        System.out.printf("Nilai Akhir: %.2f\n", student.nilaiakhir());
        System.out.println("Status: " + student.status());
        System.out.println("============================\n");
    }

    public static void main(String[] args)
    {
        String nama = inputString("Masukkan Nama: ");
        String nim = inputString("Masukkan NIM: ");
        Student student = new Student(nama, nim);

        student.setTugas(inputAngka("Masukkan Nilai Tugas: "));
        student.setUTS(inputAngka("Masukkan Nilai UTS: "));
        student.setUAS(inputAngka("Masukkan Nilai UAS: "));

        tampilkanData(student);
    }
}