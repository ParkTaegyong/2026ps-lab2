package J046;

import J046.model.MyString;

import java.util.Scanner;

public class Main {
    String str1, str2;

    public static void main(String[] args) {
        Main main = new Main();
        MyString ms = new MyString();
        main.j046();
        int order = ms.whichFirst(main.str1, main.str2);
        if (order < 0) {
            System.out.println("1 " + main.str1);
        } else if (order > 0) {
            System.out.println("2 " + main.str2);
        }

    }

    public void j046() {
        Scanner sc = new Scanner(System.in);
        str1 = sc.nextLine();
        str2 = sc.nextLine();
    }
}
