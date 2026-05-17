package org.example;

import service.TaskService;
import service.TaskServiceInterface;
import model.Status;
import exception.TaskNotFoundException;

import java.util.Scanner;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Полиморфизм
        TaskServiceInterface service = new TaskService();

        while (true) {
            System.out.println("1. Add Task");
            System.out.println("2. Show Tasks");
            System.out.println("3. Update Status");
            System.out.println("4. Delete Task");
            System.out.println("5. Sort by Deadline");
            System.out.println("6. Count by Status");
            System.out.println("7. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine(); // очистка буфера

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Title: ");
                        String title = scanner.nextLine();

                        System.out.print("Description: ");
                        String desc = scanner.nextLine();

                        System.out.print("Deadline (YYYY-MM-DD): ");
                        LocalDate date = LocalDate.parse(scanner.nextLine());

                        service.addTask(title, desc, date);
                        break;

                    case 2:
                        service.showAllTasks();
                        break;

                    case 3:
                        System.out.print("Enter ID: ");
                        int id = scanner.nextInt();

                        System.out.println("1.NEW 2.IN_PROGRESS 3.DONE");
                        int st = scanner.nextInt();

                        Status status = Status.values()[st - 1];
                        service.updateStatus(id, status);
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        service.deleteTask(scanner.nextInt());
                        break;

                    case 5:
                        service.sortByDeadline();
                        System.out.println("Sorted!");
                        break;

                    case 6:
                        service.countByStatus();
                        break;

                    case 7:
                        System.exit(7);
                }

            } catch (TaskNotFoundException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Error!");
            }
        }
    }
}
