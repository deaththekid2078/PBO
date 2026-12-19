package src.Pertemuan_08.Kuis.Soal_2;

public class Main 
{
    public static void main(String[] args) 
    {
        Apple apple = new Apple("Apel", "Merah", "Fuji");
        Lemon lemon = new Lemon("Lemon", "Kuning", "Tinggi");

        System.out.println(apple.deskripsi() + " " + apple.rasa());
        System.out.println(lemon.deskripsi() + " " + lemon.rasa());
    }
}