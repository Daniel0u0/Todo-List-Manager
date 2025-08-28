import java.util.ArrayList;
import java.util.Scanner;

public class TodoApp {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Todo List Manager!");
        System.out.println("Commands: 1 - Add Task, 2 - View Task, 3 - Delete Task, 4 - Exit");

        while (true) {
            System.out.print("Input command: ");
            int choice = scanner.nextInt();
            scanner.nextLine();  // Clear buffer

            if (choice == 1) {
                System.out.print("Enter the task: ");
                String task = scanner.nextLine();
                tasks.add(task);
                System.out.println("Quest added!");
            } else if (choice == 2) {
                if (tasks.isEmpty()) {
                    System.out.println("No tasks.");
                } else {
                    System.out.println("Task List: ");
                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println((i + 1) + ": " + tasks.get(i));
                    }
                }
            } else if (choice == 3) {
                System.out.print("Enter task number to delete: ");
                int index = scanner.nextInt() - 1;
                scanner.nextLine();  // Clear
                if (index >= 0 && index < tasks.size()) {
                    tasks.remove(index);
                    System.out.println("Task deleted!");
                } else {
                    System.out.println("Invalid number.");
                }
            } else if (choice == 4) {
                System.out.println("goodbye!");
                break;
            } else {
                System.out.println("Invalid command, please try again.");
            }
        }
        scanner.close();
    }
}