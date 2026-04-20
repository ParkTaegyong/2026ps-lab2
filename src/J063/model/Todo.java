package J063.model;

import java.util.Scanner;

public class Todo {
    String title;
    String context;
    String deadLine;
    String category;

    public Todo(String title){
        this.title = title;
    }

    public Todo(String title, String context, String deadLine, String category) {
        this.title = title;
        this.context = context;
        this.deadLine = deadLine;
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContext() {
        return context;
    }

    public void setContext(String context) {
        this.context = context;
    }

    public String getDeadLine() {
        return deadLine;
    }

    public void setDeadLine(String deadLine) {
        this.deadLine = deadLine;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
    @Override
    public String toString(){
        return String.format("일정 제목: %s | 내용 %s | 카테고리 %s | 마감기한 : %s |\n", title, context, category,deadLine);
    }
    public void updateTodo(Scanner s){
        System.out.println("제목을 입력하세요");
        this.title = s.nextLine();
        System.out.println("내용을 입력하세요");
        this.context = s.nextLine();
        System.out.println("마감일을 입력하세요");
        this.deadLine = s.nextLine();
        System.out.println("카테고리를 입력하세요");
        this.category = s.nextLine();
    }
}
