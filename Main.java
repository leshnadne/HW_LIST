import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Main {
    private static List<String> tasks = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean isContinue = true;
        while (isContinue) {
            showMenu();
            String option = scanner.nextLine();

            switch (option) {
                case "0":
                    isContinue = false;
                    break;
                case "1":
                    addTask();
                    break;
                case "2":
                    break;
                case "3":
                    removeByNumber();
                    break;
                case "4":
                    removeByTask();
                    break;
                default:
                    System.out.println("Такой команды нет.");

            }
            System.out.println();
            showTasks();
        }
    }

    private static void removeByTask() {
        System.out.println();
        System.out.println("Введите задачу для удаления: ");
        String task = scanner.nextLine();
        if (tasks.contains(task)) {
            tasks.remove(task);
            System.out.println("Удалено!");
        } else {
            System.out.println("Такой задачи в списке нет.");
        }
    }

    private static void removeByNumber() {
        System.out.println();
        System.out.println("Введите номер для удаления: ");
        int number = Integer.parseInt(scanner.nextLine()) - 1;
        if (number >= 0 && number < tasks.size()) {
            tasks.remove(number);
            System.out.println("Удалено!");
        } else {
            System.out.println("Такой задачи в списке нет.");
        }
    }

    private static void addTask() {
        System.out.println();
        System.out.println("Введите название задачи: ");
        String task = scanner.nextLine();
        tasks.add(task);
        System.out.println("Добавлено!");
    }

    private static void showTasks() {
        System.out.println("Ваш список дел:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.printf("%d. %s.\n", i + 1, tasks.get(i));
        }
        System.out.println();
    }

    private static void showMenu() {
        System.out.println();
        System.out.print("Выберите операцию:\n" +
                "\n" +
                "0. Выход из программы\n" +
                "1. Добавить дело\n" +
                "2. Показать дела\n" +
                "3. Удалить дело по номеру\n" +
                "4. Удалить дело по названию\n" +
                "Ваш выбор: ");
    }
}