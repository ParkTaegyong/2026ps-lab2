package J051.model;

import java.util.Random;
import java.util.Scanner;

public class MakePW {
    static final String CHAR_CODE = "@#ABCDEFG0123456789";
    public int[] pwd;
    Scanner sc = new Scanner(System.in);
    private Random random = new Random();
    private int length;

    public MakePW() {
    }

    public String make(int length) {
        StringBuilder password = new StringBuilder();
        // 입력받은 길이만큼 반복해 랜덤코드 생성
        for (int i = 0; i < length; i++) {
            // CHAR_CODE의 길이를 범위로 설정하여 랜덤을 돌린후 position의 문자를 추출
            int pos = random.nextInt(CHAR_CODE.length());
            char c = CHAR_CODE.charAt(pos);
            password.append(c);
        }
        // 리턴
        return password.toString();
    }

    // 오버로딩
    public void make(int length, int amount) {
        String[] passwordList = new String[amount];
        for (int i = 0; i < amount; i++) {
            passwordList[i] = make(length);
            System.out.println(passwordList[i]);
        }

    }

}
