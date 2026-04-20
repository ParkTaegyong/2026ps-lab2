package J037;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        boolean result = new Main().j037();
        if(result)
            System.out.println("Yes");
        else
            System.out.println("No");
    }

    boolean j037(){
        Scanner s = new Scanner(System.in);
        String str1 = s.nextLine();
        String str2 = s.nextLine();

        //알바벳만 추출하여 새로운 문자열 배열을 생성
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for(int i=0; i< str1.length(); i++){
            char c = str1.charAt(i);
            // 알파벳인지 확인후 알파벳이면 문자열 추가
            if(Character.isAlphabetic(c)){
                sb.append(Character.toLowerCase(c));
            }
        }
        for(int i=0; i< str2.length(); i++){
            char c = str2.charAt(i);
            // 알파벳인지 확인후 알파벳이면 문자열 추가
            if(Character.isAlphabetic(c)){
                sb2.append(Character.toLowerCase(c));
            }
        }
        if(sb.length() != sb2.length())
            return false;
        char[] charArray1 = sb.toString().toCharArray();
        char[] charArray2 = sb2.toString().toCharArray();

        // 문자열을 알파벳 순으로 정렬
        Arrays.sort(charArray1);
        Arrays.sort(charArray2);
        // charArray1이랑 charArray2가 같은지 확인
        return Arrays.equals(charArray1,charArray2);
    }

}
