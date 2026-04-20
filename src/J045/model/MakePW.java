package J045.model;

import java.util.Random;

public class MakePW {

    Random random = new Random();
    private int length;
    static final String CHAR_CODE = "@#ABCDEFG0123456789";
    static final String CHAR_ONLY = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    static final String NUMBER_ONLY = "0123456789";

    public MakePW() {
    }
    public void make(int length) {
        StringBuilder password = new StringBuilder();
        System.out.println("알파벳 문자 길이를 입력하세요");
        for (int i = 0; i < length; i++) {
            int pos = random.nextInt(CHAR_CODE.length());
            char c = CHAR_CODE.charAt(pos);
            password.append(c);
        }
        System.out.print(password);
    }
    public void makeCode(int length1, int length2){
        System.out.println("알파벳 - 숫자");
    }

}
