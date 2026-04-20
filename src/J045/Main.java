package J045;

import J045.model.MakePW45;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        MakePW45 make = new MakePW45();

        Scanner sc = new Scanner(System.in);
        // 알파벳 길이 입력
        System.out.println("알파벳 문자 길이를 입력하세요");
        int length1 = sc.nextInt();
        // 숫자 길이 입력
        System.out.println("숫자 길이를 입력하세요");
        int length2 = sc.nextInt();

        make.makeCode(length1, length2);
    }

}
