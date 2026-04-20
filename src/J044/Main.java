package J044;

import J044.model.MakePW;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("암호의 길이를 설정하십시오");
        int length = sc.nextInt();

        MakePW makepw = new MakePW();
        makepw.make(length);
    }

}

