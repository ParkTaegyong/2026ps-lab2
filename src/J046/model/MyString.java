package J046.model;

public class MyString {


    public static int whichFirst(String str1, String str2) {
        char ch1, ch2;
        int minLength = Math.min(str1.length(), str2.length());
        // 두 문자열중 제일 작은 문자길이를 기준으로 반목분을 돌린다.
        for (int i = 0; i < minLength; i++) {
            // 대소문자를 무시하기 위해 소문자로 변환하여 추출
            ch1 = Character.toLowerCase(str1.charAt(i));
            ch2 = Character.toLowerCase(str2.charAt(i));
            // 두문자가 다르면 두 문자의 차이를 리턴
            // 만약 ch2가 크면 ch2가 사전순으로 뒤에 오는 문자이다.
            if (ch1 != ch2)
                return ch1 - ch2;
        }

        // 위의 반복문에서 결론이 나지 않은 경우
        // ex) app , apple
        // 이러한 경우에는 길이의 차를 통해 리턴
        // str2가 길어 음수가 나온다면 app이 사전순으로 먼저 나오기 때문
        return (str1.length() - str2.length());
    }

}
