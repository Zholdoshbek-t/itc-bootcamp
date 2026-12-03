package classwork.exceptions;

public class ThrowExample {

    static int balance = 100;

    public static void main(String[] args) throws InvalidFileException {
        importFile("string.xlsx");
//        withdraw(200);
//        int age = -5;
//
//        if (age < 0) {
//            throw new IllegalArgumentException("Возраст не может быть меньше нуля");
//        }
    }

    static void withdraw(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Not enough money on balance");
        }
    }

    static void importFile(String path) throws InvalidFileException {
        if (!path.endsWith(".csv")) {
            throw new InvalidFileException("Only CSV files are allowed");
        }
    }
}
