package classwork.staticexample;

public class Person {

    private static final String TOTAL_STUDENTS_MESSAGE = "There are %d student(s)\n";

    private static int studentsCount;

    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        studentsCount++;
    }

    public void intro() {
        System.out.println("Name : " + this.name);
        System.out.println("Age : " + this.age);
    }

    public static int getStudentsCount() {
        return studentsCount;
    }

    public static void printTotalStudentsAmount() {
        System.out.printf(TOTAL_STUDENTS_MESSAGE, getStudentsCount());
    }
}
