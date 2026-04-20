package J045.model;

public class MakePW45 extends MakePW {
    @Override
    public void makeCode(int length1, int length2) {
        super.makeCode(length1, length2);
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length1; i++) {
            int pos1 = random.nextInt(CHAR_ONLY.length());
            char c = CHAR_CODE.charAt(pos1);
            password.append(c);
        }

       password.append(" - ");

        for(int i=0; i<length2; i++){
            // 시작값이 0이 안 나오기 위해 범위를 1~9까지 설정
            int newNumber = random.nextInt(9) + 1;
            password.append(newNumber);
        }
        System.out.print(password);
    }
}
