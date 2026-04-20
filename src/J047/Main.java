package J047;

import J047.model.MyString;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MyString ms = new MyString();
        Scanner sc = new Scanner(System.in);
        // 문자열 입력
        String str = sc.nextLine();
        // 정적 메소드 호출하여 공백을 제거한 새 문자열 저장
        String newStr = MyString.removeSpace(str);
        System.out.println(newStr);
    }
}
