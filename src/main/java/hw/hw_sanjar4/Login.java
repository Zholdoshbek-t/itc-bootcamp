package hw.hw_sanjar4;

import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите логин: ");
        String login = sc.nextLine();
        System.out.print("Введите пароль: ");
        String password = sc.nextLine();

        if (login.equals("admin") && password.equals("java123")) {
            System.out.printf("Админ-сессия запущена. Приятной работы, %s.\n", login);
        }
        else if (login.equals("student") && password.equals("learn")) {
            System.out.printf("Добро пожаловать, %s! Приятной учёбы.\n", login);
        }
        else {
            System.out.println("\033[31mОШИБКА: Неверный логин или пароль.\033[1m");
        }
    }
}
