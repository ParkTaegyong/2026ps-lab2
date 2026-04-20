package J063.model;

import java.util.ArrayList;
import java.util.Scanner;

public class TodoCRUD {
    ArrayList<Todo> toDoList;
    Scanner s;

    public TodoCRUD(Scanner s) {
        toDoList = new ArrayList<>();
        this.s = s;
    }

    //일정추가
    public void addTodoList(Todo newTodo) {
        toDoList.add(newTodo);
    }

    //일정 정보 수정
    public void editTodoList(int index) {
        index--;
        // 입력받은 인덱스로 get()을 이용해 리스트를 불러온다.
        Todo editTodo = toDoList.get(index);
        //setter을 이용해서 리스트 내용을 수정
        editTodo.updateTodo(s);
    }

    //일정 목록 출력
    public void printList() {
        for(int i=0; i < toDoList.size(); i++){
            System.out.printf("%d. %s", i+1, toDoList.get(i).toString());
        }
    }

    //일정 삭제
    public void removeList() {
        int index = s.nextInt();
        index--;
        s.nextLine();
        toDoList.remove(index);
        System.out.println("삭제되었습니다");
    }
}
