package service;

import model.Task;
import model.Status;

import java.util.*;

// Абстрактный класс = общая логика
public abstract class AbstractTaskService implements TaskServiceInterface {

    protected List<Task> taskList = new ArrayList<>();
    protected Map<Integer, Task> taskMap = new HashMap<>();

    protected int idCounter = 1;

    // Готовый метод
    @Override
    public void showAllTasks() {
        for (Task t : taskList) {
            System.out.println(t);
        }
    }

    // Сортировка
    @Override
    public void sortByDeadline() {
        taskList.sort(Comparator.comparing(Task::getDeadline));
    }

    // Подсчет задач по статусам
    @Override
    public void countByStatus() {
        Map<Status, Integer> countMap = new HashMap<>();

        for (Task t : taskList) {
            countMap.put(t.getStatus(),
                    countMap.getOrDefault(t.getStatus(), 0) + 1);
        }

        System.out.println(countMap);
    }
}