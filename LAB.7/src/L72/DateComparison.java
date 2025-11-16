package L72;

import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class DateComparison {
    private Date userDate;

    public DateComparison(String userInput) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            this.userDate = dateFormat.parse(userInput); // Преобразует строку в дату
        } catch (ParseException e) {
            System.out.println("Неверный формат даты. Используйте yyyy-MM-dd");
        }
    }

    public void compareDates() {
        Date currentDate = new Date(); // Текущая дата и время
        System.out.println("Текущая дата: " + currentDate);
        System.out.println("Введенная дата: " + userDate);

        if (userDate == null) {
            System.out.println("Сравнение невозможно из-за неверного формата даты.");
            return;
        }

        if (currentDate.before(userDate)) {
            System.out.println("Текущая дата перед введенной.");
        } else if (currentDate.after(userDate)) {
            System.out.println("Текущая дата после введенной.");
        } else {
            System.out.println("Даты равны.");
        }
    }
}

