package hw.hw_sanjar4;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("a=");
        double a = sc.nextDouble(); sc.nextLine();
        System.out.print("b=");
        double b = sc.nextDouble(); sc.nextLine();
        System.out.print("Operation ('+', '-', '*', '/') : ");
        char operation = sc.next().charAt(0); sc.nextLine();

        double result = 0;
        switch (operation) {
            case '+' :
                result = a + b;
                break;
            case '-' :
                result = a - b;
                break;
            case '*' :
                result = a * b;
                break;
            case '/' :
                if (b == 0) {
                    System.out.println("\033[31mОШИБКА: Деление на ноль.\033[0m");
                    return;
                }
                result = a / b;
                break;
        }
        System.out.printf("=%.2f", result);
    }
}
