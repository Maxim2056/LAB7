package L7dop1;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        long[] timeIntervals = {
                10_000,
                100_000,
                1_000_000,
                10_000_000,
                100_000_000,
                1_000_000_000,
                10_000_000_000L,
                100_000_000_000L
        };

        for (long time : timeIntervals) {
            Date date = new Date(time);
            System.out.println("Прошедшее время: " + time + " мс -> Дата и время: " + date.toString());
        }
    }
}

