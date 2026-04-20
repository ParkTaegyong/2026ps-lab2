package J047.model;

public class MyString {


    public static int whichFirst(String str1, String str2) {
        char ch1, ch2;
        int minLength = Math.min(str1.length(), str2.length());

        for (int i = 0; i < minLength; i++) {
            ch1 = Character.toLowerCase(str1.charAt(i));
            ch2 = Character.toLowerCase(str2.charAt(i));
            if (ch1 != ch2)
                return ch1 - ch2;
        }

        // 위의 반복문에서 결론이 나지 않은 경우
        return (str1.length() - str2.length());
    }

    public static String removeSpace(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != ' ')
                sb.append(str.charAt(i));
            else
                continue;
        }
        return sb.toString();
    }
}
