import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {

    static ArrayList<String> tasks = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("         TASK MANAGER");
            System.out.println("================================");

            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addTask();
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    updateTask();
                    break;

                case 4:
                    deleteTask();
                    break;

                case 5:
                    System.out.println("Thank you for using Task Manager!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");

            }

        } while (choice != 5);

        sc.close();
    }

    // Add a new task
    public static void addTask() {

        System.out.print("Enter your task: ");

        String task = sc.nextLine();

        tasks.add(task);

        System.out.println("Task added successfully!");
    }

    // Display all tasks
    public static void viewTasks() {

        if (tasks.isEmpty()) {

            System.out.println("No tasks available.");

        } else {

            System.out.println("\nYour Tasks:");

            for (int i = 0; i < tasks.size(); i++) {

                System.out.println((i + 1) + ". " + tasks.get(i));

            }
        }
    }

    // Update an existing task
    public static void updateTask() {

        viewTasks();

        if (tasks.isEmpty()) {
            return;
        }

        System.out.print("Enter task number to update: ");

        int index = sc.nextInt();
        sc.nextLine();

        if (index >= 1 && index <= tasks.size()) {

            System.out.print("Enter new task: ");

            String newTask = sc.nextLine();

            tasks.set(index - 1, newTask);

            System.out.println("Task updated successfully!");

        } else {

            System.out.println("Invalid task number!");

        }
    }

    // Delete a task
    public static void deleteTask() {

        viewTasks();

        if (tasks.isEmpty()) {
            return;
        }

        System.out.print("Enter task number to delete: ");

        int index = sc.nextInt();
        sc.nextLine();

        if (index >= 1 && index <= tasks.size()) {

            tasks.remove(index - 1);

            System.out.println("Task deleted successfully!");

        } else {

            System.out.println("Invalid task number!");

        }
    }
}