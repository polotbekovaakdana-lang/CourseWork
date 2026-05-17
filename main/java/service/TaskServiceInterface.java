package service;

import model.Task;
import model.Status;
import exception.TaskNotFoundException;

import java.time.LocalDate;

// Интерфейс = контракт
public interface TaskServiceInterface {

    void addTask(String title, String desc, LocalDate deadline);

    void showAllTasks();

    Task getTaskById(int id) throws TaskNotFoundException;

    void updateStatus(int id, Status status) throws TaskNotFoundException;

    void deleteTask(int id) throws TaskNotFoundException;

    void sortByDeadline();

    void countByStatus();
}