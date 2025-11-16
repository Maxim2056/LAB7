package L74;

import java.util.Calendar;
import java.util.Date;

public class DateTimeCreator {
    private Calendar calendar;
    private Date date;

    public DateTimeCreator(int year, int month, int day, int hour, int minute) {
        // Создание объекта Calendar с заданными параметрами
        calendar = Calendar.getInstance();
        calendar.set(year, month - 1, day, hour, minute); // Месяцы начинаются с 0

        // Получение объекта Date из Calendar
        date = calendar.getTime();
    }

    public Calendar getCalendar() {
        return calendar;
    }

    public Date getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Дата: " + date + "\n" + "Calendar: " + calendar.getTime();
    }
}

