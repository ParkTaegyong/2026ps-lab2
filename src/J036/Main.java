package J036;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        new Main().checkString();
    }
    void checkString(){
        Scanner s = new Scanner(System.in);
        String str = s.nextLine();
        //알바벳만 추출하여 새로운 문자열 생성
        StringBuilder sb = new StringBuilder();

        for(int i=0; i< str.length(); i++){
            char c = str.charAt(i);
            // 알파벳인지 확인후 알파벳이면 문자열 추가
            if(Character.isAlphabetic(c)){
                sb.append(Character.toLowerCase(c));
            }
        }
        String original = sb.toString();
        String reverse = sb.reverse().toString();

        if(original.equals(reverse)){
            System.out.println("Yes");
        }
        else System.out.println("No");

    }
}
