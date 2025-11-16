package L73;

import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите имя студента: ");
        String name = scanner.nextLine();

        System.out.print("Введите дату рождения (в формате yyyy-MM-dd): ");
        String birthDateInput = scanner.nextLine();

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date birthDate = null;
        try {
            birthDate = dateFormat.parse(birthDateInput); // Преобразует строку в дату
        } catch (ParseException e) {
            System.out.println("Неверный формат даты. Используйте yyyy-MM-dd");
            scanner.close();
            return;
        }

        Student student = new Student(name, birthDate);

        System.out.println(student);

        // Пример формирования даты в разных форматах
        System.out.println("Короткий формат: " + student.formatDate(birthDate, "dd.MM.yy"));
        System.out.println("Средний формат: " + student.formatDate(birthDate, "MMM dd, yyyy"));
        System.out.println("Полный формат: " + student.formatDate(birthDate, "EEEE, d MMMM yyyy"));

        scanner.close();
    }
}

