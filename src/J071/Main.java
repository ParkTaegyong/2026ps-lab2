package J071;

import J071.model.TodoCRUD;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Main j071 = new Main();
        j071.run();
    }

    public void displayHelp() {
        // 도움말 출력 로직 (필요 시 구현)
    }

    public void run() {
        Scanner s = new Scanner(System.in);
        TodoCRUD manager = new TodoCRUD(s);
        boolean quit = false;

        do {
            System.out.print("> ");
            String line = s.nextLine();
            if (line.isEmpty()) continue; // 빈 입력 처리

            String choice = line.split(" ")[0]; // 공백 기준 첫 단어 추출

            switch (choice) {
                case "add":
                    manager.addItem(s);
                    break;

                case "del":
                    manager.deleteItem();
                    break;

                case "edit":
                    manager.updateItem(s);
                    break;

                case "ls":
                    if (line.contains("name"))
                        manager.sortByName();
                    if (line.contains("date"))
                        manager.sortByDate();
                    if (line.contains("desc"))
                        manager.reverseList();

                    manager.printAll();
                    break;

                case "?":
                    displayHelp();
                    break;

                case "exit":
                    quit = true;
                    break;

                default:
                    System.out.println("? for help.");
                    break;
            }
        } while (!quit);
    }
}