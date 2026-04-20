package J062.model;

import java.util.ArrayList;
import java.util.Scanner;

public class BookCRUD {
    ArrayList<Book> booklist;
    Scanner s = new Scanner(System.in);
    // 생성자
    public BookCRUD(){
       booklist = new ArrayList<>();
    }
    // 도서추가 메소드
    public void AddBook(){
        Book newBook = new Book();
        System.out.println("추가하고자 하는 도서명을 입력하세요");
        newBook.setBookName(s.nextLine());
        System.out.println("저자를 입력하세요");
        newBook.setAuthor(s.nextLine());
        System.out.println("카테고리를 입력하세요");
        newBook.setCategory(s.nextLine());
        System.out.println("가격을 입력하세요");
        newBook.setPrice(s.nextLine());
        System.out.println("출간년도 입력하세요");
        newBook.setBookBirth(s.nextLine());
        //리스트에 입력받은 새로운 도서 추가
        booklist.add(newBook);
    }
    // 도서 정보 수정 메소드
    public void editBook(){
        System.out.println("편집하고자 하는 단어의 번호를 입력하세요");
        int index = s.nextInt();
        s.nextLine();
        index--;
        Book newEditBook = booklist.get(index);
        System.out.println("수정하고자 하는 도서명을 입력하세요");
        newEditBook.setBookName(s.nextLine());
        System.out.println("저자를 입력하세요");
        newEditBook.setAuthor(s.nextLine());
        System.out.println("카테고리를 입력하세요");
        newEditBook.setCategory(s.nextLine());
        System.out.println("가격을 입력하세요");
        newEditBook.setPrice(s.nextLine());
        System.out.println("출간년도 입력하세요");
        newEditBook.setBookBirth(s.nextLine());

    }
    // 도서 목록 출력 메소드
    public void printBook(){
        for(int i=0; i<booklist.size(); i++)
            System.out.printf("%d - %s\n",i+1, booklist.get(i).toString());
    }
    // 도서 삭제 메소드
    public void removeBook(){
        System.out.println("삭제하고자하는 책의 번호를 입려해주세요");
        int index = s.nextInt();
        index--;
        s.nextLine();
        booklist.remove(index);
        System.out.println("삭제되었습니다");
    }
}
