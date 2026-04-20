package J053;

import J053.model.Score;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("인원수를 입력하세요");

        Score sc = new Score(s.nextInt());
        sc.getScore();

        System.out.println("출력하고자 하는 학생을 입력하세요");
        sc.printScore(s.nextInt());


    }
}
