package classwork.old;

public class Student {

    private String name;
    private int age;
    private double grade;

    Student(String name, int age, double grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    // Getters

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGrade() {
        return grade;
    }

    // Setters

    public void setName(String name) {
        this.name = name;
    }

    public void introduce() {
        System.out.println("Привет, меня зовут " + this.name + ". Мне " + age + ".");
    }
}
