package J052;

import J052.model.Score;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        Score sc = new Score(s.nextInt());
        sc.getScore();
        sc.printScore();

    }
}
