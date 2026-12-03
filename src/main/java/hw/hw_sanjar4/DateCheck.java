package hw.hw_sanjar4;

import java.util.Scanner;

public class DateCheck { // DateCheck
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите месяц: ");
        String month = sc.next(); sc.nextLine();
        System.out.print("Введите день: ");
        int day = sc.nextInt(); sc.nextLine();
        if (day <= 0) {
            System.out.println("\033[31mОШИБКА: Некорректный ввод дня.\033[0m");
        }

        int maxDays = 0;
        if (month.equalsIgnoreCase("январь")) { maxDays = 31; }
        else if (month.equalsIgnoreCase("февраль")) { maxDays = 28; }
        else if (month.equalsIgnoreCase("март")) { maxDays = 31; }
        else if (month.equalsIgnoreCase("апрель")) { maxDays = 30; }
        else if (month.equalsIgnoreCase("май")) { maxDays = 31; }
        else if (month.equalsIgnoreCase("июнь")) { maxDays = 30; }
        else if (month.equalsIgnoreCase("июль")) { maxDays = 31; }
        else if (month.equalsIgnoreCase("август")) { maxDays = 31; }
        else if (month.equalsIgnoreCase("сентябрь")) { maxDays = 30; }
        else if (month.equalsIgnoreCase("октябрь")) { maxDays = 31; }
        else if (month.equalsIgnoreCase("ноябрь")) { maxDays = 30; }
        else if (month.equalsIgnoreCase("декабрь")) { maxDays = 31; }
        else { System.out.println("\033[31mОШИБКА: Некорректный ввод месяца.\033[0m"); }

        if (day <= maxDays) {
            System.out.println("Доброго дня!");
        }
        else {
            System.out.println("Такой даты не существует.");
        }
    }
}
