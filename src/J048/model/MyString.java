package J048.model;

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
        // 공백이 아닐때만 문자를 추출하여 sb에 추가
        // 공백이면 그 다음 문자 추출(continue 사용)
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != ' ')
                sb.append(str.charAt(i));
            else
                continue;
        }
        return sb.toString();
    }

    public static String findLongestWord(String str) {
        String longestWord = "";
        String[] words = str.split(" ");
        for (int i = 0; i < words.length; i++) {
            if (longestWord.length() < words[i].length())
                longestWord = words[i];
        }
        return longestWord;
    }
}
