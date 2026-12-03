package hw.hw_sanjar4;

import java.util.Scanner;

public class Taxi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Расстояние: ");
        int distance = sc.nextInt(); sc.nextLine();
        if (distance < 0) {
            System.out.println("\033[31mОШИБКА: Некорректное расстояние\033[0m");
            return;
        }
        System.out.print("Время суток ('день'/'ночь') : ");
        String time = sc.nextLine();
        if (!time.equalsIgnoreCase("день") && !time.equalsIgnoreCase("ночь")) {
            System.out.println("\033[31mОШИБКА: Некорректное время суток\033[0m");
            return;
        }
        System.out.print("Премиум-статус ('да'/'нет') : ");
        String premiumAnswer = sc.nextLine();
        boolean premium = (premiumAnswer.equalsIgnoreCase("да")) ? true : false;
        // можно сделать
        // boolean premium = premiumAnswer.equalsIgnoreCase("да");
        // так как метод .equalsIgnoreCase возвращает boolean

        int price = 50 + 15 * distance;
        if (time.equalsIgnoreCase("ночь")) {
            price = price * 12 / 10;
        }
        if (premium) { price = price * 9 / 10; }

        System.out.println("Итоговая стоимость поездки: "+price);
        // System.out.println("Итоговая стоимость поездки: " + price); лучше с пробелами
    }
}