package Ldop3;

import java.util.GregorianCalendar;

public class Main {
    public static void main(String[] args) {
        // Задача 1: Отображение текущего года, месяца и дня
        GregorianCalendar currentCalendar = new GregorianCalendar();
        int currentYear = currentCalendar.get(GregorianCalendar.YEAR);
        int currentMonth = currentCalendar.get(GregorianCalendar.MONTH) + 1; // +1, чтобы месяц был от 1 до 12
        int currentDay = currentCalendar.get(GregorianCalendar.DAY_OF_MONTH);

        System.out.println("Текущая дата: " + currentYear + "-" + currentMonth + "-" + currentDay);

        // Задача 2: Установка времени и отображение года, месяца и дня для указанного значения
        GregorianCalendar calendarWithTime = new GregorianCalendar();
        calendarWithTime.setTimeInMillis(1234567898765L);

        int year = calendarWithTime.get(GregorianCalendar.YEAR);
        int month = calendarWithTime.get(GregorianCalendar.MONTH) + 1; // +1 для правильного отображения
        int day = calendarWithTime.get(GregorianCalendar.DAY_OF_MONTH);

        System.out.println("Дата для времени 1234567898765L: " + year + "-" + month + "-" + day);
    }
}

