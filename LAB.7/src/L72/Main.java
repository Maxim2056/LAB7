package L72;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите дату в формате yyyy-MM-dd: ");
        String userInput = scanner.nextLine();

        DateComparison dateComparison = new DateComparison(userInput);
        dateComparison.compareDates();

        scanner.close();
    }
}

