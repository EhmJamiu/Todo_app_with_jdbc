
import java.util.Scanner;

class Todo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to your favourite To-do App.");
        System.out.println("---->>>> Here, I will help you to manage and keep track your daily activities.");
        System.out.println("Kindly follow the prompt below: ");
        System.out.println("Welcome to your Todo App");
        String[] actions = { "Wanna do more?...", "Press 1 - to Add Task", "Press 2 - to View Tasks",
                "Press 3 - Change Task Status", "Press 4 - to Delete Task", "Press 5 - to Delete All Tasks",
                "Press 6 - to Exit" };

        for (int i = 0; i < 7; i++) {
            if (i < 7)
                System.out.println(actions[i]);
        }
        boolean validInput = false;
        while (!validInput) {

            try {

                int input = scanner.nextInt();
                // input = input.trim();

                while (true) {

                    if (input == 1) {
                        Task task = new Task();
                        String inputTitle;
                        inputTitle = scanner.nextLine();
                        if (inputTitle.isEmpty()) {
                            System.out.println("Enter the task title:");
                            inputTitle = scanner.nextLine();
                        }

                        task.title = inputTitle;

                        TaskDAO dao = new TaskDAO();

                        dao.connect();
                        dao.addTask(task);
                        // System.out.println("A task added successfully");
                        System.out.print(task);
                        for (int i = 0; i < 7; i++) {
                            if (i < 7)
                                System.out.println(actions[i]);
                        }
                        input = scanner.nextInt();

                    } else if (input == 2) {
                        TaskDAO dao = new TaskDAO();
                        Task task = new Task();
                        dao.connect();
                        dao.viewTask(task);
                        for (int i = 0; i < 7; i++) {
                            if (i < 7)
                                System.out.println(actions[i]);
                        }
                        input = scanner.nextInt();

                    } else if (input == 3) {
                        Task task = new Task();
                        System.out.println("Enter the task ID: ");
                        int inputId = scanner.nextInt();
                        task.id = inputId;

                        TaskDAO dao = new TaskDAO();

                        dao.connect();
                        dao.changeStatus(task);
                        // System.out.println(task);
                        for (int i = 0; i < 7; i++) {
                            if (i < 7)
                                System.out.println(actions[i]);
                        }
                        input = scanner.nextInt();
                    } else if (input == 4) {
                        Task task = new Task();
                        System.out.println("Enter the task ID: ");
                        int inputId = scanner.nextInt();
                        task.id = inputId;
                        TaskDAO dao = new TaskDAO();
                        dao.connect();
                        dao.deleteTask(task);

                        for (int i = 0; i < 7; i++) {
                            if (i < 7)
                                System.out.println(actions[i]);
                        }
                        input = scanner.nextInt();

                    } else if (input == 5) {
                        Task task = new Task();
                        TaskDAO dao = new TaskDAO();
                        dao.connect();
                        dao.deleteAllTask(task);
                        for (int i = 0; i < 7; i++) {
                            if (i < 7)
                                System.out.println(actions[i]);
                        }
                        input = scanner.nextInt();

                    }

                    else if (input == 6) {
                        // System.out.println("You just exit the app.");
                        // System.exit(0);
                        System.out.println("You want to exit Todo app?");
                        System.out.println("Press 0 for - NO");
                        System.out.println("Press 1 for - YES");
                        int opt = scanner.nextInt();
                        if (opt == 1) {
                            System.out.println("You just exit the app.");
                            System.exit(0);

                        } else if (opt == 0) {
                            System.out.println("Select what you wanna do ...");
                            for (int i = 0; i < 7; i++) {
                                if (i < 7 && i != 0) {
                                    System.out.println(actions[i]);

                                }
                                // input = scanner.nextInt();

                            }

                        } else {
                            System.out.println("Wrong input. Try again!");
                            scanner.nextInt();

                        }
                    } else {
                        System.out.println("Wrong input.Try again!");
                        for (int i = 0; i < 7; i++) {
                            if (i < 7 && i != 0)
                                System.out.println(actions[i]);

                        }
                        input = scanner.nextInt();

                    }

                }
            } catch (Exception e) {
                System.out.println("Something went wrong...Input valid option ");

                for (int i = 0; i < 7; i++) {
                    if (i < 7 && i != 0)
                        System.out.println(actions[i]);

                }
                scanner.next();
            }
        }
        scanner.close();

    }
}