import java.util.ArrayList;
import java.util.Scanner;

public class TodoApp {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("歡迎使用 Todo List 管理器！");
        System.out.println("指令: 1 - 添加任務, 2 - 查看任務, 3 - 刪除任務, 4 - 退出");

        while (true) {
            System.out.print("輸入指令: ");
            int choice = scanner.nextInt();
            scanner.nextLine();  // 清空換行

            if (choice == 1) {
                System.out.print("輸入任務: ");
                String task = scanner.nextLine();
                tasks.add(task);
                System.out.println("任務已添加！");
            } else if (choice == 2) {
                if (tasks.isEmpty()) {
                    System.out.println("沒有任務。");
                } else {
                    System.out.println("任務列表:");
                    for (int i = 0; i < tasks.size(); i++) {
                        System.out.println((i + 1) + ": " + tasks.get(i));
                    }
                }
            } else if (choice == 3) {
                System.out.print("輸入任務編號刪除: ");
                int index = scanner.nextInt() - 1;
                scanner.nextLine();  // 清空
                if (index >= 0 && index < tasks.size()) {
                    tasks.remove(index);
                    System.out.println("任務已刪除！");
                } else {
                    System.out.println("無效編號。");
                }
            } else if (choice == 4) {
                System.out.println("再見！");
                break;
            } else {
                System.out.println("無效指令，請重試。");
            }
        }
        scanner.close();
    }
}