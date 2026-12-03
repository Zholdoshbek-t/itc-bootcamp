package classwork.old;

public class BankAccount {

    private int balance;

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        if (amount <= 0) {
            System.out.println("Нельзя пополнять счет отрицательной или нулевой суммой.");
            return;
        }
        this.balance += amount;
    }

    public boolean withdraw(int amount) {
        if (amount <= 0) {
            System.out.println("Нельзя передавать отрицательную или нулевую сумму при снятии денег.");
            return false;
        }
        if (this.balance < amount) {
            System.out.println("Недостаточно средств.");
            return false;
        }
        this.balance -= amount;
        return true;
    }

    public void print() {
        System.out.println("Balance = " + getBalance());
    }
}
