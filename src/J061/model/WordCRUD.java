package J061.model;

import java.util.ArrayList;
import java.util.Scanner;

public class WordCRUD {
    ArrayList<Word> list;
    Scanner s = new Scanner(System.in);
    public WordCRUD(){
        list = new ArrayList<Word>();
    }
    public void addWord(){
        String english, korean;
        int level;

        System.out.print("English > ");
        english = s.next();
        s.nextLine(); // 버퍼 초기화
        System.out.print("Korean > ");
        korean = s.next();
        s.nextLine();
        System.out.print("Level (1~3) > ");
        level = s.nextInt();
        Word new_word = new Word(english, korean, level);
        // newWord를 리스트에 추가
        list.add(new_word);
    }
    public void editWord(){
        System.out.println("편집하고자 하는 단어의 번호를 입력하세요");
        int index = s.nextInt();
        index--;
        s.nextLine();
        System.out.println("편집하고자 하는 단어의 뜻을 입력하세요");
        String newMean = s.nextLine();
        Word word = list.get(index);
        word.setKorean(newMean);
        list.set(index,word);
    }
    public void listWord(){
        for(int i=0; i<list.size(); i++)
            System.out.printf("%d - %s\n",i+1, list.get(i).toString());
    }
    public void deleteWord(){
        System.out.println("삭제하고자 하는 단어의 번호를 입력하세요");
        int index = s.nextInt();
        index--;
        s.nextLine();
        list.remove(index);
    }
}

