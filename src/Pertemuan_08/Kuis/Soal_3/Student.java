package src.Pertemuan_08.Kuis.Soal_3;

public class Student extends Person 
{
    protected String major;

    public Student(String name, int age, String major) 
    {
        super(name, age);
        this.major = major;
    }

    public String study() 
    {
        return name + " sedang kuliah di jurusan " + major + ".";
    }
}