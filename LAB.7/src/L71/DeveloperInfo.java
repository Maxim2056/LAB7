package L71;

import java.util.Date;

public class DeveloperInfo {
    private String developerSurname;
    private Date assignmentReceivedTime;
    private Date assignmentSubmittedTime;

    public DeveloperInfo(String developerSurname) {
        this.developerSurname = developerSurname;
        this.assignmentReceivedTime = new Date(); // Текущая дата и время получения задания
    }

    public void submitAssignment() {
        this.assignmentSubmittedTime = new Date(); // Текущая дата и время сдачи задания
    }

    public void displayInfo() {
        System.out.println("Фамилия разработчика: " + developerSurname);
        System.out.println("Дата и время получения задания: " + assignmentReceivedTime);
        System.out.println("Дата и время сдачи задания: " + assignmentSubmittedTime);
    }
}

