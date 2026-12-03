package hw.hw_sanjar4;

import java.util.Scanner;

public class Access {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Пожалуйста, введите возраст: ");
        int age = sc.nextInt(); sc.nextLine();
        if ( (age < 18) ) { // лишние скобки, достаточно age < 18
            System.out.println("Ошибка: некорректный возраст.");
            return;
        }

        System.out.print("Пожалуйста, скажите, есть ли у вас билет? ('Да'/'Нет') : ");
        boolean hasTicket = false;
        String ticketAnswer = sc.next();
        if (ticketAnswer.equalsIgnoreCase("Да")) { hasTicket = true; }

        System.out.println("Пожалуйста, скажите, вы заблокированы? ('Да'/'Нет') :");
        boolean blocked = true;
        String blockAnswer = sc.next();
        if (blockAnswer.equalsIgnoreCase("Нет")) { blocked = false; }

        boolean passed = (18 <= age && hasTicket && !blocked); // 18 <= age можно убрать, так как это всегда true
        if (passed) {
            System.out.println("Добро пожаловать!");
        } // else лучше сюда передвинуть
        else {
            System.out.println("Доступ запрещён.");
        }
    }
}