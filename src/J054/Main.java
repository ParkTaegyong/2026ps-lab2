package J054;

import J054.model.Score;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int num;

        Scanner s = new Scanner(System.in);
        System.out.println("인원수를 입력하세요");
        Score sc = new Score(s.nextInt());
        sc.getScore();

        System.out.println("출력하고자 하는 학생을 입력하세요");
        num = s.nextInt();
        s.nextLine();
        System.out.println("출력하고자 하는 과목을 입력하세요");
        String classname = s.nextLine();

        for (int i = 0; i < Score.className.length; i++) {
            if (classname.equalsIgnoreCase(Score.className[i])) {
                sc.printScore(num, Score.className[i]);
                break;
            }
        }

    }

}
