package model;

import java.time.LocalDate;

public class Task {

    private int id;
    private String title;
    private String description;
    private Status status;
    private LocalDate deadline;

    // Конструктор
    public Task(int id, String title, String description, Status status, LocalDate deadline) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.deadline = deadline;
    }

    // Геттеры (инкапсуляция)
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    // Сеттеры
    public void setTitle(String title) {
        this.title = title;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    // Красивый вывод
    @Override
    public String toString() {
        return "ID: " + id +
                ", Title: " + title +
                ", Status: " + status +
                ", Deadline: " + deadline;
    }
}
