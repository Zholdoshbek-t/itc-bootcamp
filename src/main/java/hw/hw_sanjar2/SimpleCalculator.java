package hw.hw_sanjar2;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int val1 = 0, val2 = 0; // можно просто int val1, val2;
        char operator = 0; // то же самое
        int intResult = 0; // то же самое
        float fltResult = 0.0f; // то же самое

        System.out.print("Enter operand 1: ");
        val1 = scanner.nextInt();
        System.out.print("Enter operand 2: ");
        val2 = scanner.nextInt();
        System.out.print("Enter operator: ");
        operator = scanner.next().charAt(0); // read a single character

        switch (operator) {
            case '+':
                intResult = val1+val2;
                System.out.printf("Result: %d", intResult);
                break;
            case '-':
                intResult = val1-val2;
                System.out.printf("Result: %d", intResult);
                break;
            case '*':
                intResult = val1*val2;
                System.out.printf("Result: %d", intResult);
                break;
            case '/':
                fltResult = (float)val1/val2;
                System.out.printf("Result: %.2f", fltResult);
                break;
            default:
                System.out.println("\033[1;31mError: unknown operator.\033[0m");
        }

        scanner.close();
    }
}