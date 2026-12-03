package classwork.old;

public class Main {

    public static void main(String[] args) {
        BankAccount ba = new BankAccount();
        ba.print();
        ba.deposit(5000);
        ba.print();
        boolean moneyWasWithdrew = ba.withdraw(1200);
        ba.print();
        System.out.println("Деньги были сняты ? " + moneyWasWithdrew);
        boolean moneyWasWithdrew2 = ba.withdraw(10000);
        ba.print();
        System.out.println("Деньги были сняты ? " + moneyWasWithdrew2);
    }
}
