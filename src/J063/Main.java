package J063;

import J063.model.Todo;
import J063.model.TodoCRUD;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Main main = new Main();
        main.run();
    }

    void run() {
        int menu, quit = 0;
        Scanner s = new Scanner(System.in);
        TodoCRUD manager = new TodoCRUD(s);

        while (true) {
            System.out.print("Menu> 1 Add 2 Edit 3 List 4 Delete 0 Exit: ");
            menu = s.nextInt();
            s.nextLine();
            switch (menu) {
                case 1:
                    System.out.println("제목을 입력하세요");
                    String title = s.nextLine();
                    System.out.println("내용을 입력하세요");
                    String context = s.nextLine();
                    System.out.println("마감기간을 입력하세요");
                    String deadLine = s.nextLine();
                    System.out.println("카테고리를 입력하세요");
                    String category = s.nextLine();
                    manager.addTodoList(new Todo(title,context,deadLine,category));
                    break;
                case 2:
                    System.out.println("수정하고자하는 번호를 입력하세요");
                    int index = s.nextInt();
                    s.nextLine();
                    manager.editTodoList(index);
                    break;
                case 3:
                    manager.printList();
                    break;
                case 4:
                    System.out.println("삭제하고자하는 번호를 입력하세요");
                    manager.removeList();
                    break;
                default:
                    quit = 1;
            }
            if (quit == 1) break;
        }
    s.close();
    }

}
