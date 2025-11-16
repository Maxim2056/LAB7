package L7dop2;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random(1000);

        System.out.println("50 случайных целых чисел между 0 и 100:");
        for (int i = 0; i < 50; i++) {
            int randomNumber = random.nextInt(101); // 101, чтобы включить 100
            System.out.println(randomNumber);
        }
    }
}

