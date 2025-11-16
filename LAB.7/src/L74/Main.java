package L74;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите год: ");
        int year = scanner.nextInt();

        System.out.print("Введите месяц (1-12): ");
        int month = scanner.nextInt();

        System.out.print("Введите число: ");
        int day = scanner.nextInt();

        System.out.print("Введите часы (0-23): ");
        int hour = scanner.nextInt();

        System.out.print("Введите минуты (0-59): ");
        int minute = scanner.nextInt();

        DateTimeCreator dateTimeCreator = new DateTimeCreator(year, month, day, hour, minute);

        System.out.println(dateTimeCreator);

        scanner.close();
    }
}

