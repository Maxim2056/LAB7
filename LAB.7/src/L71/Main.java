package L71;

public class Main {
    public static void main(String[] args) {
        DeveloperInfo developer = new DeveloperInfo("Иванов");

        // Симуляция выполнения задания
        try {
            Thread.sleep(2000); // Задержка в 2 секунды для демонстрации
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Сдача задания
        developer.submitAssignment();

        // Вывод информации
        developer.displayInfo();
    }
}

