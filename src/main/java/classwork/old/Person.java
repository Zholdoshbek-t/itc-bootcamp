package classwork.old;

public class Person {

    private String name;
    private int age;
    private int balance;
    private final String login;

    Person(String name, int age, String login) {
        this.name = name;
        if (age >= 0 && age < 120) {
            this.age = age;
        } else {
            System.out.println("Возраст должен быть равен от 0 до 119");
            System.out.println("Присвоен дефолтный возраст 18");
            this.age = 18;
        }
        this.login = login;
    }

    public Person(String login) {
        this.login = login;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getBalance() {
        return balance;
    }

    public String getLogin() {
        return login;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 0 || age > 120) {
            System.out.println("Возраст должен быть равен от 0 до 119");
            return;
        }
        this.age = age;
    }

    public void deposit(int amount) {
        this.balance += amount;
    }

    public void withdraw(int amount) {
        if (this.balance < amount) {
            System.out.println("Недостаточно средств.");
            return;
        }
        this.balance -= amount;
    }

    public void printInfo() {
        System.out.println("Name = " + getName());
        System.out.println("Age = " + getAge());
        System.out.println("Balance = " + getBalance());
    }
}
