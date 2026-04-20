package J051;

import J051.model.MakePW;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MakePW mp = new MakePW();
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        int amount = sc.nextInt();
        mp.make(length, amount);
    }
}
