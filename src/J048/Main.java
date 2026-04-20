package J048;

import J048.model.MyString;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        String longestStr = MyString.findLongestWord(sc.nextLine());
        //출력
        System.out.println(longestStr + " " + longestStr.length());
    }

}
