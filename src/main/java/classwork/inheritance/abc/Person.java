package classwork.inheritance.abc;

public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    void intro() {
        System.out.println("Name : " + name + "\n" + "Age : " + age);
    }
}
