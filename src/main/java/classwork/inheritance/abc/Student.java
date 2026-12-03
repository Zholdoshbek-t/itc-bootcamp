package classwork.inheritance.abc;

public class Student extends Person {

    private String university;

    public Student(String name, int age, String university) {
        super(name, age);
        this.university = university;
    }

    void getUniver() {
        System.out.println("Универ - " + university);
    }
}
