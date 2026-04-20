package J062;

import J062.model.BookCRUD;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Main main = new Main();
        main.run();
    }
    void run() {
        int menu, quit = 0;
        Scanner s = new Scanner(System.in);
        BookCRUD manager = new BookCRUD();

        while (true) {
            System.out.print("Menu> 1 Add 2 Edit 3 List 4 Delete 0 Exit: ");
            menu = s.nextInt();
            switch (menu) {
                case 1:
                    manager.AddBook();
                    break;
                case 2:
                    manager.editBook();
                    break;
                case 3:
                    manager.printBook();
                    break;
                case 4:
                    manager.removeBook();
                    break;
                default:
                    quit = 1;
            }
            if (quit == 1) break;
        }

    }
}
