package src.Pertemuan_08.Kuis.Soal_2;

public class MainFruits 
{
    public static void main(String[] args) 
    {
        Apple apple = new Apple("Apel", "Merah", "Fuji");
        Lemon lemon = new Lemon("Lemon", "Kuning", "Tinggi");

        System.out.println(apple.describe() + " " + apple.taste());
        System.out.println(lemon.describe() + " " + lemon.taste());
    }
}