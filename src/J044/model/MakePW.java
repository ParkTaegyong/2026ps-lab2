package J044.model;

import java.util.Random;
import java.util.Scanner;

public class MakePW {
    public int[] pwd;
    Scanner sc = new Scanner(System.in);
    private Random random = new Random();
    private int length;
    static final String CHAR_CODE = "@#ABCDEFG0123456789";

    public MakePW() {
    }

    public void make(int length) {
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int pos = random.nextInt(CHAR_CODE.length());
            char c = CHAR_CODE.charAt(pos);
            password.append(c);
        }
        System.out.print(password);
    }

}
