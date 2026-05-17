package service;

import model.Task;
import model.Status;
import exception.TaskNotFoundException;

import java.time.LocalDate;

// Конкретная реализация
public class TaskService extends AbstractTaskService {

    @Override
    public void addTask(String title, String desc, LocalDate deadline) {
        Task task = new Task(idCounter++, title, desc, Status.NEW, deadline);

        taskList.add(task);
        taskMap.put(task.getId(), task);

        System.out.println("Task added!");
    }

    @Override
    public Task getTaskById(int id) throws TaskNotFoundException {
        if (!taskMap.containsKey(id)) {
            throw new TaskNotFoundException("Task not found!");
        }
        return taskMap.get(id);
    }

    @Override
    public void updateStatus(int id, Status status) throws TaskNotFoundException {
        Task task = getTaskById(id);
        task.setStatus(status);
    }

    @Override
    public void deleteTask(int id) throws TaskNotFoundException {
        Task task = getTaskById(id);

        taskList.remove(task);
        taskMap.remove(id);

        System.out.println("Task deleted!");
    }
}
